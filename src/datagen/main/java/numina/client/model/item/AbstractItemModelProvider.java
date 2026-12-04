package numina.client.model.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.Objects;

public abstract class AbstractItemModelProvider extends ItemModelProvider {
    public AbstractItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    public ItemModelBuilder basicItem(Item item, String texturePath) {
        return this.basicItem(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)),
            Objects.requireNonNull(texturePath));
    }

    public ItemModelBuilder basicItemMC(Item item, String texturePath) {
        return this.basicItemMC(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)),
            Objects.requireNonNull(texturePath));
    }

    public ItemModelBuilder basicItem(Identifier item, String texturePath) {
        return this.getBuilder(item.toString())
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", Identifier.fromNamespaceAndPath(item.getNamespace(), texturePath));
    }

    public ItemModelBuilder basicItemMC(Identifier item, String texturePath) {
        return this.getBuilder(item.toString())
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", mcLoc(texturePath));
    }



    public ItemModelBuilder basicItem(Item item, Identifier textureLocation) {
        return basicItem(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)))
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", textureLocation);
    }

    public ItemModelBuilder itemEntity(Item item) {
        return blockItemEntity(item, mcLoc("builtin/entity"));
    }

    public ItemModelBuilder blockItemEntity(Item item, Identifier parent) {
        return this.getBuilder(item.toString())
            .parent(new ModelFile.UncheckedModelFile(parent));
    }

    public ItemModelBuilder itemEntity(Item item, String texturePath) {
        return this.getBuilder(item.toString())
            .parent(new ModelFile.UncheckedModelFile(mcLoc("builtin/entity")))
            .texture("particle", modLoc(texturePath));
    }
}
