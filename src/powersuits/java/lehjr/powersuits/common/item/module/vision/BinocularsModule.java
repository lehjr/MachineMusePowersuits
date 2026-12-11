package lehjr.powersuits.common.item.module.vision;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.toggleable.ToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.powersuits.common.config.module.VisionModuleConfig;
import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.item.ItemStack;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 1:08 AM, 4/24/13
 * <p>
 * Ported to Java by lehjr on 10/11/16.
 */
public class BinocularsModule extends AbstractPowerModule {
    public BinocularsModule(Properties properties) {
        super(properties);
    }

    public static class BinocularCap extends ToggleableModule {

        public BinocularCap(ItemStack module) {
            super(module, ModuleCategory.VISION, ModuleTarget.HEADONLY);
            addBaseProperty(ModuleProperties.FOV, VisionModuleConfig.binocularsModuleFOVBase);
            addTradeoffProperty(ModuleProperties.FIELD_OF_VIEW, ModuleProperties.FOV, VisionModuleConfig.binocularsModuleFOVFieldOfViewMultiplier, "%");
        }

        @Override
        public boolean isAllowed() {
            return VisionModuleConfig.binocularsModuleIsAllowed;
        }

        @Override
        public int getTier() {
            return 2;
        }

        @Override
        public String getModuleGroup() {
            return "";
        }
    }
}
