package lehjr.powersuits.common.registration;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.entity.LuxCapacitorEntity;
import lehjr.powersuits.common.entity.PlasmaBallEntity;
import lehjr.powersuits.common.entity.SpinningBladeEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MPSEntities {
    /**
     * Entity Types ------------------------------------------------------------------------------
     */
    public static final DeferredRegister.Entities MPS_ENTITY_TYPES = DeferredRegister.createEntities(MPSConstants.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<LuxCapacitorEntity>> LUX_CAPACITOR_ENTITY_TYPE =
        MPS_ENTITY_TYPES.registerEntityType(MPSRegistryNames.LUX_CAPACITOR.getPath(),
            LuxCapacitorEntity::new,
            MobCategory.MISC,
            builder -> builder.sized(0.25F, 0.25F));

    public static final DeferredHolder<EntityType<?>, EntityType<SpinningBladeEntity>> SPINNING_BLADE_ENTITY_TYPE =
        MPS_ENTITY_TYPES.registerEntityType(MPSRegistryNames.SPINNING_BLADE.getPath(),
            SpinningBladeEntity::new,
            MobCategory.MISC,
            builder -> builder.sized(0.25F, 0.25F)); // FIXME! check size

    public static final DeferredHolder<EntityType<?>, EntityType<PlasmaBallEntity>> PLASMA_BALL_ENTITY_TYPE =
        MPS_ENTITY_TYPES.registerEntityType(MPSRegistryNames.PLASMA_BALL.getPath(),
            PlasmaBallEntity::new,
            MobCategory.MISC,
            builder -> builder.sized(0.25F, 0.25F));
}
