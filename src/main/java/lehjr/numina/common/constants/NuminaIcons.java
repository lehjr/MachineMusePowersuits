package lehjr.numina.common.constants;

import net.minecraft.resources.ResourceLocation;

public class NuminaIcons {
    public static final ResourceLocation armordisplayselect = registerIcon("armordisplayselect");
    public static final ResourceLocation checkmark = registerIcon("checkmark");
    public static final ResourceLocation colorclicker = registerIcon("colorclicker");
    public static final ResourceLocation glowArmor = registerIcon("glowarmor");
    public static final ResourceLocation minusSign = registerIcon("minussign");
    public static final ResourceLocation normalArmor = registerIcon("normalarmor");
    public static final ResourceLocation plusSign = registerIcon("plussign");
    public static final ResourceLocation transparentArmor = registerIcon("transparentarmor");

    public static final ResourceLocation meterglass = ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/sprites/glass.png");
    public static final ResourceLocation scrollbar = ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/sprites/scrollbar.png");
   public static final ResourceLocation checkbox = ResourceLocation.withDefaultNamespace("textures/gui/checkbox.png");


    public static final ResourceLocation lightning = registerLightning("lightning");
    public static final ResourceLocation lightning2 = registerLightning("lightning2");
    public static final ResourceLocation lightningmedium = registerLightning("lightningmedium");

    private static ResourceLocation registerIcon(String name) {
        return ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/sprites/icons/" + name + ".png");
    }

    // Gemini note: (One quick heads-up on lightning / lightning2 / lightningmedium: if any of those are drawn in
    // 3D world/entity rendering—like the plasma ball or energy weapons—rather than a GUI, 3D RenderTypes still
    // expect full texture paths "textures/gui/sprites/lightning/lightning.png" unless stitched into the block/entity atlas.)

    private static ResourceLocation registerLightning(String name) {
        return ResourceLocation.fromNamespaceAndPath(NuminaConstants.MOD_ID, "textures/gui/sprites/lightning/" + name + ".png");
    }
}
