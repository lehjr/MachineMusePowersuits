package lehjr.powersuits.common.item.module.energy_generation;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nullable;

public class KineticGeneratorModule extends AbstractPowerModule {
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
                addBaseProperty(MPSConstants.ENERGY_GENERATION, EnergyGenerationModuleConfig.kineticGeneratorModuleEnergyGenerationBase);
                addTradeoffProperty(MPSConstants.ENERGY_GENERATED, MPSConstants.ENERGY_GENERATION, EnergyGenerationModuleConfig.kineticGeneratorModuleEnergyGenerationMultiplier, "FE");
                addBaseProperty(ModuleProperties.MOVEMENT_RESISTANCE, EnergyGenerationModuleConfig.kineticGeneratorModuleMovementResistanceBase);
                addTradeoffProperty(MPSConstants.ENERGY_GENERATED, ModuleProperties.MOVEMENT_RESISTANCE, EnergyGenerationModuleConfig.kineticGeneratorModuleMovementResistanceMultiplier, "%");
            }

            @Override
            public boolean onPlayerTickActive(Player player, Level level, ItemStack host, int moduleIndex) {
                if (level.isClientSide() || player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || !player.onGround()) {
                    return false;
                }

                if ((level.getGameTime() % 20) == 0 && ElectricItemUtils.getPlayerEnergy(player) < ElectricItemUtils.getMaxPlayerEnergy(player)) {
                    double distance = Math.hypot(player.getX() - player.xo, player.getZ() - player.zo);
                    if (distance > 0.001 && distance <= 2.0) {
                        ElectricItemUtils.givePlayerEnergy(player, (int) (distance * 20 * applyPropertyModifiers(MPSConstants.ENERGY_GENERATION)), false);
                    }
                }
                return false;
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
