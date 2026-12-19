package com.yy.mediaframework.gpuimage.util;

/* JADX INFO: loaded from: classes8.dex */
public class TextureRotationUtil {
    public static final float[] CUBE = null;
    public static final float[] FULL_RECTANGLE_TEX_COORDS = null;
    public static final float[] RECTANGLE_TEX_COORDS = null;
    public static final float[] TEXTURE_NO_ROTATION = null;
    public static final float[] TEXTURE_ROTATED_180 = null;
    public static final float[] TEXTURE_ROTATED_270 = null;
    public static final float[] TEXTURE_ROTATED_90 = null;

    /* JADX INFO: renamed from: com.yy.mediaframework.gpuimage.util.TextureRotationUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation = null;

        static {
            int[] r0 = new int[Rotation.values().length];
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation = r0;
            r0[Rotation.ROTATION_90.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[Rotation.ROTATION_180.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[Rotation.ROTATION_270.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[Rotation.NORMAL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        TEXTURE_NO_ROTATION = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        TEXTURE_ROTATED_90 = new float[]{1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
        TEXTURE_ROTATED_180 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
        TEXTURE_ROTATED_270 = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        RECTANGLE_TEX_COORDS = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        FULL_RECTANGLE_TEX_COORDS = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        CUBE = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    }

    private TextureRotationUtil() {
    }

    private static float flip(float r1) {
        if (r1 != 0.0f) goto L6;
        return 1.0f;
    L6:
        return 0.0f;
    }

    public static float[] getRotation(Rotation r10, boolean r11, boolean r12) {
        int r13 = AnonymousClass1.$SwitchMap$com$yy$mediaframework$gpuimage$util$Rotation[r10.ordinal()];
        if (r13 == 1) goto L9;
        if (r13 == 2) goto L8;
        if (r13 == 3) goto L7;
        float[] r14 = TEXTURE_NO_ROTATION;
    L11:
        if (r11 == false) goto L13;
        r14 = new float[]{flip(r14[0]), r14[1], flip(r14[2]), r14[3], flip(r14[4]), r14[5], flip(r14[6]), r14[7]};
    L13:
        if (r12 == true) goto L15;
        return r14;
    L15:
        return new float[]{r14[0], flip(r14[1]), r14[2], flip(r14[3]), r14[4], flip(r14[5]), r14[6], flip(r14[7])};
    L7:
        r14 = TEXTURE_ROTATED_270;
        goto L11
    L8:
        r14 = TEXTURE_ROTATED_180;
        goto L11
    L9:
        r14 = TEXTURE_ROTATED_90;
        goto L11
    }
}
