package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.12, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum AnonymousClass12 extends Enum<AnonymousClass12> {
    public static byte[] A01;
    public static final /* synthetic */ AnonymousClass12[] A02 = null;
    public static final AnonymousClass12 A03 = null;
    public static final AnonymousClass12 A04 = null;
    public static final AnonymousClass12 A05 = null;
    public final String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 53);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{126, -119, -119, -38, -50, -37, -30, -50, -39, -71, -70, -71, -80, -105, -94, -94, -12, -24, -11, -4, -24, -13, -90, -89, -90, -99};
    }

    static {
        A01();
        AnonymousClass12 r6 = new AnonymousClass12(A00(0, 3, 8), 0, A00(13, 3, 1));
        A03 = r6;
        AnonymousClass12 r4 = new AnonymousClass12(A00(9, 4, 54), 1, A00(22, 4, 3));
        A05 = r4;
        AnonymousClass12 r1 = new AnonymousClass12(A00(3, 6, 88), 2, A00(16, 6, 82));
        A04 = r1;
        A02 = new AnonymousClass12[]{r6, r4, r1};
    }

    public AnonymousClass12(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }

    public static AnonymousClass12 valueOf(String r1) {
        return (AnonymousClass12) Enum.valueOf(AnonymousClass12.class, r1);
    }

    public static AnonymousClass12[] values() {
        return (AnonymousClass12[]) A02.clone();
    }
}
