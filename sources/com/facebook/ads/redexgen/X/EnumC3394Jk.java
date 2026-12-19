package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3394Jk extends Enum<EnumC3394Jk> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3394Jk[] A01 = null;
    public static final EnumC3394Jk A02 = null;
    public static final EnumC3394Jk A03 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 77);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{18, 13, -95, -94, -95, -104};
    }

    static {
        A01();
        EnumC3394Jk r3 = new EnumC3394Jk(A00(0, 2, 124), 0);
        A02 = r3;
        EnumC3394Jk r1 = new EnumC3394Jk(A00(2, 4, 6), 1);
        A03 = r1;
        A01 = new EnumC3394Jk[]{r3, r1};
    }

    public EnumC3394Jk(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3394Jk valueOf(String r1) {
        return (EnumC3394Jk) Enum.valueOf(EnumC3394Jk.class, r1);
    }

    public static EnumC3394Jk[] values() {
        return (EnumC3394Jk[]) A01.clone();
    }
}
