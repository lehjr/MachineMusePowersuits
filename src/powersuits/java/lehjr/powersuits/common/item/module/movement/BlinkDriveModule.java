package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.PlayerUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class BlinkDriveModule extends AbstractPowerModule {
    public static class RightClickie extends RightClickModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.blinkDriveModuleEnergyConsumptionBase, "FE");
            addBaseProperty(ModuleProperties.RANGE, MovementModuleConfig.blinkDriveModuleRangeBase, "m");
            addTradeoffProperty(ModuleProperties.RANGE, ModuleProperties.ENERGY_CONSUMPTION,
                MovementModuleConfig.blinkDriveModuleEnergyConsumptionRangeMultiplier);
            addTradeoffProperty(ModuleProperties.RANGE, ModuleProperties.RANGE, MovementModuleConfig.blinkDriveModuleRangeMultiplier);
        }

        @Override
        public InteractionResultHolder<ItemStack> use(ItemStack itemStackIn, Level worldIn, Player playerIn, InteractionHand hand) {
            if (!isModuleOnline()) {
                return InteractionResultHolder.pass(itemStackIn);
            }

            double range = applyPropertyModifiers(ModuleProperties.RANGE);
            if (Double.compare(range, 0.0) != 1) {
                return InteractionResultHolder.pass(itemStackIn);
            }

            HitResult hitRayTrace = rayTrace(worldIn, playerIn, ClipContext.Fluid.NONE, (int) Math.round(range));
            if (hitRayTrace != null && hitRayTrace.getType() == HitResult.Type.BLOCK) {
                double distance = hitRayTrace.getLocation().distanceTo(playerIn.position());
                double energyConsumption = getEnergyUsage() * (distance / range);

                if (Double.compare(ElectricItemUtils.getPlayerEnergy(playerIn), energyConsumption) != -1) {
                    PlayerUtils.resetFloatKickTicks(playerIn);
                    ElectricItemUtils.drainPlayerEnergy(playerIn, energyConsumption, false);
                    worldIn.playSound(playerIn, playerIn.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 0.5F,
                        0.4F / ((float) Math.random() * 0.4F + 0.8F));
                    PlayerUtils.teleportEntity(playerIn, hitRayTrace);
                    return InteractionResultHolder.success(itemStackIn);
                }
            }
            return InteractionResultHolder.pass(itemStackIn);
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public int getTier() {
            return 2;
        }

        @Override
        public boolean isAllowed() {
            return MovementModuleConfig.blinkDriveModuleIsAllowed;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }
    }
}
