package lehjr.powersuits.client.guide;

import guideme.Guide;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.resources.ResourceLocation;

public final class MPSGuide {
    public static final ResourceLocation GUIDE_ID = ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, "guide");
    private static boolean initialized = false;

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        Guide.builder(GUIDE_ID)
            .startPage(ResourceLocation.fromNamespaceAndPath(MPSConstants.MOD_ID, "index.md"))
            .build();
    }
}
