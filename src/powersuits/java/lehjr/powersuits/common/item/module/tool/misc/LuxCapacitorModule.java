package lehjr.powersuits.common.item.module.tool.misc;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.numina.common.utils.TagUtils;
import lehjr.powersuits.common.config.module.ToolModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.entity.LuxCapacitorEntity;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Objects;

public class LuxCapacitorModule extends AbstractPowerModule {
    public LuxCapacitorModule(Properties properties) {
        super(properties);
    }

    public static class RightClickie extends PlayerTickModule implements IRightClickModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
            addBaseProperty(MPSConstants.ENERGY_CONSUMPTION, ToolModuleConfig.luxCapacitorEnergyConsumptionBase, "FE");
            addTradeoffProperty(MPSConstants.RED, MPSConstants.RED_HUE, 1.0, "%");
            addTradeoffProperty(MPSConstants.GREEN, MPSConstants.GREEN_HUE, 1.0, "%");
            addTradeoffProperty(MPSConstants.BLUE, MPSConstants.BLUE_HUE, 1.0, "%");
            addTradeoffProperty(MPSConstants.ALPHA, MPSConstants.OPACITY, 1.0, "%");
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack itemStackIn, int moduleIndex) {
            return onPlayerTickInactive(player, level, itemStackIn,  moduleIndex);
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, ItemStack itemStackIn,  int moduleIndex) {
            double timer = TagUtils.getModularItemDouble(itemStackIn, MPSConstants.COOLDOWN_TIMER);
            if (timer > 0) {
                TagUtils.setModularItemDouble(itemStackIn, MPSConstants.COOLDOWN_TIMER, timer - 1 > 0 ? timer - 1 : 0);
                return true;
            }
            return false;
        }

        @Override
        public ItemStack toggleModule(boolean online) {
            return getModule();
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public InteractionResult use(ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
            double energyConsumption = getEnergyUsage();
            double timer = TagUtils.getModularItemDouble(itemStackIn, MPSConstants.COOLDOWN_TIMER);

            if (ElectricItemUtils.getPlayerEnergy(playerIn) > energyConsumption && timer == 0) {
                if (!level.isClientSide()) {
                    TagUtils.setModularItemDouble(itemStackIn, MPSConstants.COOLDOWN_TIMER, 15);
                    float red = (float) applyPropertyModifiers(MPSConstants.RED_HUE);
                    float green = (float) applyPropertyModifiers(MPSConstants.GREEN_HUE);
                    float blue = (float) applyPropertyModifiers(MPSConstants.BLUE_HUE);
                    float alpha = (float) applyPropertyModifiers(MPSConstants.OPACITY);

                    Objects.requireNonNull(level.getServer()).execute(() -> {
                        LuxCapacitorEntity luxCapacitor = new LuxCapacitorEntity(level, playerIn, new Color(red, green, blue, alpha));
                        if (level.addFreshEntity(luxCapacitor)) {
                            HeatUtils.heatPlayer(playerIn, energyConsumption / 500);
                            ElectricItemUtils.drainPlayerEnergy(playerIn, (int) energyConsumption, false);
                        }
                    });
                }

                return InteractionResult.SUCCESS;
            }
            return InteractionResult.FAIL;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(MPSConstants.ENERGY_CONSUMPTION);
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
            return ToolModuleConfig.luxCapacitorModuleIsAllowed;
        }
    }
}
