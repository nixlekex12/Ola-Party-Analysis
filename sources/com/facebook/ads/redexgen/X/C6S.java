package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6S {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 33);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{45, 59, 16, 42, 55, 59, 61, 46, 60, 43, 39, 37, 102, 46, 41, 43, 45, 42, 39, 39, 35, 102, 41, 44, 59, 102, 33, 38, 60, 45, 58, 38, 41, 36, 102, 42, 60, 45, 48, 60, 58, 41, 59};
    }

    public C6S() {
    }

    public static SharedPreferences A00(C31087f r3) {
        return r3.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(9, 34, LocationRequest.PRIORITY_NO_POWER), r3), 0);
    }

    public final String A03(C31087f r5) {
        return A00(r5).getString(A01(0, 9, 110), null);
    }

    public final void A04(C31087f r5, String r6) {
        SharedPreferences btSP = A00(r5);
        btSP.edit().putString(A01(0, 9, 110), r6).apply();
    }
}
