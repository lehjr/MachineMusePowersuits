package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.capabilities.player.keystates.IPlayerKeyStates;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.utils.PlayerUtils;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.event.MovementManager;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nonnull;

public class JumpAssistModule extends AbstractPowerModule {

    public JumpAssistModule(Properties properties) {
        super(properties);
    }

    public static class Ticker extends PlayerTickModule {
        public Ticker(@Nonnull ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.LEGSONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.jumpAssistModuleEnergyConsumptionBase, "FE");
            addTradeoffProperty(ModuleProperties.POWER, ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.jumpAssistModuleEnergyConsumptionPowerMultiplier);
            addBaseProperty(ModuleProperties.JUMP_BOOST, MovementModuleConfig.jumpAssistModuleJumpBoostBase, "%");
            addTradeoffProperty(ModuleProperties.POWER, ModuleProperties.JUMP_BOOST, MovementModuleConfig.jumpAssistModuleJumpBoostPowerMultiplier);
            addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.ENERGY_CONSUMPTION, MovementModuleConfig.jumpAssistModuleEnergyConsumptionCompensationMultiplier);
            addBaseProperty(ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.jumpAssistModuleExhaustionCompensationBase, "%");
            addTradeoffProperty(ModuleProperties.COMPENSATION, ModuleProperties.EXHAUSTION_COMPENSATION, MovementModuleConfig.jumpAssistModuleExhaustionCompensationCompensationMultiplier);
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
            return MovementModuleConfig.jumpAssistModuleIsAllowed;
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack item, int moduleIndex) {
            IPlayerKeyStates keyStates = player.getCapability(NuminaCapabilities.PLAYER_KEYSTATES);
            if (keyStates != null && keyStates.getJumpKeyState()) {
                double multiplier = MovementManager.INSTANCE.getPlayerJumpMultiplier(player);
                if (multiplier > 0) {
                    player.setDeltaMovement(player.getDeltaMovement().add(0, 0.15 * Math.min(multiplier, 1), 0));
                    MovementManager.INSTANCE.setPlayerJumpTicks(player, multiplier - 1);
                }
                PlayerUtils.resetFloatKickTicks(player);
//                player.getAbilities().setFlyingSpeed(player.getSpeed() * .2f); // FixMe? What was this for?
            } else {
                MovementManager.INSTANCE.setPlayerJumpTicks(player, 0);
            }
            PlayerUtils.resetFloatKickTicks(player);
            return false;
        }
    }
}
