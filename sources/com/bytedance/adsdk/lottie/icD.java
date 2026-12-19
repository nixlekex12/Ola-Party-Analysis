package com.bytedance.adsdk.lottie;

/* JADX INFO: loaded from: classes.dex */
class icD {
    static final long[] icD = null;
    static final int[] pvs = null;
    static final Object[] vG = null;

    static {
        pvs = new int[0];
        icD = new long[0];
        vG = new Object[0];
    }

    static int pvs(int[] r3, int r4, int r5) {
        int r6 = r4 - 1;
        int r0 = 0;
    L3:
        if (r0 > r6) goto L11;
        int r1 = (r0 + r6) >>> 1;
        int r2 = r3[r1];
        if (r2 < r5) goto L6;
        if (r2 <= r5) goto L9;
        r6 = r1 - 1;
        goto L3
    L9:
        return r1;
    L6:
        r0 = r1 + 1;
        goto L3
    L11:
        return ~r0;
    }
}
