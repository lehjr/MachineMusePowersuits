package lehjr.numina.common.registration;

import lehjr.numina.common.constants.NuminaConstants;
import lehjr.numina.common.constants.NuminaRegistryNames;
import lehjr.numina.common.entity.NuminaArmorStand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NuminaEntities {
    public static final DeferredRegister.Entities ENTITY_TYPES =
        DeferredRegister.createEntities(NuminaConstants.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<NuminaArmorStand>> ARMOR_STAND__ENTITY_TYPE =
        ENTITY_TYPES.registerEntityType(
            NuminaRegistryNames.ARMOR_STAND__ENTITY_TYPE_REGNAME.getPath(),
            NuminaArmorStand::new,
            MobCategory.CREATURE,
            builder -> builder.sized(0.5F, 1.975F)
        );
}
