package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29962p {
    public static byte[] A00;
    public static String[] A01;
    public static final ThreadLocal<double[]> A02 = null;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 52);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{-104, -93, -89, -97, -104, 87, -92, -84, -86, -85, 87, -103, -100, 87, -103, -100, -85, -82, -100, -100, -91, 87, 103, 87, -104, -91, -101, 87, 105, 108, 108, 101, -59, -53, -54, -82, -49, -48, 118, -61, -53, -55, -54, 118, -66, -73, -52, -69, 118, -73, 118, -62, -69, -60, -67, -54, -66, 118, -59, -68, 118, -119, -124};
    }

    static {
        A01 = new String[]{"5xFyhJyAmXwpndJ9EoKqTFqqLI0O0t2g", "XKBE22ujheeLcTYagdBtfv4d5l35c1GL", "dLXeMiu6Rni", "1iBW7", "i8dAz", "3kaHypJVzQjnFbgNDhrnWnyYOdOCg92b", "E8vO87QQkuay4qK7aMyGFQLc0ZjeOzJS", "6MpCOYCclTS"};
        A04();
        A02 = new ThreadLocal();
    }

    public static double A00(int r3) {
        double[] r1 = A07();
        A06(r3, r1);
        return r1[1] / 100.0d;
    }

    public static int A01(int r4, int r5) {
        if (r5 < 0) goto L12;
        String[] r2 = A01;
        String r1 = r2[7];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L6;
        String[] r3 = A01;
        r3[4] = "QbRpT";
        r3[3] = "VTwjf";
        if (r5 > 255) goto L12;
        return (16777215 & r4) | (r5 << 24);
    L6:
        throw new RuntimeException();
    L12:
        throw new IllegalArgumentException(A03(0, 32, 3));
    }

    public static int A02(int r6, int r7, float r8) {
        float r5 = 1.0f - r8;
        float r3 = Color.alpha(r6) * r5;
        float inverseRatio = Color.alpha(r7);
        float g = r3 + (inverseRatio * r8);
        float r2 = Color.red(r6) * r5;
        float inverseRatio2 = Color.red(r7);
        float r = r2 + (inverseRatio2 * r8);
        float a = Color.green(r6);
        float inverseRatio3 = Color.green(r7);
        float a2 = (a * r5) + (inverseRatio3 * r8);
        float r4 = Color.blue(r6) * r5;
        float inverseRatio4 = Color.blue(r7);
        float b = r4 + (inverseRatio4 * r8);
        return Color.argb((int) g, (int) r, (int) a2, (int) b);
    }

    public static void A05(int r16, int r17, int r18, double[] r19) {
        if (r19.length != 3) goto L19;
        double sb = ((double) r16) / 255.0d;
        if (sb >= 0.04045d) goto L17;
        double sb2 = sb / 12.92d;
    L7:
        double sr = ((double) r17) / 255.0d;
        if (sr >= 0.04045d) goto L16;
        double sr2 = sr / 12.92d;
    L10:
        double sb3 = ((double) r18) / 255.0d;
        if (sb3 >= 0.04045d) goto L15;
        double sb4 = sb3 / 12.92d;
    L13:
        double sg = 0.4124d * sb2;
        r19[0] = ((sg + (0.3576d * sr2)) + (0.1805d * sb4)) * 100.0d;
        double sg2 = 0.2126d * sb2;
        r19[1] = ((sg2 + (0.7152d * sr2)) + (0.0722d * sb4)) * 100.0d;
        double sg3 = 0.0193d * sb2;
        r19[2] = ((sg3 + (0.1192d * sr2)) + (0.9505d * sb4)) * 100.0d;
        return;
    L15:
        double sg4 = 0.055d + sb3;
        sb4 = Math.pow(sg4 / 1.055d, 2.4d);
        goto L13
    L16:
        sr2 = Math.pow((sr + 0.055d) / 1.055d, 2.4d);
        goto L10
    L17:
        sb2 = Math.pow((sb + 0.055d) / 1.055d, 2.4d);
        goto L7
    L19:
        throw new IllegalArgumentException(A03(32, 31, 34));
    }

    public static void A06(int r3, double[] r4) {
        A05(Color.red(r3), Color.green(r3), Color.blue(r3), r4);
    }

    public static double[] A07() {
        ThreadLocal<double[]> r1 = A02;
        double[] r0 = r1.get();
        if (r0 != null) goto L6;
        double[] r2 = new double[3];
        r1.set(r2);
        return r2;
    L6:
        return r0;
    }
}
