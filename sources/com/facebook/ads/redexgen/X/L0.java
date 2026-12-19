package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class L0 {
    public static boolean A00;
    public static boolean A01;
    public static byte[] A02;
    public static final Map<String, String> A03 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 25);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A02 = new byte[]{-79, -83, 121, -80, 125, -80, 121, -36, -40, -92, -24, -21, -28, -28, -33, -28, -35, -43, -37, -88, -37, -15, -17, -14, -30};
    }

    static {
        A03();
        A01 = false;
        A00 = false;
        A03 = Collections.synchronizedMap(new HashMap());
    }

    public L0() {
    }

    public static synchronized String A01(String r5) {
        monitor-enter(L0.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (A04() == true) goto L9;
        monitor-exit(L0.class);
        return null;
    L9:
        String r0 = System.getProperty(A00(0, 7, 50) + r5);     // Catch: Throwable -> L12
        monitor-exit(L0.class);
        return r0;
    }

    public static Map<String, String> A02() {
        if (A04() == true) goto L7;
        return Collections.emptyMap();
    L7:
        return A03;
    }

    public static synchronized boolean A04() {
        monitor-enter(L0.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A00 == true) goto L7;
        A01 = A00(21, 4, 100).equals(System.getProperty(A00(7, 14, 93)));     // Catch: Throwable -> L10
        A00 = true;     // Catch: Throwable -> L10
    L7:
        boolean r0 = A01;     // Catch: Throwable -> L10
        monitor-exit(L0.class);
        return r0;
    }

    public static synchronized boolean A05(String r2) {
        monitor-enter(L0.class);
        boolean r0 = !TextUtils.isEmpty(A01(r2));
        monitor-exit(L0.class);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }
}
