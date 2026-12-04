package lehjr.numina.common.jei;

import lehjr.numina.common.recipe.SmithingUpgradeRecipe;
import lehjr.numina.common.registration.RecipeSerializersRegistry;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IVanillaCategoryExtensionRegistration;
import net.minecraft.resources.Identifier;

@JeiPlugin
public class SmithingUpgradeJEIPlugin implements IModPlugin {
    @Override
    public Identifier getPluginUid() {
        return RecipeSerializersRegistry.SMITHING_UPGRADE_SERIALIZER.getId();
    }

    @Override
    public void registerVanillaCategoryExtensions(IVanillaCategoryExtensionRegistration registration) {
        registration.getSmithingCategory().addExtension(SmithingUpgradeRecipe.class, new SmithingUpgradeCategoryExtension());
    }
}
