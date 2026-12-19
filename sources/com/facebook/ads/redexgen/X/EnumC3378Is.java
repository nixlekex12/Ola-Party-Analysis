package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Is, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3378Is extends Enum<EnumC3378Is> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC3378Is[] A01 = null;
    public static final EnumC3378Is A02 = null;
    public static final EnumC3378Is A03 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 54);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{39, 54, 34, 36, 50, 51, 46, 50, Utf8.REPLACEMENT_BYTE, 39, 55, 48, 57};
    }

    static {
        A01();
        EnumC3378Is r3 = new EnumC3378Is(A00(6, 7, 72), 0);
        A03 = r3;
        EnumC3378Is r1 = new EnumC3378Is(A00(0, 6, 65), 1);
        A02 = r1;
        A01 = new EnumC3378Is[]{r3, r1};
    }

    public EnumC3378Is(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3378Is valueOf(String r1) {
        return (EnumC3378Is) Enum.valueOf(EnumC3378Is.class, r1);
    }

    public static EnumC3378Is[] values() {
        return (EnumC3378Is[]) A01.clone();
    }
}
