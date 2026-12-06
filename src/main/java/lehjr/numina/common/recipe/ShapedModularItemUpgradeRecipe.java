package lehjr.numina.common.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lehjr.numina.common.capabilities.inventory.modularitem.IModularItem;
import lehjr.numina.common.capabilities.render.modelspec.IModelSpec;
import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.registration.NuminaCapabilities;
import lehjr.numina.common.registration.RecipeSerializersRegistry;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class ShapedModularItemUpgradeRecipe extends ShapedRecipe {
    public ShapedModularItemUpgradeRecipe(CommonInfo commonInfo, CraftingBookInfo bookInfo, ShapedRecipePattern pattern, ItemStackTemplate result) {
        super(commonInfo, bookInfo, pattern, result);
    }

    @Override
    public boolean isSpecial() {
        return super.isSpecial();
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        CompoundTag renderTag = null;

        NonNullList<ItemStack> modules = NonNullList.create();
        for (int i = 0; i < input.size(); ++i) {
            ItemStack itemstack = input.getItem(i);
            if (itemstack.isEmpty()) continue;
            IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(itemstack);
            if (iModularItem != null) {
                IModelSpec spec = itemstack.getCapability(NuminaCapabilities.RENDER);
                if (spec != null) {
                    renderTag = spec.getRenderTag();
                }

                for (int slot = 0; slot < iModularItem.size(); slot++) {
                    int count = iModularItem.getAmountAsInt(slot);
                    if (count > 0) {
                        ItemStack module = iModularItem.getResource(slot).toStack(count);
                        if (!module.isEmpty()) {
                            modules.add(module);
                        }
                    }
                }
            }
        }

        ItemStack output = this.result.create();
        IModularItem iModularItemDest = NuminaCapabilities.getModularItemOrModeChangingCapability(output);
        if (iModularItemDest != null && !modules.isEmpty()) {
            IModelSpec specDest = output.getCapability(NuminaCapabilities.RENDER);
            if (renderTag != null && !renderTag.isEmpty() && specDest != null) {
                specDest.setRenderTag(renderTag, NuminaConstants.RENDER_TAG);
            }
            for (ItemStack module : modules) {
                for (int slot = 0; slot < iModularItemDest.size(); slot++) {
                    if (iModularItemDest.isModuleValidForPlacement(slot, module)) {
                        try (Transaction tx = Transaction.openRoot()) {
                            int inserted = iModularItemDest.insert(slot, ItemResource.of(module), module.getCount(), tx);
                            if (inserted > 0) {
                                tx.commit();
                                break;
                            }
                        }
                    }
                }
            }
        }
        return output;
    }

    @Override
    @SuppressWarnings("unchecked")
    public RecipeSerializer<ShapedRecipe> getSerializer() {
        return (RecipeSerializer<ShapedRecipe>) (RecipeSerializer<?>) RecipeSerializersRegistry.MODULAR_ITEM_UPGRADE_RECIPE_SERIALIZER.get();
    }

    public static final MapCodec<ShapedModularItemUpgradeRecipe> CODEC = RecordCodecBuilder.mapCodec(
        recipeInstance -> recipeInstance.group(
            CommonInfo.MAP_CODEC.forGetter(recipe -> new CommonInfo(recipe.showNotification())),
            CraftingBookInfo.MAP_CODEC.forGetter(recipe -> new CraftingBookInfo(recipe.category(), recipe.group())),
            ShapedRecipePattern.MAP_CODEC.forGetter(shapedRecipe -> shapedRecipe.pattern),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(shapedRecipe -> shapedRecipe.result)
        ).apply(recipeInstance, ShapedModularItemUpgradeRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ShapedModularItemUpgradeRecipe> STREAM_CODEC = StreamCodec.composite(
        CommonInfo.STREAM_CODEC, recipe -> new CommonInfo(recipe.showNotification()),
        CraftingBookInfo.STREAM_CODEC, recipe -> new CraftingBookInfo(recipe.category(), recipe.group()),
        ShapedRecipePattern.STREAM_CODEC, recipe -> recipe.pattern,
        ItemStackTemplate.STREAM_CODEC, recipe -> recipe.result,
        ShapedModularItemUpgradeRecipe::new
    );

    public static final RecipeSerializer<ShapedModularItemUpgradeRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
}
