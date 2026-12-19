package com.bytedance.adsdk.pvs.icD.NB.pvs;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static Object pvs(double r5, Number r7) {
        boolean r1 = true;
        if ((r7 instanceof Integer) == true) goto L36;
        if ((r7 instanceof Short) == true) goto L36;
        if ((r7 instanceof Byte) == true) goto L36;
        if ((r7 instanceof Long) == false) goto L18;
        if (r5 > r7.longValue()) goto L16;
        r1 = false;
    L16:
        return Boolean.valueOf(r1);
    L18:
        if ((r7 instanceof Float) == false) goto L26;
        if (r5 > r7.floatValue()) goto L24;
        r1 = false;
    L24:
        return Boolean.valueOf(r1);
    L26:
        if ((r7 instanceof Double) == false) goto L34;
        if (r5 > r7.doubleValue()) goto L32;
        r1 = false;
    L32:
        return Boolean.valueOf(r1);
    L34:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L36:
        if (r5 > r7.intValue()) goto L40;
        r1 = false;
    L40:
        return Boolean.valueOf(r1);
    }

    private static Object pvs(float r5, Number r6) {
        boolean r1 = true;
        if ((r6 instanceof Integer) == true) goto L36;
        if ((r6 instanceof Short) == true) goto L36;
        if ((r6 instanceof Byte) == true) goto L36;
        if ((r6 instanceof Long) == false) goto L18;
        if (r5 > r6.longValue()) goto L16;
        r1 = false;
    L16:
        return Boolean.valueOf(r1);
    L18:
        if ((r6 instanceof Float) == false) goto L26;
        if (r5 > r6.floatValue()) goto L24;
        r1 = false;
    L24:
        return Boolean.valueOf(r1);
    L26:
        if ((r6 instanceof Double) == false) goto L34;
        if (r5 > r6.doubleValue()) goto L32;
        r1 = false;
    L32:
        return Boolean.valueOf(r1);
    L34:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L36:
        if (r5 > r6.intValue()) goto L40;
        r1 = false;
    L40:
        return Boolean.valueOf(r1);
    }

    private static Object pvs(int r5, Number r6) {
        boolean r1 = true;
        if ((r6 instanceof Integer) == true) goto L36;
        if ((r6 instanceof Short) == true) goto L36;
        if ((r6 instanceof Byte) == true) goto L36;
        if ((r6 instanceof Long) == false) goto L18;
        if (r5 > r6.longValue()) goto L16;
        r1 = false;
    L16:
        return Boolean.valueOf(r1);
    L18:
        if ((r6 instanceof Float) == false) goto L26;
        if (r5 > r6.floatValue()) goto L24;
        r1 = false;
    L24:
        return Boolean.valueOf(r1);
    L26:
        if ((r6 instanceof Double) == false) goto L34;
        if (r5 > r6.doubleValue()) goto L32;
        r1 = false;
    L32:
        return Boolean.valueOf(r1);
    L34:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L36:
        if (r5 > r6.intValue()) goto L40;
        r1 = false;
    L40:
        return Boolean.valueOf(r1);
    }

    private static Object pvs(long r5, Number r7) {
        boolean r1 = true;
        if ((r7 instanceof Integer) == true) goto L36;
        if ((r7 instanceof Short) == true) goto L36;
        if ((r7 instanceof Byte) == true) goto L36;
        if ((r7 instanceof Long) == false) goto L18;
        if (r5 > r7.longValue()) goto L16;
        r1 = false;
    L16:
        return Boolean.valueOf(r1);
    L18:
        if ((r7 instanceof Float) == false) goto L26;
        if (r5 > r7.floatValue()) goto L24;
        r1 = false;
    L24:
        return Boolean.valueOf(r1);
    L26:
        if ((r7 instanceof Double) == false) goto L34;
        if (r5 > r7.doubleValue()) goto L32;
        r1 = false;
    L32:
        return Boolean.valueOf(r1);
    L34:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L36:
        if (r5 > r7.intValue()) goto L40;
        r1 = false;
    L40:
        return Boolean.valueOf(r1);
    }

    public static Object pvs(Object r2, Number r3) {
        if ((r2 instanceof Integer) == true) goto L30;
        if ((r2 instanceof Short) == true) goto L30;
        if ((r2 instanceof Byte) == true) goto L30;
        if ((r2 instanceof Long) == false) goto L14;
        return pvs(((Long) r2).longValue(), r3);
    L14:
        if ((r2 instanceof Float) == false) goto L18;
        return pvs(((Float) r2).floatValue(), r3);
    L18:
        if ((r2 instanceof Double) == false) goto L22;
        return pvs(((Double) r2).doubleValue(), r3);
    L22:
        if ((r2 instanceof String) == false) goto L28;
        return pvs(Float.parseFloat((String) r2), r3);
    L26:
        throw new UnsupportedOperationException(r2.getClass().getName() + "This type of addition operation is not supported");
    L28:
        throw new UnsupportedOperationException(r2.getClass().getName() + "This type of addition operation is not supported");
    L30:
        return pvs(((Number) r2).intValue(), r3);
    }
}
