package lehjr.numina.common.registration;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.recipe.ModuleInstallationRecipe;
import lehjr.numina.common.recipe.ShapedEnchantmentRecipe;
import lehjr.numina.common.recipe.ShapedEnergyRecipe;
import lehjr.numina.common.recipe.ShapedModularItemUpgradeRecipe;
import lehjr.numina.common.recipe.SmithingUpgradeRecipe;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RecipeSerializersRegistry {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
        DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, NuminaConstants.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ShapedEnergyRecipe>> ENERGY_RECIPE_SERIALIZER =
        RECIPE_SERIALIZERS.register("crafting_energy_item", () -> ShapedEnergyRecipe.SERIALIZER);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ShapedEnchantmentRecipe>> ENCHANTMENT_RECIPE_SERIALIZER =
        RECIPE_SERIALIZERS.register("crafting_enchantment_item", () -> ShapedEnchantmentRecipe.SERIALIZER);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ShapedModularItemUpgradeRecipe>> MODULAR_ITEM_UPGRADE_RECIPE_SERIALIZER =
        RECIPE_SERIALIZERS.register("crafting_modular_item", () -> ShapedModularItemUpgradeRecipe.SERIALIZER);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ModuleInstallationRecipe>> ATTACHMENT =
        RECIPE_SERIALIZERS.register("module_install", () -> ModuleInstallationRecipe.SERIALIZER);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<SmithingUpgradeRecipe>> SMITHING_UPGRADE_SERIALIZER =
        RECIPE_SERIALIZERS.register("smithing_upgrade", () -> SmithingUpgradeRecipe.SERIALIZER);
}
