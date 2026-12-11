package lehjr.powersuits.common.item.module.energygeneration.combustion;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public class CoalGeneratorModule extends AbstractPowerModule {
    public static final String TAG_BURN_TIME = "burnTime";
    public static final String TAG_MAX_BURN_TIME = "maxBurnTime";

    public CoalGeneratorModule(Properties properties) {
        super(properties);
    }

    public static class CoalGeneratorTickingCapability extends PlayerTickModule {
        public CoalGeneratorTickingCapability(ItemStack module) {
            super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.TORSOONLY);
            addBaseProperty(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, EnergyGenerationModuleConfig.combustionGeneratorEnergyGenerationBase, "FE/s");
            addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.ENERGY_GENERATION_PER_BLOCK, EnergyGenerationModuleConfig.combustionGeneratorEnergyGenerationMultiplier, "FE/s");
            addBaseProperty(ModuleProperties.HEAT_GENERATION, EnergyGenerationModuleConfig.combustionGeneratorHeatGenerationBase);
            addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.HEAT_GENERATION, EnergyGenerationModuleConfig.combustionGeneratorHeatGenerationMultiplier);
        }

        @Override
        public boolean onPlayerTickActive(@NonNull Player player, Level level, @NonNull ItemStack item, int moduleIndex) {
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
                    if (!stack.isEmpty() && isValidFuel(stack, level)) {
                        int fuelTicks = getFuelBurnTicks(stack, level);
                        if (fuelTicks > 0) {
                            burnTime = fuelTicks;
                            maxBurnTime = fuelTicks;
                            ItemStackTemplate remainderTemplate = stack.getCraftingRemainder();
                            ItemStack remainder = remainderTemplate != null ? remainderTemplate.create() : ItemStack.EMPTY;
                            stack.shrink(1);
                            if (stack.isEmpty()) {
                                inv.setItem(i, remainder);
                            } else {
                                inv.setItem(i, stack);
                                if (!remainder.isEmpty()) {
                                    if (!inv.add(remainder)) {
                                        level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY(), player.getZ(), remainder));
                                    }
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
                this.module = TagUtils.setModuleInt(getModule(), TAG_BURN_TIME, burnTime);
                this.module = TagUtils.setModuleInt(getModule(), TAG_MAX_BURN_TIME, burnTime > 0 ? maxBurnTime : 0);
            }

            return dirty;
        }

        private static boolean isValidFuel(ItemStack stack, Level level) {
            return getFuelBurnTicks(stack, level) > 0;
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public String getModuleGroup() {
            return "combustion generators";
        }

        @Override
        public boolean isAllowed() {
            return EnergyGenerationModuleConfig.combustionGeneratorIsAllowed;
        }

        private static int getFuelBurnTicks(ItemStack stack, Level level) {
            CookingFuel fuel = stack.get(DataComponents.COOKING_FUEL);
            if (fuel == null || !(level instanceof ServerLevel serverLevel)) {
                return 0;
            }
            LootParams params = new LootParams.Builder(serverLevel).create(LootContextParamSets.EMPTY);
            LootContext context = new LootContext.Builder(params).create(Optional.empty());
            return fuel.burnTime().get(context, 0);
        }
    }
}
