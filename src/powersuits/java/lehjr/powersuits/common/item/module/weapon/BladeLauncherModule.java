package lehjr.powersuits.common.item.module.weapon;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.WeaponModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.entity.SpinningBladeEntity;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;

public class BladeLauncherModule extends AbstractPowerModule {
    public static class RightClickie extends RightClickModule {

        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.WEAPON, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, WeaponModuleConfig.bladeLauncherEnergyConsumption, "FE");
            addBaseProperty(ModuleProperties.BLADE_DAMAGE, WeaponModuleConfig.bladeLauncherSpinningBladeDamage, "pt");
        }

        @Override
        public InteractionResultHolder<ItemStack> use(@Nonnull ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
            if (hand == InteractionHand.MAIN_HAND) {
                if (ElectricItemUtils.getPlayerEnergy(playerIn) > applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION)) {
                    playerIn.startUsingItem(hand);
                    return new InteractionResultHolder<>(InteractionResult.SUCCESS, itemStackIn);
                }
            }
            return new InteractionResultHolder<>(InteractionResult.PASS, itemStackIn);
        }

        @Override
        public void releaseUsing(ItemStack stack, Level levelIn, LivingEntity entityLiving, int timeLeft) {
            if (!levelIn.isClientSide) {
                double energyConsumption = getEnergyUsage();

                if (ElectricItemUtils.getPlayerEnergy(entityLiving) > energyConsumption) {
                    ElectricItemUtils.drainPlayerEnergy(entityLiving, energyConsumption, false);
                    SpinningBladeEntity blade = new SpinningBladeEntity(levelIn, entityLiving);
                    levelIn.addFreshEntity(blade);
                }
            }
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public boolean isAllowed() {
            return WeaponModuleConfig.bladeLauncherIsAllowed;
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
    }
}
