package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C6B extends Enum<C6B> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ C6B[] A02 = null;
    public static final C6B A03 = null;
    public static final C6B A04 = null;
    public static final C6B A05 = null;
    public static final C6B A06 = null;
    public static final C6B A07 = null;
    public static final C6B A08 = null;
    public static final C6B A09 = null;
    public static final C6B A0A = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 127);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-32, -27, -18, -31, -33, -16, 33, 14, 33, 59, 48, 33, 47, 48, 38, 34, 20, 33, -40, -39, -23, -47, -41, -35, 51, 38, 39, 45, 38, 36, 53, 42, 48, 47, 17, 3, 16, 20, 7, 1, 3, -45, -56, -63, -46, -59, -60, -33, -48, -46, -59, -58, -45, -20, -35, -21, -20};
        if (A01[2].length() == 8) goto L7;
        String[] r2 = A01;
        r2[0] = "DvjmlCDZrG7ugg1eBxWx0Q";
        r2[5] = "Ich4sOWHv";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"BGUY0sC2OmxA2doDHn0327", "P6odxXFdazI3wRxxaautCDOJnE5IXOEL", "YpgtdpkYY", "Rp0aJS5Umkn5PDWDdKEfRtTObnscQr7T", "72Qmn9vtGlfGU4IOG4pO1VGPznnZLp8H", "vlDJQFOxj", "KU9ywI5o6izvQy", "g1Go6XqGfOZw81oZCaqZo9FmGWFOGKat"};
        A01();
        C6B r14 = new C6B(A00(41, 12, 1), 0);
        A09 = r14;
        C6B r12 = new C6B(A00(14, 4, 97), 1);
        A05 = r12;
        C6B r10 = new C6B(A00(0, 6, 29), 2);
        A03 = r10;
        C6B r8 = new C6B(A00(24, 10, 98), 3);
        A07 = r8;
        C6B r6 = new C6B(A00(34, 7, 63), 4);
        A08 = r6;
        C6B r0 = new C6B(A00(18, 6, 11), 5);
        A06 = r0;
        C6B r4 = new C6B(A00(6, 8, 93), 6);
        A04 = r4;
        C6B r2 = new C6B(A00(53, 4, 25), 7);
        A0A = r2;
        A02 = new C6B[]{r14, r12, r10, r8, r6, r0, r4, r2};
    }

    public C6B(String r1, int r2) {
        super(r1, r2);
    }

    public static C6B valueOf(String r1) {
        return (C6B) Enum.valueOf(C6B.class, r1);
    }

    public static C6B[] values() {
        return (C6B[]) A02.clone();
    }
}
