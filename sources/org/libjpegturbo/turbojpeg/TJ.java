package org.libjpegturbo.turbojpeg;

/* JADX INFO: loaded from: classes12.dex */
public final class TJ {
    private static final int[] ALPHA_OFFSET = null;
    private static final int[] BLUE_OFFSET = null;

    @Deprecated
    public static final int FLAG_FORCEMMX = 8;

    @Deprecated
    public static final int FLAG_FORCESSE = 16;

    @Deprecated
    public static final int FLAG_FORCESSE2 = 32;

    @Deprecated
    public static final int FLAG_FORCESSE3 = 128;
    private static final int[] GREEN_OFFSET = null;
    private static final int[] MCU_HEIGHT = null;
    private static final int[] MCU_WIDTH = null;
    private static final int[] PIXEL_SIZE = null;
    private static final int[] RED_OFFSET = null;

    static {
        MCU_WIDTH = new int[]{8, 16, 16, 8, 8, 32};
        MCU_HEIGHT = new int[]{8, 8, 16, 8, 16, 8};
        PIXEL_SIZE = new int[]{3, 3, 4, 4, 4, 4, 1, 4, 4, 4, 4, 4};
        RED_OFFSET = new int[]{0, 2, 0, 2, 3, 1, -1, 0, 2, 3, 1, -1};
        GREEN_OFFSET = new int[]{1, 1, 1, 1, 2, 2, -1, 1, 1, 2, 2, -1};
        BLUE_OFFSET = new int[]{2, 0, 2, 0, 1, 3, -1, 2, 0, 1, 3, -1};
        ALPHA_OFFSET = new int[]{-1, -1, -1, -1, -1, -1, -1, 3, 3, 0, 0, -1};
        TJLoader.load();
    }

    private TJ() {
    }

    public static native int bufSize(int r0, int r1, int r2);

    @Deprecated
    public static native int bufSizeYUV(int r0, int r1, int r2);

    public static native int bufSizeYUV(int r0, int r1, int r2, int r3);

    private static void checkPixelFormat(int r1) {
        if (r1 < 0) goto L7;
        if (r1 >= 12) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("Invalid pixel format");
    }

    private static void checkSubsampling(int r1) {
        if (r1 < 0) goto L7;
        if (r1 >= 6) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("Invalid subsampling type");
    }

    public static int getAlphaOffset(int r1) {
        checkPixelFormat(r1);
        return ALPHA_OFFSET[r1];
    }

    public static int getBlueOffset(int r1) {
        checkPixelFormat(r1);
        return BLUE_OFFSET[r1];
    }

    public static int getGreenOffset(int r1) {
        checkPixelFormat(r1);
        return GREEN_OFFSET[r1];
    }

    public static int getMCUHeight(int r1) {
        checkSubsampling(r1);
        return MCU_HEIGHT[r1];
    }

    public static int getMCUWidth(int r1) {
        checkSubsampling(r1);
        return MCU_WIDTH[r1];
    }

    public static int getPixelSize(int r1) {
        checkPixelFormat(r1);
        return PIXEL_SIZE[r1];
    }

    public static int getRedOffset(int r1) {
        checkPixelFormat(r1);
        return RED_OFFSET[r1];
    }

    public static native TJScalingFactor[] getScalingFactors();

    public static native int planeHeight(int r0, int r1, int r2);

    public static native int planeSizeYUV(int r0, int r1, int r2, int r3, int r4);

    public static native int planeWidth(int r0, int r1, int r2);
}
