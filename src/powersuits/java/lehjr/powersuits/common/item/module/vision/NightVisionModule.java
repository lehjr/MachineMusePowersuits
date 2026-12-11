package lehjr.powersuits.common.item.module.vision;

import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.VisionModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;

public class NightVisionModule extends AbstractPowerModule {
    static final String ADDED = "added";
    static final String REMOVED = "removed";

    public NightVisionModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        boolean added;
        boolean removed;

        public Ticker(@Nonnull ItemStack module) {
            super(module, ModuleCategory.VISION, ModuleTarget.HEADONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, VisionModuleConfig.nightVisionEnergyConsumption, "FE");
            // setting to and loading these just allow values to be persistent when capability reloads
            added = TagUtils.getModuleBoolean(module, ADDED);
            removed = TagUtils.getModuleBoolean(module, REMOVED);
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
            return VisionModuleConfig.nightVisionModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @Nonnull ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }
            double powerDrain = applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
            double totalEnergy = ElectricItemUtils.getPlayerEnergy(player);
            MobEffectInstance nightVisionEffect = player.getEffect(MobEffects.NIGHT_VISION);

            if (totalEnergy > powerDrain) {
                if (nightVisionEffect == null || nightVisionEffect.getDuration() < 500) {
                    MobEffectInstance mobEffectInstance = new MobEffectInstance(MobEffects.NIGHT_VISION, 800, 0, false, false);
                    if (player.addEffect(mobEffectInstance)) {
                        this.added = true;
                        this.removed = false;
                        IModularItem modularItem = NuminaCapabilities.getModularItem(item);
                        if (modularItem != null) {
                            modularItem.setModuleBoolean(MPSRegistryNames.NIGHT_VISION_MODULE, ADDED, true);
                            modularItem.setModuleBoolean(MPSRegistryNames.NIGHT_VISION_MODULE, REMOVED, false);
                        }
                        ElectricItemUtils.drainPlayerEnergy(player, powerDrain, false);
                    }
                }
            } else {
                return onPlayerTickInactive(player, level, item, moduleIndex);
            }
            return false;
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, @Nonnull ItemStack item, int moduleIndex) {
            if (level.isClientSide()) {
                return false;
            }
            if (added && !removed && player.hasEffect(MobEffects.NIGHT_VISION)) {
                player.removeEffect(MobEffects.NIGHT_VISION);
                this.added = false;
                this.removed = true;
                IModularItem modularItem = NuminaCapabilities.getModularItem(item);
                if (modularItem != null) {
                    modularItem.setModuleBoolean(MPSRegistryNames.NIGHT_VISION_MODULE, ADDED, false);
                    modularItem.setModuleBoolean(MPSRegistryNames.NIGHT_VISION_MODULE, REMOVED, true);
                }
            }
            return false;
        }
    }
}
