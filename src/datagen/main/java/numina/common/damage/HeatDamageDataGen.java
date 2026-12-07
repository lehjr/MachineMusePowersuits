package numina.common.damage;

import lehjr.numina.common.utils.HeatUtils;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DeathMessageType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class HeatDamageDataGen {
    @SubscribeEvent // on the mod event bus
    public static void onGatherData(GatherDataEvent.Server event) {
        RegistrySetBuilder registryBuilder = new RegistrySetBuilder()
            .add(Registries.DAMAGE_TYPE, bootstrap ->
                bootstrap.register(
                    HeatUtils.OVERHEAT_DAMAGE,
                    new DamageType(
                        HeatUtils.OVERHEAT_DAMAGE.identifier() + ".damage",
                        DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER,
                        0.1F,
                        DamageEffects.HURT,
                        DeathMessageType.DEFAULT
                    )
                )
            );
    }
}
