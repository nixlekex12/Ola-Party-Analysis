package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.android.HwBuildEx;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3371Ik {
    public static byte[] A00;
    public static final AtomicBoolean A01 = null;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 102);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A00 = new byte[]{5, 8, 18, 27, 3, 22, 22, 3, 5, 8, 3, 22, 9, 21, 25, 9, 23, 24, 3, 24, 13, 17, 9, 19, 25, 24, -42, -39, -29, -20, -44, -25, -25, -44, -38, -29, -42, -41, -31, -38, -39, -23, -20, -10, -1, -25, -6, -6, -25, -18, -21, -25, -19, 0, -8, -15, -6, -23, -4, -15, -9, -10, -25, -4, -15, -11, -19, -9, -3, -4, 58, 61, 71, 80, 56, 75, 75, 56, 65, 58, 71, 61, 76, 65, 58, 68, 62, 56, 62, 71, 58, 59, 69, 62, 61, 22, 25, 35, 44, 20, 39, 39, 20, 29, 22, 35, 25, 40, 29, 22, 32, 26, 20, 41, 30, 34, 26, 36, 42, 41, -55, -52, -42, -33, -57, -38, -38, -57, -47, -42, -36, -57, -51, -42, -55, -54, -44, -51, -52, -16, -13, -3, 6, -18, 1, 1, -18, 1, 5, -18, -12, -3, -16, -15, -5, -12, -13, 2, 5, 15, 24, 0, 19, 19, 0, 20, 6, 15, 5, 0, 3, 21, 0, 6, 25, 21, 19, 2, 20, 42, 54, 52, -11, 45, 40, 42, 44, 41, 54, 54, 50, -11, 50, 40, 59, 40, 53, 40, 40, 52, 50, -13, 43, 38, 40, 42, 39, 52, 52, 48, -13, 60, 38, 48, 46, Utf8.REPLACEMENT_BYTE, 38, 56, 45, 46};
    }

    static {
        A05();
        A01 = new AtomicBoolean(false);
    }

    public static int A00(Context r3) {
        return C3369Ih.A0R(r3).A2T(A03(0, 26, 62), HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    public static int A01(Context r3) {
        return C3369Ih.A0R(r3).A2T(A03(95, 25, 79), 30000);
    }

    public static long A02(Context r3) {
        return C3369Ih.A0R(r3).A2U(A03(41, 29, 34), 86400000);
    }

    public static String A04(boolean r2) {
        if (r2 == false) goto L6;
        return A03(198, 22, 95);
    L6:
        return A03(179, 19, 97);
    }

    public static void A06(Context r3) {
        C3369Ih.A0R(r3).A2W(A03(26, 15, 15));
    }

    public static boolean A07(Context r1) {
        if (A01.get() == false) goto L5;
    L6:
        return true;
    L5:
        if (A0E(r1) == true) goto L6;
        return false;
    }

    public static boolean A08(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A03(120, 19, 2), true);
    }

    public static boolean A09(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A03(139, 18, 41), true);
    }

    public static boolean A0A(Context r1) {
        if (A01.get() == false) goto L5;
    L6:
        return true;
    L5:
        if (A0C(r1) == true) goto L6;
        return false;
    }

    public static boolean A0B(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A03(157, 22, 59), false);
    }

    public static boolean A0C(Context r5) {
        if (A0E(r5) == true) goto L5;
        return false;
    L5:
        if (C3369Ih.A0R(r5).A2Z(A03(70, 25, 115), false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean A0D(Context r1) {
        if (A09(r1) == false) goto L5;
    L6:
        return true;
    L5:
        if (A08(r1) == true) goto L6;
        return false;
    }

    public static boolean A0E(Context r5) {
        if (Build.VERSION.SDK_INT >= 21) goto L5;
        return false;
    L5:
        if (C3369Ih.A0R(r5).A2Z(A03(26, 15, 15), false) == true) goto L7;
        return false;
    L7:
        if (A0D(r5) == true) goto L9;
        return false;
    L9:
        if (A0F(r5, A02(r5)) == true) goto L15;
        return true;
    L15:
        return false;
    }

    public static boolean A0F(Context r4, long r5) {
        long lastUpdateTime = System.currentTimeMillis();
        long currentTime = C3369Ih.A0Q(r4);
        if ((lastUpdateTime - currentTime) <= r5) goto L6;
        return true;
    L6:
        return false;
    }
}
