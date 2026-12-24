package lehjr.powersuits.common.registration;

import lehjr.powersuits.common.constants.MPSConstants;
import lehjr.powersuits.common.constants.MPSRegistryNames;
import lehjr.powersuits.common.entity.LuxCapacitorEntity;
import lehjr.powersuits.common.entity.PlasmaBallEntity;
import lehjr.powersuits.common.entity.SpinningBladeEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MPSEntities {
    /**
     * Entity Types ------------------------------------------------------------------------------
     */
    public static final DeferredRegister<EntityType<?>> MPS_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, MPSConstants.MOD_ID);

    public static final Supplier<EntityType<LuxCapacitorEntity>> LUX_CAPACITOR_ENTITY_TYPE = MPS_ENTITY_TYPES.register(MPSRegistryNames.LUX_CAPACITOR.getPath(),
        () -> EntityType.Builder
            .<LuxCapacitorEntity>of(LuxCapacitorEntity::new, MobCategory.MISC)
            .sized(0.25F, 0.25F)
            .build(MPSRegistryNames.LUX_CAPACITOR.toString()));

    public static final Supplier<EntityType<SpinningBladeEntity>> SPINNING_BLADE_ENTITY_TYPE = MPS_ENTITY_TYPES.register(
        MPSRegistryNames.SPINNING_BLADE.getPath(),
        () -> EntityType.Builder.<SpinningBladeEntity>of(SpinningBladeEntity::new, MobCategory.MISC).sized(0.25F, 0.25F) // FIXME! check size
            .build(MPSRegistryNames.SPINNING_BLADE.toString()));

    public static final Supplier<EntityType<PlasmaBallEntity>> PLASMA_BALL_ENTITY_TYPE = MPS_ENTITY_TYPES.register(MPSRegistryNames.PLASMA_BALL.getPath(),
        () -> EntityType.Builder.<PlasmaBallEntity>of(PlasmaBallEntity::new, MobCategory.MISC)
            //                    .size(0.25F, 0.25F)
            .build(MPSRegistryNames.PLASMA_BALL.toString()));
}
