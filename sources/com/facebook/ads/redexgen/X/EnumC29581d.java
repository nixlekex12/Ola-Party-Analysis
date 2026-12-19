package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC29581d extends Enum<EnumC29581d> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC29581d[] A02 = null;
    public static final EnumC29581d A03 = null;
    public static final EnumC29581d A04 = null;
    public static final EnumC29581d A05 = null;
    public final String A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 32);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{24, 23, 18, 27, 1, 14, 12, 27, 29, 31, 29, 22, 27, 3, 1, 28, 11, 10, 12, 3, 1, 22, 16, 18, 16, 27, 22, 119, 101, 98, 118, 105, 101, 119, 127, 112, 114, 101, 99, 97, 99, 104, 101};
    }

    static {
        A02();
        String r0 = A01(27, 16, 0);
        EnumC29581d r5 = new EnumC29581d(r0, 0, r0);
        A05 = r5;
        String r1 = A01(13, 14, 115);
        EnumC29581d r3 = new EnumC29581d(r1, 1, r1);
        A04 = r3;
        String r2 = A01(0, 13, 126);
        EnumC29581d r4 = new EnumC29581d(r2, 2, r2);
        A03 = r4;
        A02 = new EnumC29581d[]{r5, r3, r4};
    }

    public EnumC29581d(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static EnumC29581d A00(String r5) {
        EnumC29581d[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L9;
        EnumC29581d r1 = r4[r2];
        if (r1.A00.equalsIgnoreCase(r5) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L9:
        return A03;
    }

    public static EnumC29581d valueOf(String r1) {
        return (EnumC29581d) Enum.valueOf(EnumC29581d.class, r1);
    }

    public static EnumC29581d[] values() {
        return (EnumC29581d[]) A02.clone();
    }
}
