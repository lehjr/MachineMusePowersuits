package numina.common.recipes;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import lehjr.numina.common.recipe.ShapedEnergyRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.RecipeUnlockedTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ShapedEnergyRecipeBuilder implements RecipeBuilder {
    private final HolderGetter<Item> items;
    private final RecipeCategory category;
    private final ItemStackTemplate resultStack;
    private final List<String> rows = Lists.newArrayList();
    private final Map<Character, Ingredient> key = Maps.newLinkedHashMap();
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();

    @Nullable
    private String group;
    private boolean showNotification = true;

    public ShapedEnergyRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemLike result, int count) {
        this(items, category, new ItemStackTemplate(result.asItem(), count));
    }

    public ShapedEnergyRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStack result) {
        this(items, category, ItemStackTemplate.fromNonEmptyStack(result));
    }

    public ShapedEnergyRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result) {
        this.items = items;
        this.category = category;
        this.resultStack = result;
    }

    public static ShapedEnergyRecipeBuilder shaped(HolderGetter<Item> items, RecipeCategory category, ItemLike result, int count) {
        return new ShapedEnergyRecipeBuilder(items, category, result, count);
    }

    public static ShapedEnergyRecipeBuilder shaped(HolderGetter<Item> items, RecipeCategory category, ItemLike result) {
        return shaped(items, category, result, 1);
    }

    public static ShapedEnergyRecipeBuilder shaped(HolderGetter<Item> items, RecipeCategory category, ItemStack result) {
        return new ShapedEnergyRecipeBuilder(items, category, result);
    }

    public static ShapedEnergyRecipeBuilder shaped(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result) {
        return new ShapedEnergyRecipeBuilder(items, category, result);
    }

    public ShapedEnergyRecipeBuilder define(Character character, TagKey<Item> tag) {
        return this.define(character, Ingredient.of(this.items.getOrThrow(tag)));
    }

    public ShapedEnergyRecipeBuilder define(Character character, ItemLike item) {
        return this.define(character, Ingredient.of(item));
    }

    public ShapedEnergyRecipeBuilder define(Character symbol, Ingredient ingredient) {
        if (this.key.containsKey(symbol)) {
            throw new IllegalArgumentException("Symbol '" + symbol + "' is already defined!");
        } else if (symbol == ' ') {
            throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
        } else {
            this.key.put(symbol, ingredient);
            return this;
        }
    }

    public ShapedEnergyRecipeBuilder pattern(String pattern) {
        if (!this.rows.isEmpty() && pattern.length() != this.rows.get(0).length()) {
            throw new IllegalArgumentException("Pattern must be the same width on every line!");
        } else {
            this.rows.add(pattern);
            return this;
        }
    }

    @Override
    public ShapedEnergyRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.advancementBuilder.unlockedBy(name, criterion);
        return this;
    }

    @Override
    public ShapedEnergyRecipeBuilder group(@Nullable String groupName) {
        this.group = groupName;
        return this;
    }

    public ShapedEnergyRecipeBuilder showNotification(boolean showNotification) {
        this.showNotification = showNotification;
        return this;
    }

    @Override
    public @Nullable ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(this.resultStack);
    }

    public void save(RecipeOutput recipeOutput, Identifier location) {
        ResourceKey<Recipe<?>> recipeKey = ResourceKey.create(Registries.RECIPE, location);
        this.save(recipeOutput, recipeKey);
    }

    @Override
    public void save(RecipeOutput recipeOutput, ResourceKey<Recipe<?>> recipeKey) {
        ShapedRecipePattern shapedRecipePattern = ShapedRecipePattern.of(this.key, this.rows);
        ShapedEnergyRecipe shapedRecipe = new ShapedEnergyRecipe(
            RecipeBuilder.createCraftingCommonInfo(this.showNotification),
            RecipeBuilder.createCraftingBookInfo(this.category, this.group),
            shapedRecipePattern,
            this.resultStack
        );
        recipeOutput.accept(
            recipeKey,
            shapedRecipe,
            this.advancementBuilder.build(recipeOutput, recipeKey, this.category)
        );
    }
}
