package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3601Rm extends Enum<EnumC3601Rm> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3601Rm[] A01 = null;
    public static final EnumC3601Rm A02 = null;
    public static final EnumC3601Rm A03 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 40);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-124, -115, -118, -122, -113, -107, -96, -112, -104, -113, -122, -123, -112, -126, -113, -109, -126, -113, -100, -116, -108, -117, -126, -127};
    }

    static {
        A01();
        EnumC3601Rm r3 = new EnumC3601Rm(A00(0, 12, 25), 0);
        A02 = r3;
        EnumC3601Rm r1 = new EnumC3601Rm(A00(12, 12, 21), 1);
        A03 = r1;
        A01 = new EnumC3601Rm[]{r3, r1};
    }

    public EnumC3601Rm(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3601Rm valueOf(String r1) {
        return (EnumC3601Rm) Enum.valueOf(EnumC3601Rm.class, r1);
    }

    public static EnumC3601Rm[] values() {
        return (EnumC3601Rm[]) A01.clone();
    }
}
