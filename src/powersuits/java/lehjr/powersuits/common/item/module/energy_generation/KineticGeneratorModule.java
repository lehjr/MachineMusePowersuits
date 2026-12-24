package lehjr.powersuits.common.item.module.energy_generation;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class KineticGeneratorModule extends AbstractPowerModule {
    private static final Map<UUID, Vec3> LAST_POS = new WeakHashMap<>();

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new CapProvider(stack);
    }

    public class CapProvider implements ICapabilityProvider {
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

        class Ticker extends PlayerTickModule {
            public Ticker(ItemStack module) {
                super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.LEGSONLY);
                addBaseProperty(ModuleProperties.ENERGY_GENERATION, EnergyGenerationModuleConfig.kineticGeneratorModuleEnergyGenerationBase);
                addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.ENERGY_GENERATION, EnergyGenerationModuleConfig.kineticGeneratorModuleEnergyGenerationMultiplier, "FE");
                addBaseProperty(ModuleProperties.MOVEMENT_RESISTANCE, EnergyGenerationModuleConfig.kineticGeneratorModuleMovementResistanceBase);
                addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.MOVEMENT_RESISTANCE, EnergyGenerationModuleConfig.kineticGeneratorModuleMovementResistanceMultiplier, "%");
            }

            @Override
            public boolean onPlayerTickActive(Player player, Level level, @NotNull ItemStack item, int moduleIndex) {
                if (level.isClientSide() || !level.dimensionType().hasSkyLight() || (level.getGameTime() % 80) != 0) {
                    return false;
                }

                boolean canRain = level.getBiome(player.blockPosition()).value().hasPrecipitation();
                boolean isRaining = canRain && (level.isRaining() || level.isThundering());
                boolean canSeeSky = !isRaining && level.canSeeSkyFromBelowWater(player.blockPosition().above());

                if (canSeeSky) {
                    float lightLevelScaled = Mth.clamp((level.getBrightness(LightLayer.SKY, player.blockPosition().above()) - level.getSkyDarken()) / 15.0F, 0.0F, 1.0F);
                    if (Float.compare(lightLevelScaled, 0.0F) == 1) {
                        if (level.isDay()) {
                            ElectricItemUtils.givePlayerEnergy(player, (int) (applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_DAY) * lightLevelScaled), false);
                            HeatUtils.heatPlayer(player, applyPropertyModifiers(ModuleProperties.HEAT_GENERATION_DAY) * lightLevelScaled / 2.0);
                        } else {
                            ElectricItemUtils.givePlayerEnergy(player, (int) (applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_NIGHT) * lightLevelScaled), false);
                            HeatUtils.heatPlayer(player, applyPropertyModifiers(ModuleProperties.HEAT_GENERATION_NIGHT) * lightLevelScaled / 2.0);
                        }
                    }
                }
                return false;
            }

            @Override
            public boolean onPlayerTickInactive(Player player, Level level, ItemStack host, int moduleIndex) {
                if (!level.isClientSide()) {
                    LAST_POS.remove(player.getUUID());
                }
                return false;
            }

            @Override
            public int getTier() {
                return 1;
            }

            @Override
            public boolean isAllowed() {
                return EnergyGenerationModuleConfig.kineticGeneratorModuleIsAllowed;
            }
        }

        /** ICapabilityProvider ----------------------------------------------------------------------- */
        @Override
        public <T> LazyOptional<T> getCapability(final Capability<T> capability, final Direction side) {
            final LazyOptional<T> powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}
