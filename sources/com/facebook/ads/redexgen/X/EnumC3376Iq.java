package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3376Iq extends Enum<EnumC3376Iq> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3376Iq[] A01 = null;
    public static final EnumC3376Iq A02 = null;
    public static final EnumC3376Iq A03 = null;
    public static final EnumC3376Iq A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 14);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{98, 101, 92, 90, 92, 97, 84, 95, -49, -47, -66, -49, -63, -51, -47, -63, -54, -48, 122, 109, 105, 123, 101, 102, 109, 112, 109, 120, 125};
    }

    static {
        A01();
        EnumC3376Iq r5 = new EnumC3376Iq(A00(0, 8, 5), 0);
        A02 = r5;
        EnumC3376Iq r3 = new EnumC3376Iq(A00(8, 10, 110), 1);
        A03 = r3;
        EnumC3376Iq r1 = new EnumC3376Iq(A00(18, 11, 22), 2);
        A04 = r1;
        A01 = new EnumC3376Iq[]{r5, r3, r1};
    }

    public EnumC3376Iq(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3376Iq valueOf(String r1) {
        return (EnumC3376Iq) Enum.valueOf(EnumC3376Iq.class, r1);
    }

    public static EnumC3376Iq[] values() {
        return (EnumC3376Iq[]) A01.clone();
    }
}
