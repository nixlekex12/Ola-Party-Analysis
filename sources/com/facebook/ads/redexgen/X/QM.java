package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum QM extends Enum<QM> {
    public static byte[] A00;
    public static final /* synthetic */ QM[] A01 = null;
    public static final QM A02 = null;
    public static final QM A03 = null;
    public static final QM A04 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{10, 30, 31, 4, 20, 24, 31, 10, 25, 31, 14, 15, 66, 67, 88, 83, 95, 88, 77, 94, 88, 73, 72, 18, 20, 2, 21, 24, 20, 19, 6, 21, 19, 2, 3};
    }

    static {
        A01();
        QM r5 = new QM(A00(12, 11, 120), 0);
        A03 = r5;
        QM r3 = new QM(A00(23, 12, 51), 1);
        A04 = r3;
        QM r1 = new QM(A00(0, 12, 63), 2);
        A02 = r1;
        A01 = new QM[]{r5, r3, r1};
    }

    public QM(String r1, int r2) {
        super(r1, r2);
    }

    public static QM valueOf(String r1) {
        return (QM) Enum.valueOf(QM.class, r1);
    }

    public static QM[] values() {
        return (QM[]) A01.clone();
    }
}
