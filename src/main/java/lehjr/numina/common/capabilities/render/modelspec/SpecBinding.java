package lehjr.numina.common.capabilities.render.modelspec;

import net.minecraft.world.entity.EquipmentSlot;

import org.jspecify.annotations.Nullable;

public record SpecBinding(MorphTarget target, EquipmentSlot slot) {
}
