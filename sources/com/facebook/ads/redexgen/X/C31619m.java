package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31619m {
    public static String A00;
    public static byte[] A01;
    public static final HashSet<String> A02 = null;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 50);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{-15, -7, -7, -15, -72, -17, 2, -7, -72, -19, -7, -4, -17};
    }

    static {
        A02();
        A02 = new HashSet();
        A00 = A01(0, 13, 88);
    }

    public C31619m() {
    }

    public static synchronized String A00() {
        monitor-enter(C31619m.class);
        String r0 = A00;     // Catch: Throwable -> L7
        monitor-exit(C31619m.class);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }
}
