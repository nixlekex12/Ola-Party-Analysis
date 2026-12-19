package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum RB extends Enum<RB> {
    public static byte[] A00;
    public static final /* synthetic */ RB[] A01 = null;
    public static final RB A02 = null;
    public static final RB A03 = null;
    public static final RB A04 = null;
    public static final RB A05 = null;
    public static final RB A06 = null;
    public static final RB A07 = null;
    public static final RB A08 = null;
    public static final RB A09 = null;
    public static final RB A0A = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 3);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-68, -49, -64, -64, -65, -52, -61, -56, -63, -65, -52, -52, -55, -52, 110, 105, 113, 106, -74, -89, -69, -71, -85, -86, -95, -99, -110, -86, -109, -110, -108, -100, -80, -108, -96, -98, -95, -99, -106, -91, -106, -107, -107, -105, -118, -107, -122, -105, -118, -119, -73, -71, -84, -73, -88, -71, -80, -75, -82, -124, 124, 122, -127, -127, 118, 117, 100, 101, 82, 99, 101, 86, 85};
    }

    static {
        A01();
        RB r14 = new RB(A00(14, 4, 34), 0);
        A04 = r14;
        RB r12 = new RB(A00(50, 9, 100), 1);
        A08 = r12;
        RB r10 = new RB(A00(42, 8, 66), 2);
        A07 = r10;
        RB r8 = new RB(A00(66, 7, 14), 3);
        A0A = r8;
        RB r0 = new RB(A00(18, 6, 99), 4);
        A05 = r0;
        RB r6 = new RB(A00(0, 9, 119), 5);
        A02 = r6;
        RB r5 = new RB(A00(24, 18, 78), 6);
        A06 = r5;
        RB r4 = new RB(A00(9, 5, 119), 7);
        A03 = r4;
        RB r2 = new RB(A00(59, 7, 46), 8);
        A09 = r2;
        A01 = new RB[]{r14, r12, r10, r8, r0, r6, r5, r4, r2};
    }

    public RB(String r1, int r2) {
        super(r1, r2);
    }

    public static RB valueOf(String r1) {
        return (RB) Enum.valueOf(RB.class, r1);
    }

    public static RB[] values() {
        return (RB[]) A01.clone();
    }
}
