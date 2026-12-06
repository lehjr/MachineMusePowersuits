package lehjr.powersuits.common.item.module.environmental;

import lehjr.numina.common.capabilities.module.powermodule.ModuleCategory;
import lehjr.numina.common.capabilities.module.powermodule.ModuleTarget;
import lehjr.numina.common.capabilities.module.powermodule.PowerModule;
import lehjr.powersuits.common.config.module.EnvironmentalModuleConfig;
import lehjr.powersuits.common.item.module.AbstractPowerModule;
import net.minecraft.world.item.ItemStack;

public class PiglinPacificationModule extends AbstractPowerModule {
    public PiglinPacificationModule(Properties properties) {
        super(properties);
    }

    public static class PiglinPacificationCap extends PowerModule {
        public PiglinPacificationCap(ItemStack module) {
            super(module, ModuleCategory.ENVIRONMENTAL, ModuleTarget.TORSOONLY);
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
            return EnvironmentalModuleConfig.piglinPacificationIsAllowed;
        }

        @Override
        public boolean isModuleOnline() {
            return true;
        }
    }
}
