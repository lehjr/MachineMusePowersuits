package lehjr.numina.client.model.helper;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.math.Transformation;
import lehjr.numina.common.base.NuminaLogger;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.event.InputEvent;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@OnlyIn(Dist.CLIENT)
public enum ModelTransformCalibration {
    CALIBRATION;
    // TODO: ItemDisplayContext cameraTransformType default values as starting point for item transforms
    static float xOffest_original = 0;
    static float yOffest_original = 0;
    static float zOffest_original = 0;

    public static float xOffest = 0;
    public static float yOffest = 0;
    public static float zOffest = 0;

    static float angleX_original = 0;
    static float angleY_original = 0;
    static float angleZ_original = 0;

    public static float angleX = 0;
    public static float angleY = 0;
    public static float angleZ = 0;

    static float scalemodifier_original = 1;

    public static float scalemodifier = 1;

    public static boolean tap = false;

    boolean isKeyPressed(int key) {
        return InputConstants.isKeyDown(key);
    }

    //----------------------------------
    /*
     * Only used for setting up scale, rotation, and relative placement coordinates
     */
    public void transformCalibration(InputEvent.Key event) {
        int key = event.getKey();

          /*
            modifiers (there are more but these are the important ones):
            ----------
            0-none
            1-shift
            2-ctrl
            4-alt
         */
        double delta = switch(event.getModifiers()) {
            case 1 -> 10;
            case 2 -> 0.1;
            case 4 -> 5;
            default -> 1;
        };

         switch (key) {
            case InputConstants.KEY_INSERT ->{
                xOffest += delta;
            }

            case InputConstants.KEY_DELETE ->{
                xOffest -= delta;
            }

            case InputConstants.KEY_HOME -> {
                yOffest += delta;
            }

            case InputConstants.KEY_END -> {
                yOffest -= delta;
            }

            case InputConstants.KEY_PAGEUP -> {
                zOffest += delta;
            }

            case InputConstants.KEY_PAGEDOWN -> {
                zOffest -= delta;
            }

            case InputConstants.KEY_NUMPAD4 -> {
                angleX += delta;
            }

            case InputConstants.KEY_NUMPAD5 -> {
                angleY += delta;
            }
            case InputConstants.KEY_NUMPAD6 -> {
                angleZ += delta;
            }

            case InputConstants.KEY_NUMPAD1 -> {
                angleX -= delta;
            }

            case InputConstants.KEY_NUMPAD2 -> {
                angleY -= delta;
            }

            case InputConstants.KEY_NUMPAD3 -> {
                angleZ -= delta;
            }

            case InputConstants.KEY_NUMPAD8 -> {
                xOffest = xOffest_original;
                yOffest = yOffest_original;
                zOffest = zOffest_original;

                angleX = angleX_original;
                angleY = angleY_original;
                angleZ = angleZ_original;

                scalemodifier = scalemodifier_original;
            }

            // this probably needs a bit more work, int's are too big.
            case InputConstants.KEY_SCROLLLOCK -> {
                scalemodifier += delta * 0.1;
            }

            case InputConstants.KEY_PAUSE -> {
                scalemodifier -= delta * 0.1;
            }

            case InputConstants.KEY_NUMPAD0 -> {
                NuminaLogger.logError("xOffest: " + xOffest + ", yOffest: " + yOffest + ", zOffest: " + zOffest);
                NuminaLogger.logError("xrot: " + angleX + ", yrot: " + angleY + ", zrot: " + angleZ);
                NuminaLogger.logError("scaleModifier: " + scalemodifier);
                NuminaLogger.logError("MuseModelHelper.get(" + xOffest +", " + yOffest + ", " + zOffest + ", " + angleX + ", " + angleY+ ", " + angleZ + ", " + scalemodifier + ")" );
            }
        }

//        if (!tap) {
//        } else {
//            if (!isKeyPressed(InputConstants.KEY_NUMPAD0) && !isKeyPressed(InputConstants.KEY_NUMPAD1) && !isKeyPressed(InputConstants.KEY_NUMPAD2)
//                    && !isKeyPressed(InputConstants.KEY_NUMPAD3) && !isKeyPressed(InputConstants.KEY_NUMPAD4)
//                    && !isKeyPressed(InputConstants.KEY_NUMPAD5) && !isKeyPressed(InputConstants.KEY_NUMPAD6)) {
//                tap = false;
//            }
//            if (isKeyPressed(GLFW.GLFW_KEY_LEFT_SHIFT)) {
//                tap = false;
//            }
//        }
    }

    public Transformation getTransform() {
        return new Transformation(
            new Vector3f(xOffest, yOffest, zOffest),
            new Quaternionf().rotationXYZ(
                (float) Math.toRadians(angleX),
                (float) Math.toRadians(angleY),
                (float) Math.toRadians(angleZ)
            ),
            new Vector3f(scalemodifier, scalemodifier, scalemodifier),
            null
        );
    }

    /**

     OFFSET
     --------------------------------------------------------------------------
     |                       |
     INSERT + xOffest   |    HOME + yOffest     |   PAGE_UP + zOffest
     DELETE - xOffest   |    END - yOffest      |   PAGE_DOWN -zOffest
     |                       |
     --------------------------------------------------------------------------
     ROTATION
     --------------------------------------------------------------------------
     |                       |
     NUM_PAD_4 + xRot   |   NUM_PAD_5 + yRot    |   NUM_PAD_6 + zRot
     NUM_PAD_1 - xRot   |   NUM_PAD_2 - yRot    |   NUM_PAD_3 - zRot
     |                       |
     --------------------------------------------------------------------------
     |                       |
     SCROLL_LOCK +scale | NUM_PAD_8 = reset     | L_SHIFT tap = false
     PAUSE - scale   | NUM_PAD_0 = print

     */
}
