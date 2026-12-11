package lehjr.powersuits.common.item.module.weapon;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.WeaponModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.entity.SpinningBladeEntity;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Objects;

public class BladeLauncherModule extends AbstractPowerModule {
    public BladeLauncherModule(Properties properties) {
        super(properties);
    }

    public static class RightClickie extends PlayerTickModule implements IRightClickModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.WEAPON, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, WeaponModuleConfig.bladeLauncherEnergyConsumption, "FE");
            addBaseProperty(ModuleProperties.BLADE_DAMAGE, WeaponModuleConfig.bladeLauncherSpinningBladeDamage, "pt");
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack itemStackIn, int moduleIndex) {
            return onPlayerTickInactive(player, level, itemStackIn, moduleIndex);
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, ItemStack itemStackIn, int moduleIndex) {
            double timer = TagUtils.getModuleDouble(getModule(), ModuleProperties.COOLDOWN_TIMER);
            if (timer > 0) {
                this.module = TagUtils.setModuleDouble(getModule(), ModuleProperties.COOLDOWN_TIMER, timer - 1 > 0 ? timer - 1 : 0);
                return true;
            }
            return false;
        }

        @Override
        public InteractionResult use(ItemStack host, Level level, Player player, InteractionHand hand) {
            if (hand != InteractionHand.MAIN_HAND) {
                return InteractionResult.PASS;
            }
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(host);
            if (mci == null) {
                return InteractionResult.PASS;
            }

            int moduleIndex = mci.findInstalledModule(getModule());
            double timer = TagUtils.getModuleDouble(getModule(), ModuleProperties.COOLDOWN_TIMER);
            double energyConsumption = getEnergyUsage();

            if (ElectricItemUtils.getPlayerEnergy(player) > energyConsumption && timer == 0) {
                if (!level.isClientSide()) {
                    Objects.requireNonNull(level.getServer()).execute(() -> {
                        mci.setModuleDouble(moduleIndex, ModuleProperties.COOLDOWN_TIMER, 20);
                        player.setItemSlot(hand.asEquipmentSlot(), mci.getModularItemStack());
                        SpinningBladeEntity blade = new SpinningBladeEntity(level, player);
                        if (level.addFreshEntity(blade)) {
                            ElectricItemUtils.drainPlayerEnergy(player, energyConsumption, false);
                        }
                    });
                }
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.FAIL;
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
