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
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import java.util.Optional;

/**
 * Copies energy from ingredients to the result ItemStack
 */
public class ShapedEnergyRecipe extends ShapedRecipe {
    public ShapedEnergyRecipe(CommonInfo commonInfo, CraftingBookInfo bookInfo, ShapedRecipePattern pattern, ItemStackTemplate result) {
        super(commonInfo, bookInfo, pattern, result);
    }

    @Override
    public boolean isSpecial() {
        return super.isSpecial();
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return matches(input);
    }

    public boolean matches(CraftingInput input) {
        for (int i = 0; i <= input.width() - this.pattern.width(); i++) {
            for (int j = 0; j <= input.height() - this.pattern.height(); j++) {
                if (this.matches(input, i, j, true)) {
                    return true;
                }

                if (this.matches(input, i, j, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean matches(CraftingInput input, int startX, int startY, boolean reverse) {
        for (int col = 0; col < input.width(); col++) {
            for (int row = 0; row < input.height(); row++) {
                int k = col - startX;
                int l = row - startY;
                Optional<Ingredient> ingredient = Optional.empty();
                if (k >= 0 && l >= 0 && k < this.pattern.width() && l < this.pattern.height()) {
                    if (reverse) {
                        ingredient = this.pattern.ingredients().get(this.pattern.width() - k - 1 + l * this.pattern.width());
                    } else {
                        ingredient = this.pattern.ingredients().get(k + l * this.pattern.width());
                    }
                }

                ItemStack gridItem = input.getItem(col + row * input.width());
                if (ingredient.isPresent()) {
                    if (!ingredient.get().test(gridItem)) {
                        return false;
                    }
                } else if (!gridItem.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        int energyDevices = 0;
        final ItemStack output = this.result.create();
        int energy = 0;
        for (int i = 0; i < input.size(); ++i) {
            ItemStack itemstack = input.getItem(i);
            if (itemstack.isEmpty()) continue;
            EnergyHandler energyStorage = itemstack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(itemstack));
            if (energyStorage != null) {
                energy += energyStorage.getAmountAsInt();
                energyDevices += 1;
            }
        }

        EnergyHandler energyStorage = output.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(output));
        if (energyStorage != null) {
            int targetEnergy = energyDevices > 0 ? energy : energyStorage.getCapacityAsInt();
            if (targetEnergy > 0) {
                try (Transaction tx = Transaction.openRoot()) {
                    energyStorage.insert(targetEnergy, tx);
                    tx.commit();
                }
            }
        }
        return output;
    }

    @Override
    @SuppressWarnings("unchecked")
    public RecipeSerializer<ShapedRecipe> getSerializer() {
        return (RecipeSerializer<ShapedRecipe>) (RecipeSerializer<?>) RecipeSerializersRegistry.ENERGY_RECIPE_SERIALIZER.get();
    }

    public static final MapCodec<ShapedEnergyRecipe> CODEC = RecordCodecBuilder.mapCodec(
        instance -> instance.group(
            CommonInfo.MAP_CODEC.forGetter(recipe -> new CommonInfo(recipe.showNotification())),
            CraftingBookInfo.MAP_CODEC.forGetter(recipe -> new CraftingBookInfo(recipe.category(), recipe.group())),
            ShapedRecipePattern.MAP_CODEC.forGetter(recipe -> recipe.pattern),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
        ).apply(instance, ShapedEnergyRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ShapedEnergyRecipe> STREAM_CODEC = StreamCodec.composite(
        CommonInfo.STREAM_CODEC, recipe -> new CommonInfo(recipe.showNotification()),
        CraftingBookInfo.STREAM_CODEC, recipe -> new CraftingBookInfo(recipe.category(), recipe.group()),
        ShapedRecipePattern.STREAM_CODEC, recipe -> recipe.pattern,
        ItemStackTemplate.STREAM_CODEC, recipe -> recipe.result,
        ShapedEnergyRecipe::new
    );

    public static final RecipeSerializer<ShapedEnergyRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
}
