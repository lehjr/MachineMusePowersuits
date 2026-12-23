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

package lehjr.powersuits.common.item.module.tool.misc;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.ToolModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.entity.LuxCapacitorEntity;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Objects;

public class LuxCapacitorModule extends AbstractPowerModule {

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new CapProvider(stack);
    }

    public static class CapProvider implements ICapabilityProvider {
        ItemStack module;
        private final RightClickie rightClickie;
        private final LazyOptional<IPowerModule> powerModuleHolder;

        public CapProvider(@Nonnull ItemStack module) {
            this.module = module;
            this.rightClickie = new RightClickie(module);
            powerModuleHolder = LazyOptional.of(() -> rightClickie);
        }

        public static class RightClickie extends PlayerTickModule implements IRightClickModule {
            public RightClickie(ItemStack module) {
                super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.luxCapacitorEnergyConsumptionBase, "FE");
                addTradeoffProperty(ModuleProperties.RED, ModuleProperties.RED_HUE, 1.0, "%");
                addTradeoffProperty(ModuleProperties.GREEN, ModuleProperties.GREEN_HUE, 1.0, "%");
                addTradeoffProperty(ModuleProperties.BLUE, ModuleProperties.BLUE_HUE, 1.0, "%");
                addTradeoffProperty(ModuleProperties.ALPHA, ModuleProperties.OPACITY, 1.0, "%");
            }

            @Override
            public boolean onPlayerTickActive(Player player, Level level, ItemStack itemStackIn, int moduleIndex) {
                return onPlayerTickInactive(player, level, itemStackIn,  moduleIndex);
            }

            @Override
            public boolean onPlayerTickInactive(Player player, Level level, ItemStack itemStackIn,  int moduleIndex) {
                double timer = TagUtils.getModularItemDouble(itemStackIn, ModuleProperties.COOLDOWN_TIMER);
                if (timer > 0) {
                    TagUtils.setModularItemDouble(itemStackIn, ModuleProperties.COOLDOWN_TIMER, timer - 1 > 0 ? timer - 1 : 0);
                    return true;
                }
                return false;
            }

            @Override
            public void loadCapValues() {
            }

            @Override
            public void toggleModule(boolean online) {
            }

            @Override
            public boolean isModuleOnline() {
                return true;
            }

            @Override
            public InteractionResultHolder<ItemStack> use(ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
                double energyConsumption = getEnergyUsage();
                double timer = TagUtils.getModularItemDouble(itemStackIn, ModuleProperties.COOLDOWN_TIMER);

                if (ElectricItemUtils.getPlayerEnergy(playerIn) > energyConsumption && timer == 0) {
                    if (!level.isClientSide) {
                        TagUtils.setModularItemDouble(itemStackIn, ModuleProperties.COOLDOWN_TIMER, 15);
                        float red = (float) applyPropertyModifiers(ModuleProperties.RED_HUE);
                        float green = (float) applyPropertyModifiers(ModuleProperties.GREEN_HUE);
                        float blue = (float) applyPropertyModifiers(ModuleProperties.BLUE_HUE);
                        float alpha = (float) applyPropertyModifiers(ModuleProperties.OPACITY);

                        Objects.requireNonNull(level.getServer()).execute(()-> {
                            LuxCapacitorEntity luxCapacitor = new LuxCapacitorEntity(level, playerIn, new Color(red, green, blue, alpha));
//                        NuminaLogger.logDebug("Lux Capacitor Entity is Null?: " + (Objects.isNull(luxCapacitor)));


                            if(level.addFreshEntity(luxCapacitor)) {
                                HeatUtils.heatPlayer(playerIn, energyConsumption / 500);
                                ElectricItemUtils.drainPlayerEnergy(playerIn, (int) energyConsumption, false);
//                            NuminaLogger.logDebug("Lux Capacitor Entity added to world: ");
                            }
                        });
                    }

                    InteractionResultHolder<ItemStack> test = InteractionResultHolder.sidedSuccess(itemStackIn, level.isClientSide());
                    return InteractionResultHolder.sidedSuccess(itemStackIn, level.isClientSide());
                }
                return InteractionResultHolder.fail(itemStackIn);
            }

            @Override
            public double getEnergyUsage() {
                return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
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
                return ToolModuleConfig.luxCapacitorModuleIsAllowed;
            }
        }

        /** ICapabilityProvider ----------------------------------------------------------------------- */
        @Override
        @Nonnull
        public <T> LazyOptional<T> getCapability(@Nonnull final Capability<T> capability, final @Nullable Direction side) {
            final LazyOptional<T> powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}