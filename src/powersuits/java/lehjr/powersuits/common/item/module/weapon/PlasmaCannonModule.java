package lehjr.powersuits.common.item.module.weapon;

import lehjr.numina.common.capabilities.module.chargable.IChargeableModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.MathUtils;
import lehjr.powersuits.common.config.module.WeaponModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.entity.PlasmaBallEntity;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;

public class PlasmaCannonModule extends AbstractPowerModule {

    public PlasmaCannonModule(Properties properties) {
        super(properties);
    }

    public static class RightClickie extends RightClickModule implements IChargeableModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.WEAPON, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_PER_TICK, WeaponModuleConfig.plasmaCannonEnergyPerTickBase, "FE");
            addBaseProperty(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, WeaponModuleConfig.plasmaCannonDamageAtFullChargeBase, "pt");
            addTradeoffProperty(ModuleProperties.AMPERAGE, ModuleProperties.ENERGY_PER_TICK, WeaponModuleConfig.plasmaCannonEnergyPerTickAmperageMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.AMPERAGE, ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE, WeaponModuleConfig.plasmaCannonDamageAtFullChargeAmperageMultiplier, "pt");
            addTradeoffProperty(ModuleProperties.VOLTAGE, ModuleProperties.ENERGY_PER_TICK, WeaponModuleConfig.plasmaCannonEnergyPerTickVoltageMultiplier, "FE");
            addTradeoffProperty(ModuleProperties.VOLTAGE, ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS, WeaponModuleConfig.plasmaCannonExplosivenessVoltageMultiplier, ModuleProperties.CREEPER);
        }

        @Override
        public float getChargePercent(ItemStack host, LivingEntity user) {
            if (!user.isUsingItem() || !ItemStack.matches(host, user.getUseItem())) {
                return 0.0F;
            }
            int actualCount = host.getUseDuration(user) - user.getUseItemRemainingTicks();
            return Math.min(actualCount, 50.0F) * 0.02F;
        }

        @Override
        public InteractionResult use(@Nonnull ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
            if (hand == InteractionHand.MAIN_HAND && ElectricItemUtils.getPlayerEnergy(playerIn) > getEnergyUsage()) {
                playerIn.startUsingItem(hand);
                return InteractionResult.CONSUME;
            }
            return InteractionResult.FAIL;
        }

        @Override
        public void releaseUsing(@Nonnull ItemStack stack, Level levelIn, LivingEntity entityLiving, int timeLeft) {
            int chargeTicks = (int) MathUtils.clampDouble(stack.getUseDuration(entityLiving) - timeLeft, 10, 50);

            if (!levelIn.isClientSide() && entityLiving instanceof Player player && levelIn.getServer() != null) {
                double chargePercent = chargeTicks * 0.02; // chargeticks/50
                double energyConsumption = getEnergyUsage() * chargePercent;
                if (ElectricItemUtils.getPlayerEnergy(player) > energyConsumption) {
                    float explosiveness = (float) (applyPropertyModifiers(ModuleProperties.PLASMA_CANNON_EXPLOSIVENESS) * chargePercent);
                    float damagingness = (float) (applyPropertyModifiers(ModuleProperties.PLASMA_CANNON_DAMAGE_AT_FULL_CHARGE) * chargePercent);
                    levelIn.getServer().execute(() -> {
                        PlasmaBallEntity plasmaBolt = new PlasmaBallEntity(levelIn, player, explosiveness, damagingness, (float) chargePercent);
                        if (levelIn.addFreshEntity(plasmaBolt)) {
                            HeatUtils.heatPlayer(player, energyConsumption / 5000F * chargePercent);
                            ElectricItemUtils.drainPlayerEnergy(player, (int) energyConsumption, false);
                        }
                    });
                }
            }
        }

        @Override
        public int getTier() {
            return 3;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return WeaponModuleConfig.plasmaCannonIsAllowed;
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_PER_TICK);
        }
    }
}
