package lehjr.powersuits.common.item.module.tool.misc;

import lehjr.numina.common.capabilities.inventory.modechanging.IModeChangingItem;
import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.rightclick.IRightClickModule;
import lehjr.numina.common.capabilities.module.tickable.PlayerTickModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.numina.common.math.Color;
import lehjr.numina.common.registration.NuminaCapabilities;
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
            addBaseProperty(ModuleProperties.ENERGY_CONSUMPTION, ToolModuleConfig.luxCapacitorEnergyConsumptionBase, "FE");
            addTradeoffProperty(ModuleProperties.RED, ModuleProperties.RED_HUE, 1.0, "%");
            addTradeoffProperty(ModuleProperties.GREEN, ModuleProperties.GREEN_HUE, 1.0, "%");
            addTradeoffProperty(ModuleProperties.BLUE, ModuleProperties.BLUE_HUE, 1.0, "%");
            addTradeoffProperty(ModuleProperties.ALPHA, ModuleProperties.OPACITY, 1.0, "%");
        }

        @Override
        public boolean onPlayerTickActive(Player player, Level level, ItemStack itemStackIn, int moduleIndex) {
            return onPlayerTickInactive(player, level, itemStackIn,  moduleIndex);
        }

        @Override
        public boolean onPlayerTickInactive(Player player, Level level, ItemStack itemStackIn,  int moduleIndex) {
            double timer = TagUtils.getModuleDouble(getModule(), ModuleProperties.COOLDOWN_TIMER);
            if (timer > 0) {
                this.module = TagUtils.setModuleDouble(getModule(), ModuleProperties.COOLDOWN_TIMER, timer - 1 > 0 ? timer - 1 : 0);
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
        public InteractionResult use(ItemStack host, Level level, Player player, InteractionHand hand) {
            IModeChangingItem mci = NuminaCapabilities.getModeChangingModularItem(host);
            if(mci == null){
                return InteractionResult.PASS;
            }
            int moduleIndex = mci.findInstalledModule(getModule());

            double timer = TagUtils.getModuleDouble(getModule(), ModuleProperties.COOLDOWN_TIMER);
            double energyConsumption = getEnergyUsage();

            if (ElectricItemUtils.getPlayerEnergy(player) > energyConsumption && timer == 0) {
                if (!level.isClientSide()) {

                    float red = (float) applyPropertyModifiers(ModuleProperties.RED_HUE);
                    float green = (float) applyPropertyModifiers(ModuleProperties.GREEN_HUE);
                    float blue = (float) applyPropertyModifiers(ModuleProperties.BLUE_HUE);
                    float alpha = (float) applyPropertyModifiers(ModuleProperties.OPACITY);

                    Objects.requireNonNull(level.getServer()).execute(() -> {
                        mci.setModuleDouble(moduleIndex, ModuleProperties.COOLDOWN_TIMER, 20);
                        player.setItemSlot(hand.asEquipmentSlot(), mci.getModularItemStack());
                        LuxCapacitorEntity luxCapacitor = new LuxCapacitorEntity(level, player, new Color(red, green, blue, alpha));
                        if (level.addFreshEntity(luxCapacitor)) {
                            HeatUtils.heatPlayer(player, energyConsumption / 500);
                            ElectricItemUtils.drainPlayerEnergy(player, (int) energyConsumption, false);
                        }
                    });
                }

                return InteractionResult.SUCCESS;
            }
            return InteractionResult.FAIL;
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
        public String getModuleGroup() {
            return "";
        }

        @Override
        public boolean isAllowed() {
            return ToolModuleConfig.luxCapacitorModuleIsAllowed;
        }
    }
}
