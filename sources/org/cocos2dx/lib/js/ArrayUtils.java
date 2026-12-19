package org.cocos2dx.lib.js;

/* JADX INFO: loaded from: classes12.dex */
public class ArrayUtils {
    public static final float[] EMPTY_FLOAT_ARRAY = null;
    public static final int[] EMPTY_INT_ARRAY = null;

    static {
        EMPTY_FLOAT_ARRAY = new float[0];
        EMPTY_INT_ARRAY = new int[0];
    }

    public ArrayUtils() {
    }

    public static float[] toPrimitive(Float[] r3, float r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        float[] r0 = new float[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L17;
        Float r2 = r3[r1];
        if (r2 != null) goto L15;
        float r5 = r4;
    L16:
        r0[r1] = r5;
        r1 = r1 + 1;
        goto L11
    L15:
        r5 = r2.floatValue();
        goto L16
    L17:
        return r0;
    L8:
        return EMPTY_FLOAT_ARRAY;
    }

    public static int[] toPrimitive(Integer[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.length == 0) goto L8;
        int[] r0 = new int[r3.length];
        int r1 = 0;
    L11:
        if (r1 >= r3.length) goto L13;
        r0[r1] = r3[r1].intValue();
        r1 = r1 + 1;
        goto L11
    L13:
        return r0;
    L8:
        return EMPTY_INT_ARRAY;
    }
}
