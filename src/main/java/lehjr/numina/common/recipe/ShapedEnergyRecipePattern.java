package lehjr.numina.common.recipe;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.chars.CharArraySet;
import it.unimi.dsi.fastutil.chars.CharSet;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public record ShapedEnergyRecipePattern(int width, int height, List<Optional<Ingredient>> ingredients, Optional<Data> data) {
    static int maxWidth = 3;
    static int maxHeight = 3;

    public static int getMaxWidth() {
        return maxWidth;
    }

    public static int getMaxHeight() {
        return maxHeight;
    }

    public static void setCraftingSize(int width, int height) {
        if (maxWidth < width) maxWidth = width;
        if (maxHeight < height) maxHeight = height;
    }

    public static final MapCodec<ShapedEnergyRecipePattern> MAP_CODEC = Data.MAP_CODEC
        .flatXmap(
            ShapedEnergyRecipePattern::unpack,
            recipePattern -> recipePattern.data().map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Cannot encode unpacked recipe"))
        );
    public static final StreamCodec<RegistryFriendlyByteBuf, ShapedEnergyRecipePattern> STREAM_CODEC = StreamCodec.ofMember(
        ShapedEnergyRecipePattern::toNetwork, ShapedEnergyRecipePattern::fromNetwork
    );

    public static ShapedEnergyRecipePattern of(Map<Character, Ingredient> pKey, String... pPattern) {
        return of(pKey, List.of(pPattern));
    }

    public static ShapedEnergyRecipePattern of(Map<Character, Ingredient> pKey, List<String> pPattern) {
        Data data = new Data(pKey, pPattern);
        return unpack(data).getOrThrow();
    }

    private static DataResult<ShapedEnergyRecipePattern> unpack(Data data) {
        String[] astring = shrink(data.pattern);
        if (astring.length == 0) {
            return DataResult.error(() -> "Invalid pattern: empty pattern not allowed");
        }
        int i = astring[0].length();
        int j = astring.length;
        NonNullList<Optional<Ingredient>> nonnulllist = NonNullList.withSize(i * j, Optional.empty());
        CharSet charset = new CharArraySet(data.key.keySet());

        for (int k = 0; k < astring.length; k++) {
            String s = astring[k];

            for (int l = 0; l < s.length(); l++) {
                char c0 = s.charAt(l);
                Optional<Ingredient> ingredient;
                if (c0 == ' ') {
                    ingredient = Optional.empty();
                } else {
                    Ingredient found = data.key.get(c0);
                    if (found == null) {
                        return DataResult.error(() -> "Pattern references symbol '" + c0 + "' but it's not defined in the key");
                    }
                    ingredient = Optional.of(found);
                }

                charset.remove(c0);
                nonnulllist.set(l + i * k, ingredient);
            }
        }

        return !charset.isEmpty()
            ? DataResult.error(() -> "Key defines symbols that aren't used in pattern: " + charset)
            : DataResult.success(new ShapedEnergyRecipePattern(i, j, nonnulllist, Optional.of(data)));
    }

    @VisibleForTesting
    static String[] shrink(List<String> pPattern) {
        int i = Integer.MAX_VALUE;
        int j = 0;
        int k = 0;
        int l = 0;

        for (int i1 = 0; i1 < pPattern.size(); i1++) {
            String s = pPattern.get(i1);
            i = Math.min(i, firstNonSpace(s));
            int j1 = lastNonSpace(s);
            j = Math.max(j, j1);
            if (j1 < 0) {
                if (k == i1) {
                    k++;
                }

                l++;
            } else {
                l = 0;
            }
        }

        if (pPattern.size() == l) {
            return new String[0];
        } else {
            String[] astring = new String[pPattern.size() - l - k];

            for (int k1 = 0; k1 < astring.length; k1++) {
                astring[k1] = pPattern.get(k1 + k).substring(i, j + 1);
            }

            return astring;
        }
    }

    private static int firstNonSpace(String pRow) {
        int i = 0;

        while (i < pRow.length() && pRow.charAt(i) == ' ') {
            i++;
        }

        return i;
    }

    private static int lastNonSpace(String pRow) {
        int i = pRow.length() - 1;

        while (i >= 0 && pRow.charAt(i) == ' ') {
            i--;
        }

        return i;
    }

    public boolean matches(CraftingInput pContainer) {
        for (int i = 0; i <= pContainer.width() - this.width; i++) {
            for (int j = 0; j <= pContainer.height() - this.height; j++) {
                if (this.matches(pContainer, i, j, true)) {
                    return true;
                }

                if (this.matches(pContainer, i, j, false)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean matches(CraftingInput pContainer, int pStartX, int pStartY, boolean pReverse) {
        for (int i = 0; i < pContainer.width(); i++) {
            for (int j = 0; j < pContainer.height(); j++) {
                int k = i - pStartX;
                int l = j - pStartY;
                Optional<Ingredient> ingredient = Optional.empty();
                if (k >= 0 && l >= 0 && k < this.width && l < this.height) {
                    if (pReverse) {
                        ingredient = this.ingredients.get(this.width - k - 1 + l * this.width);
                    } else {
                        ingredient = this.ingredients.get(k + l * this.width);
                    }
                }

                ItemStack stack = pContainer.getItem(i + j * pContainer.width());
                if (ingredient.isPresent()) {
                    if (!ingredient.get().test(stack)) {
                        return false;
                    }
                } else if (!stack.isEmpty()) {
                    return false;
                }
            }
        }

        return true;
    }

    private void toNetwork(RegistryFriendlyByteBuf byteBuf) {
        byteBuf.writeVarInt(this.width);
        byteBuf.writeVarInt(this.height);

        for (Optional<Ingredient> ingredient : this.ingredients) {
            Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC.encode(byteBuf, ingredient);
        }
    }

    private static ShapedEnergyRecipePattern fromNetwork(RegistryFriendlyByteBuf byteBuf) {
        int i = byteBuf.readVarInt();
        int j = byteBuf.readVarInt();
        NonNullList<Optional<Ingredient>> nonnulllist = NonNullList.withSize(i * j, Optional.empty());
        nonnulllist.replaceAll(ignored -> Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC.decode(byteBuf));
        return new ShapedEnergyRecipePattern(i, j, nonnulllist, Optional.empty());
    }

    public record Data(Map<Character, Ingredient> key, List<String> pattern) {
        private static final Codec<List<String>> PATTERN_CODEC = Codec.STRING.listOf().comapFlatMap(strings -> {
            if (strings.size() > maxHeight) {
                return DataResult.error(() -> "Invalid pattern: too many rows, %s is maximum".formatted(maxHeight));
            } else if (strings.isEmpty()) {
                return DataResult.error(() -> "Invalid pattern: empty pattern not allowed");
            } else {
                int i = strings.get(0).length();

                for (String s : strings) {
                    if (s.length() > maxWidth) {
                        return DataResult.error(() -> "Invalid pattern: too many columns, %s is maximum".formatted(maxWidth));
                    }

                    if (i != s.length()) {
                        return DataResult.error(() -> "Invalid pattern: each row must be the same width");
                    }
                }

                return DataResult.success(strings);
            }
        }, Function.identity());

        private static final Codec<Character> SYMBOL_CODEC = Codec.STRING.comapFlatMap(string -> {
            if (string.length() != 1) {
                return DataResult.error(() -> "Invalid key entry: '" + string + "' is an invalid symbol (must be 1 character only).");
            } else {
                return " ".equals(string) ? DataResult.error(() -> "Invalid key entry: ' ' is a reserved symbol.") : DataResult.success(string.charAt(0));
            }
        }, String::valueOf);

        public static final MapCodec<Data> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                ExtraCodecs.strictUnboundedMap(SYMBOL_CODEC, Ingredient.CODEC).fieldOf("key").forGetter(data -> data.key),
                PATTERN_CODEC.fieldOf("pattern").forGetter(data -> data.pattern)
            ).apply(instance, Data::new));
    }
}
