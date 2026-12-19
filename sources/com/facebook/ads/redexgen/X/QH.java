package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum QH extends Enum<QH> {
    public static byte[] A01;
    public static final /* synthetic */ QH[] A02 = null;
    public static final QH A03 = null;
    public static final QH A04 = null;
    public static final QH A05 = null;
    public static final QH A06 = null;
    public static final QH A07 = null;
    public static final QH A08 = null;
    public static final QH A09 = null;
    public static final QH A0A = null;
    public final int A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{9, 30, 1, 18, 5, 20, 15, 31, 4, 9, 18, 2, 3, 18, 9, 8, 30, 25, 31, 2, 20, 8, 31, 0, 19, 4, 21, 14, 30, 5, 8, 19, 31, 7, 5, 28, 38, 53, 44, 44, 51, 35, 50, 37, 37, 46, Utf8.REPLACEMENT_BYTE, 54, 41, 36, 37, 47, Utf8.REPLACEMENT_BYTE, 54, 41, 37, 55, Utf8.REPLACEMENT_BYTE, 47, 46, Utf8.REPLACEMENT_BYTE, 36, 37, 51, 52, 50, 47, 57, 89, 94, 68, 85, 66, 67, 68, 89, 68, 89, 81, 92, 79, 70, 89, 84, 85, 95, 79, 70, 89, 85, 71, 79, 84, 85, 67, 68, 66, 95, 73, 23, 28, 14, 6, 15, 16, 29, 28, 22, 6, 16, 23, 13, 28, 11, 10, 13, 16, 13, 16, 24, 21, 6, 23, 30, 13, 6, 27, 12, 13, 13, 22, 23, 80, 91, 73, 65, 72, 87, 90, 91, 81, 65, 87, 80, 74, 91, 76, 77, 74, 87, 74, 87, 95, 82, 65, 74, 81, 81, 82, 92, 95, 76, 65, 93, 82, 81, 77, 91, 65, 93, 82, 87, 93, 85, 91, 90, 86, 65, 83, 69, 86, 64, 65, 64, 91, 82, 77, 64, 65, 75, 91, 80, 75, 75, 72, 70, 69, 86, 91, 71, 72, 75, 87, 65, 91, 71, 72, 77, 71, 79, 65, 64, 40, 48, 50, 43, 36, 43, 55, 46, 60, 50, 53};
    }

    static {
        A01();
        QH r14 = new QH(A00(68, 31, 95), 0, 101);
        A06 = r14;
        QH r12 = new QH(A00(176, 36, 75), 1, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        A09 = r12;
        QH r10 = new QH(A00(212, 11, 52), 2, 103);
        A0A = r10;
        QH r8 = new QH(A00(99, 33, 22), 3, LocationRequest.PRIORITY_LOW_POWER);
        A07 = r8;
        QH r6 = new QH(A00(132, 44, 81), 4, LocationRequest.PRIORITY_NO_POWER);
        A08 = r6;
        QH r5 = new QH(A00(36, 32, 47), 5, 106);
        A05 = r5;
        QH r4 = new QH(A00(21, 15, 3), 6, 107);
        A04 = r4;
        QH r2 = new QH(A00(0, 21, 2), 7, 108);
        A03 = r2;
        A02 = new QH[]{r14, r12, r10, r8, r6, r5, r4, r2};
    }

    public QH(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public final int A02() {
        return this.A00;
    }

    public static QH valueOf(String r1) {
        return (QH) Enum.valueOf(QH.class, r1);
    }

    public static QH[] values() {
        return (QH[]) A02.clone();
    }
}
