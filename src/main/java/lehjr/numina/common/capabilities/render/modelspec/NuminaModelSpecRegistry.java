package lehjr.numina.common.capabilities.render.modelspec;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.map.NuminaRegistry;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class NuminaModelSpecRegistry extends NuminaRegistry<SpecBase> {
    private static final NuminaModelSpecRegistry INSTANCE = new NuminaModelSpecRegistry();

    private NuminaModelSpecRegistry() {
    }

    public static NuminaModelSpecRegistry getInstance() {
        return INSTANCE;
    }

    public Iterable<SpecBase> getSpecs() {
        return this.elems();
    }

    public Stream<SpecBase> getSpecsAsStream() {
        return this.elemsAsStream();
    }

    public NonNullList<SpecBase> getSpecsForArmorEquipmentSlot(EquipmentSlot slot) {
        if (!slot.isArmor()) {
            return NonNullList.create();
        }
        return this.elemsAsStream()
            .filter(specBase -> specBase.hasArmorEquipmentSlot(slot))
            .collect(Collectors.toCollection(NonNullList::create));
    }

    public NonNullList<SpecBase> getSpecsForHand(HumanoidArm arm, LivingEntity entity) {
        return this.elemsAsStream()
            .filter(specBase -> specBase.elemsAsStream().anyMatch(part -> part.isForHand(arm, entity)))
            .collect(Collectors.toCollection(NonNullList::create));
    }

    public Iterable<String> getNames() {
        return this.names();
    }

    @Nullable
    public SpecBase getModel(CompoundTag nbt) {
        String modelName = nbt.getStringOr(NuminaConstants.MODEL, "");
        return modelName.isEmpty() ? null : get(modelName);
    }

    @Nullable
    public PartSpecBase getPart(CompoundTag nbt, @Nullable SpecBase model) {
        if (model == null) return null;
        String partName = nbt.getStringOr(NuminaConstants.PART, "");
        return partName.isEmpty() ? null : model.get(partName);
    }

    @Nullable
    public PartSpecBase getPart(CompoundTag nbt) {
        return getPart(nbt, getModel(nbt));
    }

    public boolean addPart(PartSpecBase part) {
        if (part == null || part.spec == null) {
            return false;
        }
        SpecBase base = get(part.spec.getOwnName());
        if (base == null) {
            return false;
        }
        base.put(part, part.partName);
        return true;
    }

    @Nullable
    public CompoundTag getSpecTag(CompoundTag renderTag, PartSpecBase spec) {
        return renderTag.getCompound(makeName(spec)).orElse(null);
    }

    public String makeName(PartSpecBase spec) {
        return spec.spec.getOwnName() + "." + spec.partName;
    }
}
