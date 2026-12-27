package lehjr.powersuits.client.guide;

import guideme.Guide;
import lehjr.powersuits.common.constants.MPSConstants;
import net.minecraft.resources.Identifier;

public final class MPSGuide {
    public static final Identifier GUIDE_ID = Identifier.fromNamespaceAndPath(MPSConstants.MOD_ID, "guide");
    private static boolean initialized = false;

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        Guide.builder(GUIDE_ID).build();
    }
}
