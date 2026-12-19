package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3435Lc extends Enum<EnumC3435Lc> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC3435Lc[] A02 = null;
    public static final EnumC3435Lc A03 = null;
    public static final EnumC3435Lc A04 = null;
    public static final EnumC3435Lc A05 = null;
    public static final EnumC3435Lc A06 = null;
    public static final EnumC3435Lc A07 = null;
    public static final EnumC3435Lc A08 = null;
    public final int A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 61);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-85, -83, -96, -89, -86, -93, -67, -112, -91, -36, -34, -47, -40, -37, -44, -18, -62, -42, -45, -43, -56, -49, -46, -53, -27, -70, -51, -26, -24, -37, -30, -27, -34, -8, -30, -25, -19, -34, -21, -25, -34, -19, -90, -89, -90, -99, -34, -41, -44, -41, -40, -32, -41};
    }

    static {
        A01();
        EnumC3435Lc r11 = new EnumC3435Lc(A00(46, 7, 76), 0, 0);
        A08 = r11;
        EnumC3435Lc r9 = new EnumC3435Lc(A00(42, 4, 27), 1, 0);
        A07 = r9;
        EnumC3435Lc r7 = new EnumC3435Lc(A00(27, 15, 92), 2, 1);
        A06 = r7;
        EnumC3435Lc r5 = new EnumC3435Lc(A00(0, 9, 33), 3, 2);
        A03 = r5;
        EnumC3435Lc r3 = new EnumC3435Lc(A00(9, 9, 82), 4, 3);
        A04 = r3;
        EnumC3435Lc r1 = new EnumC3435Lc(A00(18, 9, 73), 5, 4);
        A05 = r1;
        A02 = new EnumC3435Lc[]{r11, r9, r7, r5, r3, r1};
    }

    public EnumC3435Lc(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static EnumC3435Lc valueOf(String r1) {
        return (EnumC3435Lc) Enum.valueOf(EnumC3435Lc.class, r1);
    }

    public static EnumC3435Lc[] values() {
        return (EnumC3435Lc[]) A02.clone();
    }
}
