package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum LA extends Enum<LA> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ LA[] A03 = null;
    public static final LA A04 = null;
    public static final LA A05 = null;
    public static final LA A06 = null;
    public final int A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 85);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        if (A02[2].length() == 27) goto L7;
        String[] r2 = A02;
        r2[1] = "i";
        r2[0] = "v";
        A01 = new byte[]{117, 104, 104, 115, 98, 99, 122, 97, 100, 97, 96, 120, 97, 68, 95, 67, 94, 94, 69, 84, 85};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"D", "C", "8vWlkexf09f1piT", "bgKjpA4PjvHZdywoorD", "7PPvca8DkKgRdh14PD5p9M98ffpM", "UMv18", "Efwwh", "kVnW00famwT2UvCG2iLw1Nw0GuoWmmQs"};
        A01();
        LA r5 = new LA(A00(6, 7, 122), 0, 0);
        A05 = r5;
        LA r3 = new LA(A00(13, 8, 68), 1, 1);
        A06 = r3;
        LA r1 = new LA(A00(0, 6, 114), 2, 2);
        A04 = r1;
        A03 = new LA[]{r5, r3, r1};
    }

    public LA(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static LA valueOf(String r1) {
        return (LA) Enum.valueOf(LA.class, r1);
    }

    public static LA[] values() {
        return (LA[]) A03.clone();
    }
}
