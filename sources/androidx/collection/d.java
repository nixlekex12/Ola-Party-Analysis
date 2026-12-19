package androidx.collection;

/* JADX INFO: loaded from: classes.dex */
class d {
    static final int[] a = null;
    static final long[] b = null;
    static final Object[] c = null;

    static {
        a = new int[0];
        b = new long[0];
        c = new Object[0];
    }

    static int a(int[] r3, int r4, int r5) {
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

    static int b(long[] r5, int r6, long r7) {
        int r8 = r6 - 1;
        int r0 = 0;
    L3:
        if (r0 > r8) goto L11;
        int r1 = (r0 + r8) >>> 1;
        long r2 = r5[r1];
        if (r2 < r7) goto L6;
        if (r2 <= r7) goto L9;
        r8 = r1 - 1;
        goto L3
    L9:
        return r1;
    L6:
        r0 = r1 + 1;
        goto L3
    L11:
        return ~r0;
    }

    public static boolean c(Object r0, Object r1) {
        if (r0 == r1) goto L8;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals(r1) == false) goto L7;
    L8:
        return true;
    }

    public static int d(int r2) {
        int r0 = 4;
    L4:
        if (r0 >= 32) goto L9;
        int r1 = (1 << r0) - 12;
        if (r2 <= r1) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r1;
    L9:
        return r2;
    }

    public static int e(int r0) {
        return d(r0 * 4) / 4;
    }

    public static int f(int r0) {
        return d(r0 * 8) / 8;
    }
}
