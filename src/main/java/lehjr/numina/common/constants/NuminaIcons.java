package lehjr.numina.common.constants;

import net.minecraft.resources.Identifier;

public class NuminaIcons {
    public static final Identifier armordisplayselect = registerIcon("armordisplayselect");
    public static final Identifier checkmark = registerIcon("checkmark");
    public static final Identifier colorclicker = registerIcon("colorclicker");
    public static final Identifier glowArmor = registerIcon("glowarmor");
    public static final Identifier minusSign = registerIcon("minussign");
    public static final Identifier normalArmor = registerIcon("normalarmor");
    public static final Identifier plusSign = registerIcon("plussign");
    public static final Identifier transparentArmor = registerIcon("transparentarmor");

    public static final Identifier lightning = registerLightning("lightning");
    public static final Identifier lightning2 = registerLightning("lightning2");
    public static final Identifier lightningmedium = registerLightning("lightningmedium");

    private static Identifier registerIcon(String name) {
        return Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "icons/" + name);
    }

    // Gemini note: (One quick heads-up on lightning / lightning2 / lightningmedium: if any of those are drawn in
    // 3D world/entity rendering—like the plasma ball or energy weapons—rather than a GUI, 3D RenderTypes still
    // expect full texture paths "textures/gui/sprites/lightning/lightning.png" unless stitched into the block/entity atlas.)

    private static Identifier registerLightning(String name) {
        return Identifier.fromNamespaceAndPath(NuminaConstants.MOD_ID, "lightning/" + name);
    }
}
