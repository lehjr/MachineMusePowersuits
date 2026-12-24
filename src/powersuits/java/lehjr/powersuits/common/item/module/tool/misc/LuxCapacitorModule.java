package lehjr.powersuits.common.item.module.tool.misc;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.RightClickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.utils.ElectricItemUtils;
import lehjr.numina.common.utils.HeatUtils;
import lehjr.powersuits.common.config.module.ToolModuleConfig;
import lehjr.powersuits.common.entity.LuxCapacitorEntity;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class LuxCapacitorModule extends AbstractPowerModule {
    public static class RightClickie extends RightClickModule {
        public RightClickie(ItemStack module) {
            super(module, ModuleCategory.TOOL, ModuleTarget.TOOLONLY);
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.luxCapacitorEnergyConsumptionBase, "FE");
            addTradeoffProperty(ModuleProperties.RED, ModuleProperties.RED_HUE, 1.0, "%");
            addTradeoffProperty(ModuleProperties.GREEN, ModuleProperties.GREEN_HUE, 1.0, "%");
            addTradeoffProperty(ModuleProperties.BLUE, ModuleProperties.BLUE_HUE, 1.0, "%");
            addTradeoffProperty(ModuleProperties.ALPHA, ModuleProperties.OPACITY, 1.0, "%");
        }

        @Override
        public InteractionResultHolder<ItemStack> use(ItemStack itemStackIn, Level level, Player playerIn, InteractionHand hand) {
            if (playerIn.getCooldowns().isOnCooldown(itemStackIn.getItem())) {
                return InteractionResultHolder.pass(itemStackIn);
            }

            double energyConsumption = getEnergyUsage();
            if (Double.compare(ElectricItemUtils.getPlayerEnergy(playerIn), energyConsumption) != -1) {
                playerIn.getCooldowns().addCooldown(itemStackIn.getItem(), 15);
                if (!level.isClientSide()) {
                    float red = (float) applyPropertyModifiers(ModuleProperties.RED_HUE);
                    float green = (float) applyPropertyModifiers(ModuleProperties.GREEN_HUE);
                    float blue = (float) applyPropertyModifiers(ModuleProperties.BLUE_HUE);
                    float alpha = (float) applyPropertyModifiers(ModuleProperties.OPACITY);

                    LuxCapacitorEntity luxCapacitor = new LuxCapacitorEntity(level, playerIn, new Color(red, green, blue, alpha));
                    if (level.addFreshEntity(luxCapacitor)) {
                        HeatUtils.heatPlayer(playerIn, energyConsumption / 500.0);
                        ElectricItemUtils.drainPlayerEnergy(playerIn, (int) energyConsumption, false);
                    }
                }
                return InteractionResultHolder.sidedSuccess(itemStackIn, level.isClientSide());
            }
            return InteractionResultHolder.fail(itemStackIn);
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }

        @Override
        public double getEnergyUsage() {
            return applyPropertyModifiers(ModuleProperties.ENERGY_CONSUMPTION);
        }

        @Override
        public int getTier() {
            return 1;
        }

        @Override
        public boolean isAllowed() {
            return ToolModuleConfig.luxCapacitorModuleIsAllowed;
        }
    }
}
