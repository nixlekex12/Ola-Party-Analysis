package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29982r {
    public static final int[] A00 = null;
    public static final long[] A01 = null;
    public static final Object[] A02 = null;

    static {
        A00 = new int[0];
        A01 = new long[0];
        A02 = new Object[0];
    }

    public static int A00(int r0) {
        return A01(r0 * 8) / 8;
    }

    public static int A01(int r3) {
        int r2 = 4;
    L4:
        if (r2 >= 32) goto L10;
        int i = 1 << r2;
        if (r3 <= (i - 12)) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        int i2 = (1 << r2) - 12;
        return i2;
    L10:
        return r3;
    }

    public static int A02(int[] r4, int r5, int r6) {
        int midVal = 0;
        int mid = r5 - 1;
    L3:
        if (midVal > mid) goto L10;
        int lo = midVal + mid;
        int hi = lo >>> 1;
        int lo2 = r4[hi];
        if (lo2 < r6) goto L6;
        if (lo2 <= r6) goto L9;
        mid = hi - 1;
        goto L3
    L9:
        return hi;
    L6:
        midVal = hi + 1;
        goto L3
    L10:
        int lo3 = midVal ^ (-1);
        return lo3;
    }

    public static int A03(long[] r6, int r7, long r8) {
        int r5 = 0;
        int r4 = r7 - 1;
    L3:
        if (r5 > r4) goto L11;
        int lo = r5 + r4;
        int r3 = lo >>> 1;
        long r1 = r6[r3];
        if (r1 < r8) goto L6;
        if (r1 <= r8) goto L10;
        r4 = r3 - 1;
        goto L3
    L10:
        return r3;
    L6:
        r5 = r3 + 1;
        goto L3
    L11:
        int lo2 = r5 ^ (-1);
        return lo2;
    }

    public static boolean A04(Object r0, Object r1) {
        if (r0 == r1) goto L6;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.equals(r1) == false) goto L8;
    L6:
        return true;
    }
}
