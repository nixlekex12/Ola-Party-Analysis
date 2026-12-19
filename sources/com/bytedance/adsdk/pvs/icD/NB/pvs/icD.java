package com.bytedance.adsdk.pvs.icD.NB.pvs;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static boolean pvs(double r5, Number r7) {
        if ((r7 instanceof Integer) == true) goto L30;
        if ((r7 instanceof Short) == true) goto L30;
        if ((r7 instanceof Byte) == true) goto L30;
        if ((r7 instanceof Long) == false) goto L16;
        if (r5 != r7.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r7 instanceof Float) == false) goto L22;
        if (r5 != r7.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r7 instanceof Double) == false) goto L28;
        if (r5 != r7.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r7.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    private static boolean pvs(float r5, Number r6) {
        if ((r6 instanceof Integer) == true) goto L30;
        if ((r6 instanceof Short) == true) goto L30;
        if ((r6 instanceof Byte) == true) goto L30;
        if ((r6 instanceof Long) == false) goto L16;
        if (r5 != r6.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r6 instanceof Float) == false) goto L22;
        if (r5 != r6.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r6 instanceof Double) == false) goto L28;
        if (r5 != r6.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r6.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    private static boolean pvs(int r5, Number r6) {
        if ((r6 instanceof Integer) == true) goto L30;
        if ((r6 instanceof Short) == true) goto L30;
        if ((r6 instanceof Byte) == true) goto L30;
        if ((r6 instanceof Long) == false) goto L16;
        if (r5 != r6.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r6 instanceof Float) == false) goto L22;
        if (r5 != r6.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r6 instanceof Double) == false) goto L28;
        if (r5 != r6.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r6.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    private static boolean pvs(long r5, Number r7) {
        if ((r7 instanceof Integer) == true) goto L30;
        if ((r7 instanceof Short) == true) goto L30;
        if ((r7 instanceof Byte) == true) goto L30;
        if ((r7 instanceof Long) == false) goto L16;
        if (r5 != r7.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r7 instanceof Float) == false) goto L22;
        if (r5 != r7.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r7 instanceof Double) == false) goto L28;
        if (r5 != r7.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r7.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    public static boolean pvs(Number r2, Number r3) {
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
