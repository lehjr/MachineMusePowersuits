package lehjr.powersuits.common.item.module.energygeneration.combustion;

import lehjr.numina.common.capabilities.module.powermodule.IPowerModule;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class CoalGeneratorModule extends AbstractPowerModule {
    public static final String TAG_BURN_TIME = "burnTime";
    public static final String TAG_MAX_BURN_TIME = "maxBurnTime";

    public CoalGeneratorModule() {
        super();
    }

    @Nullable
    @Override
    public ICapabilityProvider initCapabilities(ItemStack stack, @Nullable CompoundTag nbt) {
        return new CapProvider(stack);
    }

    public static class CapProvider implements ICapabilityProvider {
        private final Ticker ticker;
        private final LazyOptional<IPowerModule> powerModuleHolder;

        public CapProvider(@Nonnull ItemStack module) {
            this.ticker = new Ticker(module);
            this.powerModuleHolder = LazyOptional.of(() -> {
                ticker.loadCapValues();
                return ticker;
            });
        }

        static class Ticker extends PlayerTickModule {
            public Ticker(ItemStack module) {
                super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.TORSOONLY);
                addBaseProperty(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, EnergyGenerationModuleConfig.combustionGeneratorEnergyGenerationBase, "FE/s");
                addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.ENERGY_GENERATION_PER_BLOCK, EnergyGenerationModuleConfig.combustionGeneratorEnergyGenerationMultiplier, "FE/s");
                addBaseProperty(ModuleProperties.HEAT_GENERATION, EnergyGenerationModuleConfig.combustionGeneratorHeatGenerationBase);
                addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.HEAT_GENERATION, EnergyGenerationModuleConfig.combustionGeneratorHeatGenerationMultiplier);
            }

            @Override
            public boolean onPlayerTickActive(@Nonnull Player player, Level level, @Nonnull ItemStack item, int moduleIndex) {
                if (level.isClientSide() || (level.getGameTime() % 20) != 0) {
                    return false;
                }

                double maxEnergy = ElectricItemUtils.getMaxPlayerEnergy(player);
                double currEnergy = ElectricItemUtils.getPlayerEnergy(player);
                if (currEnergy >= maxEnergy) {
                    return false;
                }

                int burnTime = TagUtils.getModuleInt(getModule(), TAG_BURN_TIME);
                int maxBurnTime = TagUtils.getModuleInt(getModule(), TAG_MAX_BURN_TIME);
                boolean dirty = false;

                // Pull a new piece of fuel from inventory if not currently burning
                if (burnTime <= 0) {
                    Inventory inv = player.getInventory();
                    for (int i = 0; i < inv.getContainerSize(); i++) {
                        ItemStack stack = inv.getItem(i);
                        if (!stack.isEmpty()) {
                            int fuelTicks = getFuelBurnTicks(stack);
                            if (fuelTicks > 0) {
                                burnTime = fuelTicks;
                                maxBurnTime = fuelTicks;
                                ItemStack remainder = stack.getCraftingRemainingItem();
                                stack.shrink(1);
                                if (stack.isEmpty()) {
                                    inv.setItem(i, remainder);
                                } else {
                                    inv.setItem(i, stack);
                                    if (!remainder.isEmpty() && !inv.add(remainder)) {
                                        level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY(), player.getZ(), remainder));
                                    }
                                }
                                dirty = true;
                                break;
                            }
                        }
                    }
                }

                if (burnTime > 0) {
                    // Higher output tradeoff consumes fuel ticks proportionally faster
                    double outputMultiplier = applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_PER_BLOCK) / 400.0;
                    int ticksConsumed = Math.max(20, (int) Math.round(20.0 * outputMultiplier));
                    int actualTicks = Math.min(burnTime, ticksConsumed);
                    double fraction = actualTicks / (double) ticksConsumed;

                    double energyToGive = applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_PER_BLOCK) * fraction;
                    double heatToAdd = applyPropertyModifiers(ModuleProperties.HEAT_GENERATION) * fraction;

                    ElectricItemUtils.givePlayerEnergy(player, energyToGive, false);
                    HeatUtils.heatPlayer(player, heatToAdd);

                    burnTime = Math.max(0, burnTime - actualTicks);
                    dirty = true;
                }

                if (dirty) {
                    TagUtils.setModuleInt(getModule(), TAG_BURN_TIME, burnTime);
                    TagUtils.setModuleInt(getModule(), TAG_MAX_BURN_TIME, burnTime > 0 ? maxBurnTime : 0);
                }

                return dirty;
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
                return EnergyGenerationModuleConfig.combustionGeneratorIsAllowed;
            }

            private static int getFuelBurnTicks(ItemStack stack) {
                return ForgeHooks.getBurnTime(stack, RecipeType.SMELTING);
            }
        }

        @Override
        @Nonnull
        public <T> LazyOptional<T> getCapability(@Nonnull final Capability<T> capability, final @Nullable Direction side) {
            final LazyOptional<T> powerModuleCapability = NuminaCapabilities.Module.POWER_MODULE.orEmpty(capability, powerModuleHolder);
            if (powerModuleCapability.isPresent()) {
                return powerModuleCapability;
            }
            return LazyOptional.empty();
        }
    }
}
