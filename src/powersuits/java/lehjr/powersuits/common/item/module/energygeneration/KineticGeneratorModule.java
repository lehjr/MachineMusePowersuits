package lehjr.powersuits.common.item.module.energygeneration;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.config.module.EnergyGenerationModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class KineticGeneratorModule extends AbstractPowerModule {
    private static final Map<UUID, Vec3> LAST_POS = new WeakHashMap<>();

    public KineticGeneratorModule(Properties properties) {
        super(properties);
    }

    public static class KineticGeneratorTickingCapability extends PlayerTickModule {

        public KineticGeneratorTickingCapability(ItemStack module) {
            super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.LEGSONLY);
            addBaseProperty(ModuleProperties.ENERGY_GENERATION, EnergyGenerationModuleConfig.kineticGeneratorModuleEnergyGenerationBase);
            addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.ENERGY_GENERATION, EnergyGenerationModuleConfig.kineticGeneratorModuleEnergyGenerationMultiplier, "FE");
            addBaseProperty(ModuleProperties.MOVEMENT_RESISTANCE, EnergyGenerationModuleConfig.kineticGeneratorModuleMovementResistanceBase);
            addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.MOVEMENT_RESISTANCE, EnergyGenerationModuleConfig.kineticGeneratorModuleMovementResistanceMultiplier, "%");
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return EnergyGenerationModuleConfig.kineticGeneratorModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack host, int moduleIndex) {
            if (level.isClientSide() || (level.getGameTime() % 20) != 0) {
                return false;
            }

            Vec3 currentPos = player.position();
            Vec3 prevPos = LAST_POS.put(player.getUUID(), currentPos);

            if (prevPos == null || player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || !player.onGround()) {
                return false;
            }

            double distance = Math.hypot(currentPos.x - prevPos.x, currentPos.z - prevPos.z);
            if (Double.compare(distance, 0.05) == 1 && Double.compare(distance, 16.0) != 1) {
                if (Double.compare(ElectricItemUtils.getPlayerEnergy(player), ElectricItemUtils.getMaxPlayerEnergy(player)) == -1) {
                    int generated = (int) Math.round(distance * applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION));
                    if (generated > 0) {
                        ElectricItemUtils.givePlayerEnergy(player, generated, false);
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
    }
}
