package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum L5 extends Enum<L5> {
    public static byte[] A00;
    public static final /* synthetic */ L5[] A01 = null;
    public static final L5 A02 = null;
    public static final L5 A03 = null;
    public static final L5 A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 107);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-68, -63, -68, -57, -68, -76, -65, -68, -51, -72, -73, -13, -8, -13, -2, -13, -21, -10, -13, 4, -13, -8, -15, 24, 25, 30, 41, 19, 24, 19, 30, 19, 11, 22, 19, 36, 15, 14};
    }

    static {
        A01();
        L5 r5 = new L5(A00(23, 15, 95), 0);
        A04 = r5;
        L5 r3 = new L5(A00(11, 12, 63), 1);
        A03 = r3;
        L5 r1 = new L5(A00(0, 11, 8), 2);
        A02 = r1;
        A01 = new L5[]{r5, r3, r1};
    }

    public L5(String r1, int r2) {
        super(r1, r2);
    }

    public static L5 valueOf(String r1) {
        return (L5) Enum.valueOf(L5.class, r1);
    }

    public static L5[] values() {
        return (L5[]) A01.clone();
    }
}
