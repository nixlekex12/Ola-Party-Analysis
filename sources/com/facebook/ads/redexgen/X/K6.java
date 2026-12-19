package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum K6 extends Enum<K6> {
    public static byte[] A00;
    public static final /* synthetic */ K6[] A01 = null;
    public static final K6 A02 = null;
    public static final K6 A03 = null;
    public static final K6 A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 78);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-6, -3, 12, -95, -82, -82, -85, -82, -77, -84, -87, -84, -83, -75, -84};
    }

    static {
        A01();
        K6 r5 = new K6(A00(8, 7, 16), 0);
        A04 = r5;
        K6 r3 = new K6(A00(3, 5, 14), 1);
        A03 = r3;
        K6 r1 = new K6(A00(0, 3, 107), 2);
        A02 = r1;
        A01 = new K6[]{r5, r3, r1};
    }

    public K6(String r1, int r2) {
        super(r1, r2);
    }

    public static K6 valueOf(String r1) {
        return (K6) Enum.valueOf(K6.class, r1);
    }

    public static K6[] values() {
        return (K6[]) A01.clone();
    }
}
