package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC29340e extends Enum<EnumC29340e> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC29340e[] A02 = null;
    public static final EnumC29340e A03 = null;
    public static final EnumC29340e A04 = null;
    public static final EnumC29340e A05 = null;
    public static final EnumC29340e A06 = null;
    public static final EnumC29340e A07 = null;
    public static final EnumC29340e A08 = null;
    public static final EnumC29340e A09 = null;
    public static final EnumC29340e A0A = null;
    public static final EnumC29340e A0B = null;
    public static final EnumC29340e A0C = null;
    public final String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 50);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{19, 17, 2, 31, 5, 3, 21, 28, 16, 27, 18, 26, 29, 22, 23, 115, 120, 113, 121, 126, 117, 116, 111, 121, 125, 113, 119, 117, 17, 26, 19, 27, 28, 23, 22, 13, 4, 27, 22, 23, 29, 104, 127, 96, 115, 100, 117, 110, 126, 101, 104, 90, 77, 82, 65, 87, 83, 95, 89, 91, 78, 89, 70, 85, 92, 67, 78, 79, 69, 109, 105, 101, 99, 97, 9, 21, 24, 0, 24, 27, 21, 28, 92, 67, 78, 79, 69, 55, 53, 38, 59, 33, 39, 49, 56, 27, 16, 25, 17, 22, 29, 28, 92, 87, 94, 86, 81, 90, 91, 96, 86, 82, 94, 88, 90, 74, 65, 72, 64, 71, 76, 77, 118, 95, 64, 77, 76, 70, 6, 17, 14, 61, 10, 27, 0, 16, 11, 6, 48, 39, 56, 11, 61, 57, 53, 51, 49, 44, 59, 36, 23, 62, 33, 44, 45, 39, 72, 76, 64, 70, 68, 50, 46, 35, 59, 35, 32, 46, 39, 40, 55, 58, 59, 49};
    }

    static {
        A01();
        EnumC29340e r14 = new EnumC29340e(A00(82, 5, 56), 0, A00(169, 5, 108));
        A0C = r14;
        EnumC29340e r12 = new EnumC29340e(A00(69, 5, 22), 1, A00(156, 5, 19));
        A0A = r12;
        EnumC29340e r10 = new EnumC29340e(A00(0, 8, 98), 2, A00(87, 8, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        A03 = r10;
        EnumC29340e r9 = new EnumC29340e(A00(74, 8, 107), 3, A00(161, 8, 112));
        A0B = r9;
        EnumC29340e r8 = new EnumC29340e(A00(41, 10, 30), 4, A00(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 10, 80));
        A07 = r8;
        EnumC29340e r7 = new EnumC29340e(A00(60, 9, 56), 5, A00(147, 9, 122));
        A09 = r7;
        EnumC29340e r6 = new EnumC29340e(A00(51, 9, 44), 6, A00(138, 9, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        A08 = r6;
        EnumC29340e r5 = new EnumC29340e(A00(8, 7, 97), 7, A00(95, 7, 74));
        A04 = r5;
        EnumC29340e r4 = new EnumC29340e(A00(15, 13, 2), 8, A00(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 13, 13));
        A05 = r4;
        EnumC29340e r2 = new EnumC29340e(A00(28, 13, 96), 9, A00(115, 13, 27));
        A06 = r2;
        A02 = new EnumC29340e[]{r14, r12, r10, r9, r8, r7, r6, r5, r4, r2};
    }

    public EnumC29340e(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public final String A02() {
        return this.A00;
    }

    public static EnumC29340e valueOf(String r1) {
        return (EnumC29340e) Enum.valueOf(EnumC29340e.class, r1);
    }

    public static EnumC29340e[] values() {
        return (EnumC29340e[]) A02.clone();
    }
}
