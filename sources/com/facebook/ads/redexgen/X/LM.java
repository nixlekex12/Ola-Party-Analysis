package com.facebook.ads.redexgen.X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LM {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{38, 42, 40, 107, 35, 36, 38, 32, 39, 42, 42, 46, 107, 46, 36, 49, 36, 43, 36};
    }

    public static PackageInfo A00(C31087f r3) {
        return A01(r3, A02(0, 19, 59));
    }

    public static PackageInfo A01(C31087f r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        PackageManager r1 = r3.getPackageManager();
        if (r1 != null) goto L13;
        return null;
    L13:
        return r1.getPackageInfo(r4, 1);
    L12:
        return null;
    L11:
        return null;
    }

    public static boolean A04(C31087f r0, String r1) {
        PackageInfo packageInfo = A01(r0, r1);
        if (packageInfo == null) goto L6;
        return true;
    L6:
        return false;
    }
}
