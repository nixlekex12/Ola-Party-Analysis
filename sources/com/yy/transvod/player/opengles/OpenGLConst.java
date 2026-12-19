package com.yy.transvod.player.opengles;

/* JADX INFO: loaded from: classes10.dex */
public final class OpenGLConst {
    public static final float[] MATRIX4FV_IDENTITY = null;
    public static final float[] MATRIX4FV_LATERAL_INVERSION = null;
    public static final float[] MATRIX4FV_ROTATE180 = null;
    public static final float[] MATRIX4FV_ROTATE270 = null;
    public static final float[] MATRIX4FV_ROTATE90 = null;
    public static final float[] MATRIX4FV_UPSIDE_DOWN = null;
    public static final float[] MATRIX4FV_VERTEX = null;
    private static final String TAG = null;

    static {
        MATRIX4FV_VERTEX = new float[]{-1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f};
        MATRIX4FV_IDENTITY = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        MATRIX4FV_ROTATE90 = new float[]{0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        MATRIX4FV_ROTATE180 = new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        MATRIX4FV_ROTATE270 = new float[]{0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        MATRIX4FV_UPSIDE_DOWN = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        MATRIX4FV_LATERAL_INVERSION = new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        TAG = EglCore.class.getSimpleName();
    }

    public OpenGLConst() {
    }
}
