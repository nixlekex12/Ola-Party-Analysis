package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ip, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3375Ip extends Enum<EnumC3375Ip> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3375Ip[] A01 = null;
    public static final EnumC3375Ip A02 = null;
    public static final EnumC3375Ip A03 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 84);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-75, -72, -86, -83, -78, -73, -80, -50, -63, -67, -64, -43};
    }

    static {
        A01();
        EnumC3375Ip r3 = new EnumC3375Ip(A00(0, 7, 21), 0);
        A02 = r3;
        EnumC3375Ip r1 = new EnumC3375Ip(A00(7, 5, 40), 1);
        A03 = r1;
        A01 = new EnumC3375Ip[]{r3, r1};
    }

    public EnumC3375Ip(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3375Ip valueOf(String r1) {
        return (EnumC3375Ip) Enum.valueOf(EnumC3375Ip.class, r1);
    }

    public static EnumC3375Ip[] values() {
        return (EnumC3375Ip[]) A01.clone();
    }
}
