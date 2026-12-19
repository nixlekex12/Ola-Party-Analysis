package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum QO extends Enum<QO> {
    public static byte[] A01;
    public static final /* synthetic */ QO[] A02 = null;
    public static final QO A03 = null;
    public static final QO A04 = null;
    public static final QO A05 = null;
    public static final QO A06 = null;
    public static final QO A07 = null;
    public String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 71);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{79, 64, 85, 72, 87, 68, 94, 64, 69, 94, 66, 77, 72, 66, 74, 45, 34, 55, 42, 53, 38, 60, 32, 44, 46, 51, 47, 38, 55, 38, 113, 126, 107, 118, 105, 122, 96, 122, 113, 123, 96, 126, 124, 107, 118, 105, 118, 107, 102, 60, 51, 38, 59, 36, 55, 45, 55, 32, 32, 61, 32, 121, 118, 99, 126, 97, 114, 104, 126, 122, 103, 101, 114, 100, 100, 126, 120, 121, 121, 117, 119, 52, 124, 123, 121, 127, 120, 117, 117, 113, 52, 123, 126, 105, 52, 116, 123, 110, 115, 108, 127, 52, 123, 126, 69, 121, 118, 115, 121, 113, 4, 8, 10, 73, 1, 6, 4, 2, 5, 8, 8, 12, 73, 6, 3, 20, 73, 9, 6, 19, 14, 17, 2, 73, 6, 3, 56, 14, 10, 23, 21, 2, 20, 20, 14, 8, 9, 56, 52, 54, 117, 61, 58, 56, 62, 57, 52, 52, 48, 117, 58, Utf8.REPLACEMENT_BYTE, 40, 117, 53, 58, 47, 50, 45, 62, 117, 56, 52, 54, 43, 55, 62, 47, 62, Utf8.REPLACEMENT_BYTE, 28, 16, 18, 81, 25, 30, 28, 26, 29, 16, 16, 20, 81, 30, 27, 12, 81, 17, 30, 11, 22, 9, 26, 81, 26, 17, 27, 32, 30, 28, 11, 22, 9, 22, 11, 6, 43, 39, 37, 102, 46, 41, 43, 45, 42, 39, 39, 35, 102, 41, 44, 59, 102, 38, 41, 60, 33, 62, 45, 102, 45, 58, 58, 39, 58};
    }

    static {
        A01();
        QO r9 = new QO(A00(15, 15, 36), 0, A00(147, 33, 28));
        A04 = r9;
        QO r7 = new QO(A00(30, 19, 120), 1, A00(180, 36, 56));
        A05 = r7;
        QO r5 = new QO(A00(49, 12, 53), 2, A00(216, 29, 15));
        A06 = r5;
        QO r3 = new QO(A00(0, 15, 70), 3, A00(78, 32, 93));
        A03 = r3;
        QO r1 = new QO(A00(61, 17, 112), 4, A00(110, 37, 32));
        A07 = r1;
        A02 = new QO[]{r9, r7, r5, r3, r1};
    }

    public QO(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public final String A02() {
        return this.A00;
    }

    public static QO valueOf(String r1) {
        return (QO) Enum.valueOf(QO.class, r1);
    }

    public static QO[] values() {
        return (QO[]) A02.clone();
    }
}
