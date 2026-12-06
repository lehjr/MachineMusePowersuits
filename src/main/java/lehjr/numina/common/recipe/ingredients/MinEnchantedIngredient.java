package lehjr.numina.common.recipe.ingredients;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lehjr.numina.common.registration.NuminaIngredientTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;

import java.util.Map;
import java.util.stream.Stream;

public class MinEnchantedIngredient implements ICustomIngredient {
    private final Map<Holder<Enchantment>, Integer> enchantments;

    public static final MapCodec<MinEnchantedIngredient> CODEC = RecordCodecBuilder.mapCodec(
        instance -> instance.group(
            Codec.unboundedMap(Enchantment.CODEC, Codec.INT)
                .optionalFieldOf("enchantments", Map.of())
                .forGetter(enchantedIngredient -> enchantedIngredient.enchantments)
        ).apply(instance, MinEnchantedIngredient::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, MinEnchantedIngredient> STREAM_CODEC =
        ByteBufCodecs.fromCodecWithRegistries(CODEC.codec());

    public MinEnchantedIngredient(Map<Holder<Enchantment>, Integer> enchantments) {
        this.enchantments = enchantments;
    }

    @Override
    public boolean test(ItemStack stack) {
        var stackEnchantments = EnchantmentHelper.getEnchantmentsForCrafting(stack);
        return enchantments.entrySet().stream()
            .allMatch(entry -> stackEnchantments.getLevel(entry.getKey()) >= entry.getValue());
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    public IngredientType<?> getType() {
        return NuminaIngredientTypes.MIN_ENCHANTED.get();
    }

    @Override
    public Stream<Holder<Item>> items() {
        return Stream.of(BuiltInRegistries.ITEM.wrapAsHolder(Items.ENCHANTED_BOOK));
    }

    @Override
    public SlotDisplay display() {
        ItemStack displayBook = new ItemStack(Items.ENCHANTED_BOOK);
        enchantments.forEach(displayBook::enchant);
        return new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(displayBook));
    }
}
