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
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import java.util.List;
import java.util.Optional;

public class SmithingUpgradeRecipe implements SmithingRecipe {
    final Ingredient template;
    final Ingredient base;
    final SizedIngredient addition;
    final ItemStackTemplate result;

    public SmithingUpgradeRecipe(Ingredient template, Ingredient base, SizedIngredient addition, ItemStackTemplate result) {
        this.template = template;
        this.base = base;
        this.addition = addition;
        this.result = result;
    }

    public SizedIngredient getAdditionalIngredient() {
        return addition;
    }

    @Override
    public Optional<Ingredient> templateIngredient() {
        return Optional.of(this.template);
    }

    @Override
    public Ingredient baseIngredient() {
        return this.base;
    }

    @Override
    public Optional<Ingredient> additionIngredient() {
        return Optional.of(this.addition.ingredient());
    }

    public ItemStack additionIngredientStack() {
        return this.addition.ingredient().items()
            .findFirst()
            .map(holder -> new ItemStack(holder, this.addition.count()))
            .orElse(ItemStack.EMPTY);
    }

    public ItemStack resultStack() {
        return this.result.create();
    }

    @Override
    public boolean matches(SmithingRecipeInput input, Level level) {
        return this.template.test(input.template()) && this.base.test(input.base()) && this.addition.test(input.addition());
    }

    /**
     * Modules should be reset but modular items should have their contents and cosmetic settings carried over
     */
    @Override
    public ItemStack assemble(SmithingRecipeInput input) {
        ItemStack itemstack = input.base().transmuteCopy(this.result.item().value(), this.result.count());
        itemstack.applyComponents(this.result.components());

        ItemStack baseItem = input.base();
        IModularItem iModularItem = NuminaCapabilities.getModularItemOrModeChangingCapability(baseItem);
        if (iModularItem != null) {
            CompoundTag renderTag = null;
            IModelSpec spec = baseItem.getCapability(NuminaCapabilities.RENDER);
            if (spec != null) {
                renderTag = spec.getRenderTag();
            }

            NonNullList<ItemStack> modules = NonNullList.create();
            for (int slot = 0; slot < iModularItem.size(); slot++) {
                int count = iModularItem.getAmountAsInt(slot);
                if (count > 0) {
                    ItemStack module = iModularItem.getResource(slot).toStack(count);
                    if (!module.isEmpty()) {
                        modules.add(module);
                    }
                }
            }

            IModularItem iModularItemDest = NuminaCapabilities.getModularItemOrModeChangingCapability(itemstack);
            if (iModularItemDest != null && !modules.isEmpty()) {
                IModelSpec specDest = itemstack.getCapability(NuminaCapabilities.RENDER);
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
        }
        return itemstack;
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.createFromOptionals(List.of(
            Optional.of(this.template),
            Optional.of(this.base),
            Optional.of(this.addition.ingredient())
        ));
    }

    @Override
    public RecipeSerializer<? extends SmithingRecipe> getSerializer() {
        return RecipeSerializersRegistry.SMITHING_UPGRADE_SERIALIZER.get();
    }

    public static final MapCodec<SmithingUpgradeRecipe> CODEC = RecordCodecBuilder.mapCodec(
        instance -> instance.group(
            Ingredient.CODEC.fieldOf("template").forGetter(recipe -> recipe.template),
            Ingredient.CODEC.fieldOf("base").forGetter(recipe -> recipe.base),
            SizedIngredient.NESTED_CODEC.fieldOf("addition").forGetter(recipe -> recipe.addition),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
        ).apply(instance, SmithingUpgradeRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SmithingUpgradeRecipe> STREAM_CODEC = StreamCodec.composite(
        Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.template,
        Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.base,
        SizedIngredient.STREAM_CODEC, recipe -> recipe.addition,
        ItemStackTemplate.STREAM_CODEC, recipe -> recipe.result,
        SmithingUpgradeRecipe::new
    );

    public static final RecipeSerializer<SmithingUpgradeRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
}
