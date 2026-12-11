package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.PlayerUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class BlinkDriveModule extends AbstractPowerModule {
    public BlinkDriveModule(Properties properties) {
        super(properties);
    }

    public static class RightClickie extends RightClickModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.blinkDriveModuleRangeBase, "FE");
            addBaseProperty(ModuleProperties.RANGE, MovementModuleConfig.blinkDriveModuleRangeBase, "m");
            addTradeoffProperty(ModuleProperties.RANGE, ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.blinkDriveModuleEnergyConsumptionRangeMultiplier);
            addTradeoffProperty(ModuleProperties.RANGE, ModuleProperties.RANGE, MovementModuleConfig.blinkDriveModuleRangeMultiplier);
        }

        @Override
        public InteractionResult use(ItemStack itemStackIn, Level worldIn, Player playerIn, InteractionHand hand) {
            int range = (int) applyPropertyModifiers(ModuleProperties.RANGE);
            double energyConsumption = getEnergyUsage();
            HitResult hitRayTrace = rayTrace(worldIn, playerIn, ClipContext.Fluid.SOURCE_ONLY, range);
            if (hitRayTrace != null && hitRayTrace.getType() == HitResult.Type.BLOCK) {
                double distance = hitRayTrace.getLocation().distanceTo(playerIn.position());

                // adjust energy consumption for actual distance
                energyConsumption = (int) (energyConsumption * (distance / range));
                if (ElectricItemUtils.drainPlayerEnergy(playerIn, energyConsumption, true) == energyConsumption) {
                    PlayerUtils.resetFloatKickTicks(playerIn);
                    ElectricItemUtils.drainPlayerEnergy(playerIn, energyConsumption, false);
                    worldIn.playSound(playerIn, playerIn.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 0.5F,
                        0.4F / ((float) Math.random() * 0.4F + 0.8F));
                    PlayerUtils.teleportEntity(playerIn, hitRayTrace);
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        }

        @Override
        public int getTier() {
            return 2;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return MovementModuleConfig.blinkDriveModuleIsAllowed;
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }
}
