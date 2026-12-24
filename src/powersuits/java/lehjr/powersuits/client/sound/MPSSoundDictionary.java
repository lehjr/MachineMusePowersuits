package lehjr.powersuits.client.sound;

import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MPSSoundDictionary {
    public static final DeferredRegister<SoundEvent> MPS_SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MPSConstants.MOD_ID);
    public static final Supplier<SoundEvent> SOUND_EVENT_LEAF_BLOWER = registerSoundEvent("blower");

    public static final Supplier<SoundEvent> SOUND_EVENT_GLIDER = registerSoundEvent("glider");

    public static final Supplier<SoundEvent>  SOUND_EVENT_JETBOOTS = registerSoundEvent("jet_boots");

    public static final Supplier<SoundEvent>  SOUND_EVENT_JETPACK = registerSoundEvent("jetpack");

    public static final Supplier<SoundEvent>  SOUND_EVENT_JUMP_ASSIST = registerSoundEvent("jump_assist");

    public static final Supplier<SoundEvent>  SOUND_EVENT_SWIM_ASSIST = registerSoundEvent("swim_assist");

    public static final Supplier<SoundEvent>  SOUND_EVENT_ELECTROLYZER = registerSoundEvent("water_electrolyzer");

    static Supplier<SoundEvent> registerSoundEvent(String name) {
        return MPS_SOUND_EVENTS.register(name,
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, name)));
    }
}
