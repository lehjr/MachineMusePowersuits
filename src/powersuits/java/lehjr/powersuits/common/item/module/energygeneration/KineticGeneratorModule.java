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

public class KineticGeneratorModule extends AbstractPowerModule {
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
            if (level.isClientSide() || player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || !player.onGround()) {
                return false;
            }

            if ((level.getGameTime() % 20) == 0 && ElectricItemUtils.getPlayerEnergy(player) < ElectricItemUtils.getMaxPlayerEnergy(player)) {
                double distance = Math.hypot(player.getX() - player.xo, player.getZ() - player.zo);
                if (distance > 0.001 && distance <= 2.0) {
                    ElectricItemUtils.givePlayerEnergy(player, (int) (distance * 20 * applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION)), false);
                }
            }
            return false;
        }
    }
}
