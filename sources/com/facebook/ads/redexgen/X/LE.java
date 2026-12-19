package com.facebook.ads.redexgen.X;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LE {
    public static byte[] A00;
    public static final String A01 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 89);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{108, 78, 65, 8, 91, 15, 75, 74, 91, 74, 93, 66, 70, 65, 74, 15, 70, 73, 15, 78, 95, 95, 15, 70, 92, 15, 122, 65, 70, 91, 86, 1, 24, 34, 113, 4, Utf8.REPLACEMENT_BYTE, 56, 37, 40, 113, 48, 33, 33, 107, 113, 118, 122, 120, 59, 115, 116, 118, 112, 119, 122, 122, 126, 59, 103, 112, 116, 118, 97, 59, 71, 112, 116, 118, 97, 84, 118, 97, 124, 99, 124, 97, 108, 4, 8, 10, 73, 18, 9, 14, 19, 30, 84, 3, 73, 23, 11, 6, 30, 2, 21, 73, 50, 9, 14, 19, 30, 55, 11, 6, 30, 2, 21, 38, 4, 19, 14, 17, 14, 19, 30};
    }

    static {
        A01();
        A01 = LE.class.getSimpleName();
    }

    public LE() {
    }

    public static boolean A02() {
        Class.forName(A00(46, 32, 76));     // Catch: Throwable -> L4
        return true;
    L4:
        return false;
    }

    public static boolean A03() {
        Class.forName(A00(78, 38, 62));     // Catch: Throwable -> L4
        return true;
    L4:
        return false;
    }

    public static boolean A04(int r1, int r2) {
        if (r1 < 640) goto L7;
        if (r2 < 640) goto L7;
        return true;
    L7:
        return false;
    }

    public static boolean A05(C31087f r10) {
        boolean r9 = false;
        PackageManager r1 = r10.getPackageManager();     // Catch: Throwable -> L23
        if (r1 != null) goto L6;
        return false;
    L6:
        boolean isUnity = true;
        ActivityInfo[] r7 = r1.getPackageInfo(r10.getPackageName(), 1).activities;     // Catch: Throwable -> L23
        if (r7 == null) goto L15;
        int r6 = r7.length;     // Catch: Throwable -> L23
        int r5 = 0;
    L9:
        if (r5 >= r6) goto L15;
        boolean activityDeclared = A00(78, 38, 62).equals(r7[r5].name);     // Catch: Throwable -> L23
        if (activityDeclared == true) goto L14;
        r5 = r5 + 1;     // Catch: Throwable -> L23
        goto L9
    L14:
        r9 = true;
    L15:
        if (r9 == true) goto L18;
        boolean activityDeclared2 = A03();     // Catch: Throwable -> L23
        if (activityDeclared2 == true) goto L18;
        isUnity = false;
    L18:
        boolean activityDeclared3 = r10.A04().A8z();     // Catch: Throwable -> L23
        if (activityDeclared3 == false) goto L22;
        String r0 = A00(32, 14, 8) + isUnity;     // Catch: Throwable -> L23
    L22:
        return isUnity;
    L23:
        th = move-exception;
        if (r10.A04().A8z() == false) goto L27;
        Log.e(A01, A00(0, 32, 118), th);
    L27:
        return false;
    }
}
