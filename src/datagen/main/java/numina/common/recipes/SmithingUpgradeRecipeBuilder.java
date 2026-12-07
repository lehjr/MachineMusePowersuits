package numina.common.recipes;

import lehjr.numina.common.recipe.SmithingUpgradeRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.RecipeUnlockedTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import java.util.LinkedHashMap;
import java.util.Map;

public class SmithingUpgradeRecipeBuilder {
    private final Ingredient template;
    private final Ingredient base;
    private final SizedIngredient addition;
    private final RecipeCategory category;
    private final Item result;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();

    public SmithingUpgradeRecipeBuilder(Ingredient template, Ingredient base, SizedIngredient addition, RecipeCategory category, Item result) {
        this.category = category;
        this.template = template;
        this.base = base;
        this.addition = addition;
        this.result = result;
    }

    public static SmithingUpgradeRecipeBuilder smithing(
        Ingredient template,
        Ingredient base,
        SizedIngredient addition,
        RecipeCategory category,
        Item result
    ) {
        return new SmithingUpgradeRecipeBuilder(template, base, addition, category, result);
    }

    public SmithingUpgradeRecipeBuilder unlockedBy(String key, Criterion<?> criterion) {
        this.advancementBuilder.unlockedBy(key, criterion);
        return this;
    }

    public void save(RecipeOutput recipeOutput) {
        Identifier loc = getDefaultRecipeId(result);
        this.save(recipeOutput, Identifier.fromNamespaceAndPath(loc.getNamespace(), loc.getPath() + "_smithing_upgrade"));
    }

    static Identifier getDefaultRecipeId(ItemLike itemLike) {
        return BuiltInRegistries.ITEM.getKey(itemLike.asItem());
    }

    public void save(RecipeOutput recipeOutput, String recipeId) {
        this.save(recipeOutput, Identifier.parse(recipeId));
    }

    public void save(RecipeOutput recipeOutput, Identifier recipeId) {
        ResourceKey<Recipe<?>> recipeKey = ResourceKey.create(Registries.RECIPE, recipeId);
        this.save(recipeOutput, recipeKey);
    }

    public void save(RecipeOutput recipeOutput, ResourceKey<Recipe<?>> recipeKey) {
        SmithingUpgradeRecipe smithingTransformRecipe = new SmithingUpgradeRecipe(
            this.template,
            this.base,
            this.addition,
            new ItemStackTemplate(this.result)
        );
        recipeOutput.accept(
            recipeKey,
            smithingTransformRecipe,
            this.advancementBuilder.build(recipeOutput, recipeKey, this.category)
        );
    }
}
