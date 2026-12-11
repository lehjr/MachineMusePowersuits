package lehjr.powersuits.common.item.module.movement;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.toggleable.ToggleableModule;
import lehjr.numina.common.constants.ModuleProperties;
import lehjr.powersuits.common.config.module.MovementModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

public class ClimbAssistModule extends AbstractPowerModule {
    public ClimbAssistModule(Properties properties) {
        super(properties);
    }

    public static class ClimbAssistCap extends ToggleableModule {
        public ClimbAssistCap(@Nonnull ItemStack module) {
            super(module, ModuleCategory.MOVEMENT, ModuleTarget.LEGSONLY);
            addBaseProperty(ModuleProperties.STEP_HEIGHT, 1.01); // not adjustable for a reason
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
            return MovementModuleConfig.climbAssistModuleIsAllowed;
        }
    }
}
