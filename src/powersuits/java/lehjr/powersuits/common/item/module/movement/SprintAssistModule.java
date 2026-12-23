/*
 * Copyright (c) 2021. MachineMuse, Lehjr
 *  All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *      Redistributions of source code must retain the above copyright notice, this
 *      list of conditions and the following disclaimer.
 *
 *     Redistributions in binary form must reproduce the above copyright notice,
 *     this list of conditions and the following disclaimer in the documentation
 *     and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 *  ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 *  WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 *  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 *  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 *  (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 *  LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 *  ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 *  (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 *  SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import lehjr.powersuits.common.network.MPSPackets;
import lehjr.powersuits.common.network.packets.serverbound.SetSprintAssistDoubleAndDrainServerBound;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * Ported by leon on 10/18/16.
 */
public class SprintAssistModule extends AbstractPowerModule {

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new CapProvider(stack);
    }

    public class CapProvider implements ICapabilityProvider {
        ItemStack module;
        private final Ticker ticker;
        private final LazyOptional<IPowerModule> powerModuleHolder;

        public CapProvider(@Nonnull ItemStack module) {
            this.module = module;
            this.ticker = new Ticker(module);

            powerModuleHolder = LazyOptional.of(() -> {
                ticker.loadCapValues();
                return ticker;
            });
        }

        class Ticker extends PlayerTickModule {
            public Ticker(@Nonnull ItemStack module) {
                super(module, ModuleCategory.MOVEMENT, ModuleTarget.LEGSONLY);
                // Sprinting ------------------------------------------------------------------------------------------------------------------
                addBaseProperty(ModuleProperties.SPRINT_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleSprintEnergyConsumptionBase, "RF");
                addTradeoffProperty(ModuleProperties.SPRINT_ASSIST, ModuleProperties.SPRINT_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleSprintEnergyConsumptionAssistMultiplier);
                addBaseProperty(ModuleProperties.SPRINT_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleSprintSpeedBase, "%");
                addTradeoffProperty(ModuleProperties.SPRINT_ASSIST, ModuleProperties.SPRINT_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleSprintSpeedAssistMultiplier);

                // Sprint Food Compensation -------------------------------------------------------------------------------
                addBaseProperty(ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.sprintAssistModuleExhaustionCompensationBase, "%");
                addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.SPRINT_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistExhaustionCompensationEnergyConsumptionMultiplier);
                addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.sprintAssistExhaustionCompensationCompensationMultiplier);


                // Walking --------------------------------------------------------------------------------------------------------------------
                addBaseProperty(ModuleProperties.WALKING_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleWalkingEnergyBase, "RF");
                addTradeoffProperty(ModuleProperties.WALKING_ASSISTANCE, ModuleProperties.WALKING_ENERGY_CONSUMPTION, MovementModuleConfig.sprintAssistModuleWalkingEnergyWalkingAssistanceMultiplier);
                addBaseProperty(ModuleProperties.WALKING_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleWalkingSpeedMultiplierBase, "%");
                addTradeoffProperty(ModuleProperties.WALKING_ASSISTANCE, ModuleProperties.WALKING_SPEED_MULTIPLIER, MovementModuleConfig.sprintAssistModuleWalkingSpeedMultiplierWalkingAssistMultiplier);
            }

            @Override
            public int getTier() {
                return 1;
            }

            @Override
            public String getModuleGroup() {
                return "";
            }

            @Override
            public boolean isAllowed() {
                return MovementModuleConfig.sprintAssistModuleIsAllowed;
            }

            /*
             * Testing shows neither walkDistO or deltaMovement update on the server side, and deltaMovement often returns NaN
             */
            @Override
            public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack armorLegs, int moduleIndex) {
                IModularItem iModularItem = NuminaCapabilities.getModularItem(armorLegs);
                if (iModularItem == null) {
                    return false;
                }

                boolean restricted = player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || player.isInWaterOrBubble();
                double totalEnergy = ElectricItemUtils.getPlayerEnergy(player);

                // Server-side periodic energy drain while speed boost is active
                if (!level.isClientSide()) {
                    double activeBoost = iModularItem.getModuleDouble(moduleIndex, ModuleProperties.MOVEMENT_SPEED);
                    if (activeBoost > 0 && (level.getGameTime() % 20) == 0) {
                        double cost = player.isSprinting()
                                ? applyPropertyModifiers(ModuleProperties.SPRINT_ENERGY_CONSUMPTION)
                                : applyPropertyModifiers(ModuleProperties.WALKING_ENERGY_CONSUMPTION);
                        ElectricItemUtils.drainPlayerEnergy(player, (int) Math.ceil(cost), false);
                    }
                    return false;
                }

                // Client-side: compute desired boost from player input (survives jumping!)
                double targetSpeed = 0;
                int drainAmount = 0;

                if (!restricted && (Math.abs(player.zza) > 1e-3 || Math.abs(player.xxa) > 1e-3)) {
                    if (player.isSprinting()) {
                        double sprintCost = applyPropertyModifiers(ModuleProperties.SPRINT_ENERGY_CONSUMPTION);
                        if (sprintCost < totalEnergy) {
                            targetSpeed = applyPropertyModifiers(ModuleProperties.SPRINT_SPEED_MULTIPLIER) * 0.13;
                            drainAmount = (int) Math.ceil(sprintCost);
                        }
                    } else {
                        double walkCost = applyPropertyModifiers(ModuleProperties.WALKING_ENERGY_CONSUMPTION);
                        if (walkCost < totalEnergy) {
                            targetSpeed = applyPropertyModifiers(ModuleProperties.WALKING_SPEED_MULTIPLIER) * 0.1;
                            drainAmount = (int) Math.ceil(walkCost);
                        }
                    }
                }

                // Compare against persistent NBT value (survives capability refreshes!)
                double currentSpeed = iModularItem.getModuleDouble(moduleIndex, ModuleProperties.MOVEMENT_SPEED);
                if (Math.abs(targetSpeed - currentSpeed) > 1e-4) {
                    setPlayerSpeed(targetSpeed, drainAmount);
                }
                player.getAbilities().setFlyingSpeed(targetSpeed > 0 ? player.getSpeed() * 0.2f : 0.02f);
                return false;
            }

            @Override
            public boolean onPlayerTickInactive(Player player, Level level, @Nonnull ItemStack itemStack, int moduleIndex) {
                if (level.isClientSide()) {
                    setPlayerSpeed(0, 0);
                    player.getAbilities().setFlyingSpeed(0.02f);
                }
                return false;
            }

            void setPlayerSpeed(double value, int drainAmount) {
                try {
                    MPSPackets.CHANNEL_INSTANCE.sendToServer(new SetSprintAssistDoubleAndDrainServerBound(value, drainAmount));
                } catch (Exception e) {
                    e.printStackTrace();
//                NuminaLogger.logDebug("value: " + value + ", drain amount: " + drainAmount );
                }
            }
        }

        /** ICapabilityProvider ----------------------------------------------------------------------- */
        @Override
        public <T> LazyOptional<T> getCapability(final Capability<T> capability, final @Nullable Direction side) {
            final LazyOptional<T> powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}