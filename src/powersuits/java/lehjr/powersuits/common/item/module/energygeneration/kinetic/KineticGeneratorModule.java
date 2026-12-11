package lehjr.powersuits.common.item.module.energygeneration.kinetic;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class KineticGeneratorModule extends AbstractPowerModule {
    public KineticGeneratorModule(Properties properties) {
        super(properties);
    }

    public static class KineticGeneratorTickingCapability extends PlayerTickModule {

        public KineticGeneratorTickingCapability(ItemStack module) {
            super(module, ModuleCategory.ENERGY_GENERATION, ModuleTarget.LEGSONLY);
                            addBaseProperty(ModuleProperties.ENERGY_GENERATION_PER_BLOCK, 2000);
                            addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.ENERGY_GENERATION_PER_BLOCK, 6000, "FE");
                            addBaseProperty(ModuleProperties.MOVEMENT_RESISTANCE, 0.01F);
                            addTradeoffProperty(ModuleProperties.ENERGY_GENERATED, ModuleProperties.MOVEMENT_RESISTANCE, 0.49F, "%");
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
            return false;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, @NotNull ItemStack item,  int moduleIndex) {
            super.onPlayerTickActive(player, level, item,  moduleIndex);
            if (player.getAbilities().flying || player.isPassenger() || player.isFallFlying() || !player.onGround())
                onPlayerTickInactive(player, level, item,  moduleIndex);

            // really hate running this check on every tick but needed for player speed adjustments
            if (ElectricItemUtils.getPlayerEnergy(player) < ElectricItemUtils.getMaxPlayerEnergy(player)) {
                // server side
                if (!level.isClientSide() &&
                    // every 20 ticks
                    (player.level().getGameTime() % 20) == 0 &&
                    // player not jumping, flying, or riding
                    player.onGround()) {
                    double distance = Math.hypot(player.getX() - player.xo, player.getZ() - player.zo);
                    ElectricItemUtils.givePlayerEnergy(player, (int) (distance * 20 * applyPropertyModifiers(ModuleProperties.ENERGY_GENERATION_PER_BLOCK)), false);
                }
            }
            return false;
        }
    }
}
