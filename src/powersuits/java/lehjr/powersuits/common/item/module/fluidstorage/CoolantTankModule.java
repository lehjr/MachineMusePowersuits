package lehjr.powersuits.common.item.module.fluidstorage;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.registration.NuminaCodecs;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.FluidStorageConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.ItemAccessFluidHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class CoolantTankModule extends AbstractPowerModule {
    public CoolantTankModule(Properties properties) {
        super(properties);
    }

    public static class FluidHandlerItemStackMPS extends ItemAccessFluidHandler {
        /**
         * @param itemAccess The ItemAccess wrapping the container ItemStack.
         * @param tier the module tier
         */
        public FluidHandlerItemStackMPS(ItemAccess itemAccess, int tier) {
            super(itemAccess, NuminaCodecs.ITEM_FLUID_CODEC, getCapacity(tier));
        }

        // TODO: different fluids for different tier modules
        @Override
        public boolean isValid(int index, FluidResource resource) {
            return resource.is(Fluids.WATER);
        }

        // returns The maximum capacity of this fluid tank. Set with config value based on tier
        static int getCapacity(int tier) {
            return switch (tier) {
                case 1 -> FluidStorageConfig.coolantTankModuleCapacity1;
                case 2 -> FluidStorageConfig.coolantTankModuleCapacity2;
                case 3 -> FluidStorageConfig.coolantTankModuleCapacity3;
                case 4 -> FluidStorageConfig.coolantTankModuleCapacity4;
                default -> 0;
            };
        }
    }

    public static class Ticker extends PlayerTickModule {
        int tier;

        public Ticker(ItemStack module, int tier) {
            super(module, ModuleCategory.FLUID_STORAGE, ModuleTarget.TORSOONLY);
            this.tier = tier;
            switch (tier) {
            case 1 -> {
                addBaseProperty(ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentBase1);
                addTradeoffProperty(ModuleProperties.ACTIVATION_PERCENT, ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentMultiplier1, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.COOLING_BONUS, FluidStorageConfig.coolantTankModuleEnergyConsumptionCoolingBonusMultiplier1, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.ENERGY_CONSUMPTION, FluidStorageConfig.coolantTankModuleEnergyConsumptionMultiplier1, "RF/t");
            }
            case 2 -> {
                addBaseProperty(ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentBase2);
                addTradeoffProperty(ModuleProperties.ACTIVATION_PERCENT, ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentMultiplier2, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.COOLING_BONUS, FluidStorageConfig.coolantTankModuleEnergyConsumptionCoolingBonusMultiplier2, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.ENERGY_CONSUMPTION, FluidStorageConfig.coolantTankModuleEnergyConsumptionMultiplier2, "RF/t");
            }
            case 3 -> {
                addBaseProperty(ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentBase3);
                addTradeoffProperty(ModuleProperties.ACTIVATION_PERCENT, ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentMultiplier3, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.COOLING_BONUS, FluidStorageConfig.coolantTankModuleEnergyConsumptionCoolingBonusMultiplier3, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.ENERGY_CONSUMPTION, FluidStorageConfig.coolantTankModuleEnergyConsumptionMultiplier3, "RF/t");
            }
            case 4 -> {
                addBaseProperty(ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentBase4);
                addTradeoffProperty(ModuleProperties.ACTIVATION_PERCENT, ModuleProperties.HEAT_ACTIVATION_PERCENT, FluidStorageConfig.coolantTankModuleHeatActivationPercentMultiplier4, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.COOLING_BONUS, FluidStorageConfig.coolantTankModuleEnergyConsumptionCoolingBonusMultiplier4, "%");
                addTradeoffProperty(ModuleProperties.ENERGY_CONSUMPTION, ModuleProperties.ENERGY_CONSUMPTION, FluidStorageConfig.coolantTankModuleEnergyConsumptionMultiplier4, "RF/t");
            }
            }
        }

        @Override
        public int getTier() {
            return tier;
        }

        @Override
        public String getModuleGroup() {
            return MPSConstants.MOD_ID + ":coolant_tank";
        }

        @Override
        public boolean isAllowed() {
            return switch (this.tier) {
                case 1 -> FluidStorageConfig.coolantTankModuleIsAllowed1;
                case 2 -> FluidStorageConfig.coolantTankModuleIsAllowed2;
                case 3 -> FluidStorageConfig.coolantTankModuleIsAllowed3;
                case 4 -> FluidStorageConfig.coolantTankModuleIsAllowed4;
                default -> false;
            };
        }

        // one heat unit per 5 mB of water
        static final double coolingFactor = 1.0 / 5.0;

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
            boolean ret = false;
            ItemStack moduleStack = getModule();
            IModularItem iModularItem = NuminaCapabilities.getModularItem(item);
            ResourceHandler<FluidResource> fluidHandler;
            if(iModularItem!= null) {
                fluidHandler = moduleStack.getCapability(Capabilities.Fluid.ITEM, ItemAccess.forHandlerIndex(iModularItem, moduleIndex));
            } else {
                fluidHandler = moduleStack.getCapability(Capabilities.Fluid.ITEM, ItemAccess.forStack(moduleStack));
            }

            if (fluidHandler == null || fluidHandler.size() == 0) {
                return false;
            }

            // Fill if player in some sort of water
            if (level.getGameTime() % 10 == 0) {
                int maxFluid = fluidHandler.getCapacityAsInt(0, FluidResource.of(Fluids.WATER));
                int currentFluid = fluidHandler.getAmountAsInt(0);

                // fill the tank
                if (currentFluid < maxFluid) {
                    BlockPos pos = player.blockPosition();
                    BlockState blockstate = level.getBlockState(pos);

                    // fill by being in water
                    if (player.isInWater() && blockstate.getBlock() != Blocks.BUBBLE_COLUMN) {
                        if (blockstate.getBlock() instanceof BucketPickup bucketPickup && blockstate.getFluidState().is(Fluids.WATER)) {
                            if (maxFluid - currentFluid >= 1000) {
                                int inserted = 0;
                                try (Transaction tx = Transaction.openRoot()) {
                                    inserted = fluidHandler.insert(FluidResource.of(Fluids.WATER), 1000, tx);
                                    if (!level.isClientSide() && inserted == 1000) {
                                        if (!bucketPickup.pickupBlock(player, level, pos, blockstate).isEmpty()) {
                                            tx.commit();
                                        }
                                    }
                                }
                                if (inserted == 1000) {
                                    ret = true;
                                    player.playSound(SoundEvents.BUCKET_FILL, 1.0F, 1.0F);
                                }
                            }
                        }
                        // fill by being in the rain or bubble column
                    } else if (player.isInWaterOrRain()) {
                        int inserted = 0;
                        try (Transaction tx = Transaction.openRoot()) {
                            inserted = fluidHandler.insert(FluidResource.of(Fluids.WATER), 100, tx);
                            if (!level.isClientSide() && inserted > 0) {
                                tx.commit();
                            }
                        }
                        if (inserted > 0) {
                            ret = true;
                            player.playSound(SoundEvents.BUCKET_FILL, 1.0F, 1.0F);
                        }
                    }
                }
            }

            // Apply cooling
            double currentHeat = HeatUtils.getPlayerHeat(player).currentHeat();
            double maxHeat = HeatUtils.getPlayerHeat(player).maxHeat();
            if ((currentHeat / maxHeat) >= applyPropertyModifiers(ModuleProperties.HEAT_ACTIVATION_PERCENT)) {
                // cool from electric system first
                double coolAmount = Math.min(applyPropertyModifiers(ModuleProperties.COOLING_BONUS), currentHeat);
                double energyUsage = coolAmount * applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
                if (ElectricItemUtils.getPlayerEnergy(player) >= energyUsage) {
                    HeatUtils.coolPlayer(player, applyPropertyModifiers(ModuleProperties.COOLING_BONUS));
                    currentHeat = HeatUtils.getPlayerHeat(player).currentHeat();
                    ElectricItemUtils.drainPlayerEnergy(player, (int) energyUsage, false);
                    if (coolAmount > 0) {
                        ret = true;
                        level.playSound(player, player.blockPosition(), SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.MASTER, 1.0F, 1.0F);
                        for (int i = 0; i < 4; i++) {
                            level.addAlwaysVisibleParticle(ParticleTypes.SMOKE, player.getX(), player.getY() + 0.5, player.getZ(), 0.0D, 0.0D, 0.0D);
                        }
                    }
                    // cool from liquid at 200 per bucket
                    int toDrain = (int) Math.min(1000, currentHeat / coolingFactor);
                    int drained = 0;
                    if (toDrain > 0) {
                        try (Transaction tx = Transaction.openRoot()) {
                            drained = fluidHandler.extract(FluidResource.of(Fluids.WATER), toDrain, tx);
                            if (!level.isClientSide() && drained > 0) {
                                tx.commit();
                            }
                        }
                    }
                    coolAmount = drained * coolingFactor;
                    HeatUtils.coolPlayer(player, coolAmount);
                    if (coolAmount > 0) {
                        ret = true;
                        level.playSound(player, player.blockPosition(), SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.MASTER, 1.0F, 1.0F);
                        for (int i = 0; i < 4; i++) {
                            level.addAlwaysVisibleParticle(ParticleTypes.SMOKE, player.getX(), player.getY() + 0.5, player.getZ(), 0.0D, 0.0D, 0.0D);
                        }
                    }
                }
            }
            return ret;
        }
    }
}
