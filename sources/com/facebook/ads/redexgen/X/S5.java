package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum S5 extends Enum<S5> {
    public static byte[] A01;
    public static final /* synthetic */ S5[] A02 = null;
    public static final S5 A03 = null;
    public static final S5 A04 = null;
    public String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 95);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-22, -19, -16, -16, -70, -75, -87, -90, -71, -86, -35, -32, -29, -29, 64, 59, 47, 44, Utf8.REPLACEMENT_BYTE, 48};
    }

    static {
        A01();
        S5 r4 = new S5(A00(0, 4, 69), 0, A00(10, 4, 24));
        A03 = r4;
        S5 r1 = new S5(A00(4, 6, 6), 1, A00(14, 6, 108));
        A04 = r1;
        A02 = new S5[]{r4, r1};
    }

    public S5(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public final String A02() {
        return this.A00;
    }

    public static S5 valueOf(String r1) {
        return (S5) Enum.valueOf(S5.class, r1);
    }

    public static S5[] values() {
        return (S5[]) A02.clone();
    }
}
