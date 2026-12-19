package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum QG extends Enum<QG> {
    public static byte[] A01;
    public static final /* synthetic */ QG[] A02 = null;
    public static final QG A03 = null;
    public static final QG A04 = null;
    public static final QG A05 = null;
    public static final QG A06 = null;
    public static final QG A07 = null;
    public static final QG A08 = null;
    public static final QG A09 = null;
    public static final QG A0A = null;
    public static final QG A0B = null;
    public final int A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 11);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-85, -80, -95, 113, 121, 120, 105, -47, -62, -42, -44, -58, -46, -50, -61, -37, 119, 106, 120, 122, 114, 106, -82, -90, -92, -85, -63, -74, -70, -78, -93, -100, -101, -93, -94, -109, -63, -76, -80, -62, -84, -83, -73, -80, -54, -76, -72, -69, -67, -80, -66, -66, -76, -70, -71};
    }

    static {
        A01();
        QG r14 = new QG(A00(12, 4, 119), 0, 0);
        A06 = r14;
        QG r12 = new QG(A00(22, 4, 80), 1, 1);
        A08 = r12;
        QG r10 = new QG(A00(26, 4, 98), 2, 2);
        A09 = r10;
        QG r8 = new QG(A00(0, 3, 83), 3, 3);
        A03 = r8;
        QG r7 = new QG(A00(7, 5, 118), 4, 4);
        A05 = r7;
        QG r6 = new QG(A00(16, 6, 26), 5, 5);
        A07 = r6;
        QG r5 = new QG(A00(3, 4, 25), 6, 6);
        A04 = r5;
        QG r4 = new QG(A00(30, 6, 67), 7, 7);
        A0A = r4;
        QG r2 = new QG(A00(36, 19, 96), 8, 10);
        A0B = r2;
        A02 = new QG[]{r14, r12, r10, r8, r7, r6, r5, r4, r2};
    }

    public QG(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static QG valueOf(String r1) {
        return (QG) Enum.valueOf(QG.class, r1);
    }

    public static QG[] values() {
        return (QG[]) A02.clone();
    }
}
