package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC29360g extends Enum<EnumC29360g> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC29360g[] A01 = null;
    public static final EnumC29360g A02 = null;
    public static final EnumC29360g A03 = null;
    public static final EnumC29360g A04 = null;
    public static final EnumC29360g A05 = null;
    public static final EnumC29360g A06 = null;
    public static final EnumC29360g A07 = null;
    public static final EnumC29360g A08 = null;
    public static final EnumC29360g A09 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-27, -12, -12, 3, -9, -8, -13, -10, -23, -6, -8, 5, 5, 6, 11, 22, 6, 7, -4, 5, -7, -9, 4, 4, 5, 10, 21, 10, 8, -9, -7, 1, -60, -46, -49, -48, -48, -59, -60, 7, 26, 22, 7, 20, 16, 3, 14, 33, 4, 20, 17, 25, 21, 7, 20, 16, 8, 9, 5, 6, 5, -4, -56, -69, -70, -65, -56, -69, -71, -54, -43, -54, -59, -43, -73, -58, -58};
    }

    static {
        A01();
        EnumC29360g r14 = new EnumC29360g(A00(58, 4, 82), 0);
        A08 = r14;
        EnumC29360g r12 = new EnumC29360g(A00(9, 11, 82), 1);
        A03 = r12;
        EnumC29360g r10 = new EnumC29360g(A00(20, 12, 81), 2);
        A04 = r10;
        EnumC29360g r8 = new EnumC29360g(A00(62, 15, 17), 3);
        A09 = r8;
        EnumC29360g r6 = new EnumC29360g(A00(0, 9, 63), 4);
        A02 = r6;
        EnumC29360g r0 = new EnumC29360g(A00(55, 3, 98), 5);
        A07 = r0;
        EnumC29360g r4 = new EnumC29360g(A00(39, 16, 93), 6);
        A06 = r4;
        EnumC29360g r2 = new EnumC29360g(A00(32, 7, 27), 7);
        A05 = r2;
        A01 = new EnumC29360g[]{r14, r12, r10, r8, r6, r0, r4, r2};
    }

    public EnumC29360g(String r1, int r2) {
        super(r1, r2);
    }

    public static boolean A02(EnumC29360g r1) {
        if (A03.equals(r1) == false) goto L5;
    L6:
        return true;
    L5:
        if (A04.equals(r1) == true) goto L6;
        return false;
    }

    public static EnumC29360g valueOf(String r1) {
        return (EnumC29360g) Enum.valueOf(EnumC29360g.class, r1);
    }

    public static EnumC29360g[] values() {
        return (EnumC29360g[]) A01.clone();
    }
}
