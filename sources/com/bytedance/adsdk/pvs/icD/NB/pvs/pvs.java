package com.bytedance.adsdk.pvs.icD.NB.pvs;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static Object pvs(double r2, Number r4) {
        if ((r4 instanceof Integer) == false) goto L5;
    L22:
        double r0 = r4.intValue();
    L13:
        return Double.valueOf(r2 / r0);
    L5:
        if ((r4 instanceof Short) == true) goto L22;
        if ((r4 instanceof Byte) == true) goto L22;
        if ((r4 instanceof Long) == false) goto L15;
        r0 = r4.longValue();
        goto L13
    L15:
        if ((r4 instanceof Float) == false) goto L18;
        r0 = r4.floatValue();
        goto L13
    L18:
        if ((r4 instanceof Double) == false) goto L21;
        r0 = r4.doubleValue();
        goto L13
    L21:
        throw new UnsupportedOperationException(r4.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object pvs(float r2, Number r3) {
        if ((r3 instanceof Integer) == true) goto L24;
        if ((r3 instanceof Short) == true) goto L24;
        if ((r3 instanceof Byte) == true) goto L24;
        if ((r3 instanceof Long) == false) goto L14;
        return Float.valueOf(r2 / r3.longValue());
    L14:
        if ((r3 instanceof Float) == false) goto L18;
        return Float.valueOf(r2 / r3.floatValue());
    L18:
        if ((r3 instanceof Double) == false) goto L22;
        return Double.valueOf(((double) r2) / r3.doubleValue());
    L22:
        throw new UnsupportedOperationException(r3.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Float.valueOf(r2 / r3.intValue());
    }

    private static Object pvs(int r2, Number r3) {
        if ((r3 instanceof Integer) == true) goto L24;
        if ((r3 instanceof Short) == true) goto L24;
        if ((r3 instanceof Byte) == true) goto L24;
        if ((r3 instanceof Long) == false) goto L14;
        return Long.valueOf(((long) r2) / r3.longValue());
    L14:
        if ((r3 instanceof Float) == false) goto L18;
        return Float.valueOf(r2 / r3.floatValue());
    L18:
        if ((r3 instanceof Double) == false) goto L22;
        return Double.valueOf(((double) r2) / r3.doubleValue());
    L22:
        throw new UnsupportedOperationException(r3.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Integer.valueOf(r2 / r3.intValue());
    }

    private static Object pvs(long r2, Number r4) {
        if ((r4 instanceof Integer) == true) goto L24;
        if ((r4 instanceof Short) == true) goto L24;
        if ((r4 instanceof Byte) == true) goto L24;
        if ((r4 instanceof Long) == false) goto L14;
        return Long.valueOf(r2 / r4.longValue());
    L14:
        if ((r4 instanceof Float) == false) goto L18;
        return Float.valueOf(r2 / r4.floatValue());
    L18:
        if ((r4 instanceof Double) == false) goto L22;
        return Double.valueOf(r2 / r4.doubleValue());
    L22:
        throw new UnsupportedOperationException(r4.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Long.valueOf(r2 / ((long) r4.intValue()));
    }

    public static Object pvs(Number r2, Number r3) {
        if ((r2 instanceof Integer) == true) goto L24;
        if ((r2 instanceof Short) == true) goto L24;
        if ((r2 instanceof Byte) == true) goto L24;
        if ((r2 instanceof Long) == false) goto L14;
        return pvs(r2.longValue(), r3);
    L14:
        if ((r2 instanceof Float) == false) goto L18;
        return pvs(r2.floatValue(), r3);
    L18:
        if ((r2 instanceof Double) == false) goto L22;
        return pvs(r2.doubleValue(), r3);
    L22:
        throw new UnsupportedOperationException(r2.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return pvs(r2.intValue(), r3);
    }
}
