package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3368Ig {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 46);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{68, 65, 75, 82, 122, 70, 74, 75, 67, 76, 66, 122, 86, 64, 75, 65, 122, 67, 71, 73, 74, 66, 76, 75, 122, 68, 86, 76, 65, 75, 78, 68, 93, 117, 67, 78, 76, 75, 117, 88, 79, 76, 88, 79, 89, 66, 117, 94, 67, 71, 79, 117, 71, 89, 64, 69, 79, 86, 126, 82, 73, 78, 84, 77, 69, 126, 82, 68, 79, 69, 126, 64, 81, 81, 126, 72, 79, 71, 78, 126, 72, 79, 126, 84, 82, 68, 83, 126, 64, 70, 68, 79, 85, 19, 22, 28, 5, 45, 7, 1, 23, 45, 20, 16, 70, 19, 45, 27, 22, 78, 75, 65, 88, 112, 90, 92, 74, 112, 73, 77, 27, 78, 112, 70, 75, 112, 73, 70, 93, 92, 91, 74, 79, 69, 92, 116, 94, 88, 78, 89, 116, 74, 76, 78, 69, 95, 116, 89, 78, 77, 89, 78, 88, 67, 116, 95, 66, 70, 78, 116, 70, 88};
        String[] r2 = A01;
        String r1 = r2[3];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L5;
        String[] r3 = A01;
        r3[1] = "p5GsoscRd";
        r3[5] = "RXaFE6KJ1";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"z7fl6yLDnX", "I6ms8PC1R", "9l2yniCsNs", "ncU3wODxdj", "6", "W2f8yLUdf", "uAQeVH6Pts8Oja8tshXK2PPYPpxDyirV", "v"};
        A03();
    }

    public static long A00(Context r3) {
        return C3369Ih.A0R(r3).A2U(A02(29, 25, 4), -1);
    }

    public static long A01(Context r3) {
        return C3369Ih.A0R(r3).A2U(A02(131, 31, 5), -1);
    }

    public static boolean A04(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A02(54, 39, 15), true);
    }

    public static boolean A05(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A02(0, 29, 11), false);
    }

    public static boolean A06(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A02(93, 16, 92), false);
    }

    public static boolean A07(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A02(109, 22, 1), false);
    }
}
