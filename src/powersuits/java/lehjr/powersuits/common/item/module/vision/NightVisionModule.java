package lehjr.powersuits.common.item.module.vision;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.VisionModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nullable;

public class NightVisionModule extends AbstractPowerModule {
    @Nullable
    @Override
    public ICapabilityProvider initCapabilities (ItemStack stack, @Nullable CompoundTag nbt){
        return new CapProvider(stack);
    }

    public static class CapProvider implements ICapabilityProvider {
        ItemStack module;
        private final Ticker ticker;
        private final LazyOptional<IPowerModule> powerModuleHolder;

        public CapProvider(ItemStack module) {
            this.module = module;
            this.ticker = new Ticker(module);
            powerModuleHolder = LazyOptional.of(() -> {
                ticker.loadCapValues();
                return ticker;
            });
        }

        static final String ADDED = "added";
        static final String REMOVED = "removed";

        public static class Ticker extends PlayerTickModule {
            boolean added;
            boolean removed;

            public Ticker(ItemStack module) {
                super(module, ModuleCategory.VISION, ModuleTarget.HEADONLY);
                addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, VisionModuleConfig.nightVisionEnergyConsumption, "FE");
                // setting to and loading these just allow values to be persistant when capability reloads
                added = TagUtils.getModuleBoolean(module, ADDED);
                removed = TagUtils.getModuleBoolean(module, REMOVED);
            }

            //        int tick = 0; // cooldown timer because firing too quickly will crash things and this doesn't need to fire that rapidly anyway

            @Override
            public int getTier() {
                return 1;
            }

            @Override
            public boolean isAllowed() {
                return VisionModuleConfig.nightVisionModuleIsAllowed;
            }

            @Override
            public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
                if (level.isClientSide()) {
                    return false;
                }
                double energyUsage = getEnergyUsage();
                if (ElectricItemUtils.getPlayerEnergy(player) >= energyUsage) {
                    MobEffectInstance nightVision = player.getEffect(MobEffects.NIGHT_VISION);
                    if (nightVision == null || nightVision.getDuration() <= 210) {
                        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0, false, false, false));
                    }
                    ElectricItemUtils.drainPlayerEnergy(player, energyUsage, false);
                } else {
                    onPlayerTickInactive(player, level, item, moduleIndex);
                }
                return false;
            }

            @Override
            public boolean onPlayerTickInactive(Player player, Level level, ItemStack item, int moduleIndex) {
                if (!level.isClientSide()) {
                    MobEffectInstance nightVision = player.getEffect(MobEffects.NIGHT_VISION);
                    if (nightVision != null && nightVision.getDuration() <= 220) {
                        player.removeEffect(MobEffects.NIGHT_VISION);
                    }
                }
                return false;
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