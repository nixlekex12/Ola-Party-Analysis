package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3944cC extends Enum<EnumC3944cC> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3944cC[] A01 = null;
    public static final EnumC3944cC A02 = null;
    public static final EnumC3944cC A03 = null;
    public static final EnumC3944cC A04 = null;
    public static final EnumC3944cC A05 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 76);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{124, 113, 106, 124, 100, 110, 21, 25, 1, 26, 29, 116, 127, 108, 127, 104, 116, 111, 106, 111, 110, 118, 111};
    }

    static {
        A01();
        EnumC3944cC r7 = new EnumC3944cC(A00(0, 6, 113), 0);
        A02 = r7;
        EnumC3944cC r5 = new EnumC3944cC(A00(16, 7, 109), 1);
        A05 = r5;
        EnumC3944cC r3 = new EnumC3944cC(A00(6, 5, 20), 2);
        A03 = r3;
        EnumC3944cC r1 = new EnumC3944cC(A00(11, 5, 118), 3);
        A04 = r1;
        A01 = new EnumC3944cC[]{r7, r5, r3, r1};
    }

    public EnumC3944cC(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3944cC valueOf(String r1) {
        return (EnumC3944cC) Enum.valueOf(EnumC3944cC.class, r1);
    }

    public static EnumC3944cC[] values() {
        return (EnumC3944cC[]) A01.clone();
    }
}
