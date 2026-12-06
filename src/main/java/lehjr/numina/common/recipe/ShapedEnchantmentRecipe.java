package lehjr.numina.common.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lehjr.numina.common.registration.RecipeSerializersRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class ShapedEnchantmentRecipe extends ShapedRecipe {

    public ShapedEnchantmentRecipe(CommonInfo commonInfo, CraftingBookInfo bookInfo, ShapedRecipePattern pattern, ItemStackTemplate result) {
        super(commonInfo, bookInfo, pattern, result);
    }

    public ShapedEnchantmentRecipe(ShapedRecipe shaped) {
        super(new CommonInfo(shaped.showNotification()), new CraftingBookInfo(shaped.category(), shaped.group()), shaped.pattern, shaped.result);
    }

    @Override
    public ItemStack assemble(CraftingInput craftingContainer) {
        return super.assemble(craftingContainer);
    }

    @Override
    @SuppressWarnings("unchecked")
    public RecipeSerializer<ShapedRecipe> getSerializer() {
        return (RecipeSerializer<ShapedRecipe>) (RecipeSerializer<?>) RecipeSerializersRegistry.ENCHANTMENT_RECIPE_SERIALIZER.get();
    }

    @Override
    public boolean matches(CraftingInput container, Level level) {
        return super.matches(container, level);
    }

    public boolean test(@Nullable ItemStack testStack, Ingredient ingredient) {
        if (testStack == null) {
            return false;
        }
        return ingredient.test(testStack);
    }

    public static final MapCodec<ShapedEnchantmentRecipe> CODEC = RecordCodecBuilder.mapCodec(
        instance -> instance.group(
            CommonInfo.MAP_CODEC.forGetter(recipe -> new CommonInfo(recipe.showNotification())),
            CraftingBookInfo.MAP_CODEC.forGetter(recipe -> new CraftingBookInfo(recipe.category(), recipe.group())),
            ShapedRecipePattern.MAP_CODEC.forGetter(recipe -> recipe.pattern),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
        ).apply(instance, ShapedEnchantmentRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ShapedEnchantmentRecipe> STREAM_CODEC = StreamCodec.composite(
        CommonInfo.STREAM_CODEC, recipe -> new CommonInfo(recipe.showNotification()),
        CraftingBookInfo.STREAM_CODEC, recipe -> new CraftingBookInfo(recipe.category(), recipe.group()),
        ShapedRecipePattern.STREAM_CODEC, recipe -> recipe.pattern,
        ItemStackTemplate.STREAM_CODEC, recipe -> recipe.result,
        ShapedEnchantmentRecipe::new
    );

    public static final RecipeSerializer<ShapedEnchantmentRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
}
