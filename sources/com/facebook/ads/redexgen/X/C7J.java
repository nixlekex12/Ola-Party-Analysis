package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7J, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C7J extends Enum<C7J> {
    public static byte[] A00;
    public static final /* synthetic */ C7J[] A01 = null;
    public static final C7J A02 = null;
    public static final C7J A03 = null;
    public static final C7J A04 = null;
    public static final C7J A05 = null;
    public static final C7J A06 = null;
    public static final C7J A07 = null;
    public static final C7J A08 = null;
    public static final C7J A09 = null;
    public static final C7J A0A = null;
    public static final C7J A0B = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 28);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{110, 121, 121, -79, -66, -66, -69, -76, -80, -67, 96, 101, 94, 111, -68, -57, -51, -70, -60, -67, -81, -75, -72, -86, -67, -111, -106, -100, -74, -71, -72, -79, -31, -24, -33, -33, -108, -106, -115, -111, -115, -104, -115, -102, -119, -46, -45, -47, -56, -51, -58};
    }

    static {
        A01();
        C7J r14 = new C7J(A00(32, 4, 119), 0);
        A09 = r14;
        C7J r12 = new C7J(A00(25, 3, 44), 1);
        A07 = r12;
        C7J r10 = new C7J(A00(28, 4, 78), 2);
        A08 = r10;
        C7J r0 = new C7J(A00(20, 5, 77), 3);
        A06 = r0;
        C7J r8 = new C7J(A00(14, 6, 92), 4);
        A05 = r8;
        C7J r7 = new C7J(A00(3, 7, 83), 5);
        A03 = r7;
        C7J r6 = new C7J(A00(10, 4, 1), 6);
        A04 = r6;
        C7J r5 = new C7J(A00(45, 6, 99), 7);
        A0B = r5;
        C7J r4 = new C7J(A00(0, 3, 17), 8);
        A02 = r4;
        C7J r2 = new C7J(A00(36, 9, 40), 9);
        A0A = r2;
        A01 = new C7J[]{r14, r12, r10, r0, r8, r7, r6, r5, r4, r2};
    }

    public C7J(String r1, int r2) {
        super(r1, r2);
    }

    public static C7J valueOf(String r1) {
        return (C7J) Enum.valueOf(C7J.class, r1);
    }

    public static C7J[] values() {
        return (C7J[]) A01.clone();
    }
}
