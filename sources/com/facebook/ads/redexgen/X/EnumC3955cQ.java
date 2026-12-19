package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3955cQ extends Enum<EnumC3955cQ> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3955cQ[] A01 = null;
    public static final EnumC3955cQ A02 = null;
    public static final EnumC3955cQ A03 = null;
    public static final EnumC3955cQ A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 49);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-54, -45, -39, -54, -41, -38, -19, -34, -23, -15, -20, -32, -35, -16, -31};
    }

    static {
        A01();
        EnumC3955cQ r5 = new EnumC3955cQ(A00(0, 5, 84), 0);
        A02 = r5;
        EnumC3955cQ r3 = new EnumC3955cQ(A00(9, 6, 107), 1);
        A04 = r3;
        EnumC3955cQ r1 = new EnumC3955cQ(A00(5, 4, 100), 2);
        A03 = r1;
        A01 = new EnumC3955cQ[]{r5, r3, r1};
    }

    public EnumC3955cQ(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3955cQ valueOf(String r1) {
        return (EnumC3955cQ) Enum.valueOf(EnumC3955cQ.class, r1);
    }

    public static EnumC3955cQ[] values() {
        return (EnumC3955cQ[]) A01.clone();
    }
}
