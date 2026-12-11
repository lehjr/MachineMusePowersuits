package lehjr.numina.common.capabilities.render.modelspec;

import com.mojang.math.Transformation;
import lehjr.numina.client.event.NuminaModelBakeEventHandler;
import lehjr.numina.client.model.obj.OBJBakedCompositeModel;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;

import javax.annotation.Nonnull;
import java.util.Objects;
import java.util.Optional;

/**
 * Author: MachineMuse (Claire Semple)
 * Created: 7:44 AM, 4/28/13
 * <p>
 * Ported to Java by lehjr on 11/8/16.
 */
public class ObjModelSpec extends SpecBase {
    private Transformation modelTransform = Transformation.IDENTITY;
    private ItemTransforms itemTransforms = ItemTransforms.NO_TRANSFORMS;
    private final Identifier location;

    public ObjModelSpec(final Identifier location, final String name, final boolean isDefault, final SpecType specType) {
        this(location, ItemTransforms.NO_TRANSFORMS, name, isDefault, specType);
    }

    public ObjModelSpec(final Identifier location, @Nonnull final ItemTransforms itemTransforms, final String name, final boolean isDefault, final SpecType specType) {
        super(name, isDefault, specType);
        this.itemTransforms = itemTransforms;
        this.location = location;
    }

    public ItemTransform getTransform(ItemDisplayContext transformType) {
        return itemTransforms.getTransform(transformType);
    }

    public Transformation getModelTransform() {
        return modelTransform;
    }

    public void setModelTransform(Transformation modelTransform) {
        this.modelTransform = modelTransform;
    }

    @Override
    public Component getDisaplayName() {
        return Component.translatable(new StringBuilder("model.")
                .append(this.getOwnName())
                .append(".modelName")
                .toString());
    }

    @Override
    public String getOwnName() {
        String name = NuminaModelSpecRegistry.getInstance().getName(this);
        return (name != null) ? name : getName();
    }

    @Nonnull
    public Optional<OBJBakedCompositeModel> getModel() {
        OBJBakedCompositeModel model = NuminaModelBakeEventHandler.getBakedItemModel(location);
        return Optional.ofNullable(model);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ObjModelSpec objModelSpec = (ObjModelSpec) o;
        return Objects.equals(location, objModelSpec.location) &&
                Objects.equals(this.getName(), objModelSpec.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), location, itemTransforms);
    }
}
