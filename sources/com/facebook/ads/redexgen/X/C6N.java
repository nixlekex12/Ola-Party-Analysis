package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6N {
    public static C6O A00;
    public static boolean A01;
    public static byte[] A02;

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

    public static void A02() {
        A02 = new byte[]{-24, -21, -12, -23, -18, -13, -25, -8, -15};
    }

    static {
        A02();
        A01 = false;
        A00 = null;
    }

    public C6N() {
    }

    public static void A01() {
        monitor-enter(C6N.class);
    L14:
        e = move-exception;
        throw e;
    L5:
        if (A00 != null) goto L8;
        monitor-exit(C6N.class);     // Catch: Throwable -> L14
        return;
    L8:
        monitor-exit(C6N.class);     // Catch: Throwable -> L14
        C8B r4 = new C8B(A00.AFE());
        r4.A05(1);
        C3779Ym r0 = AbstractC31077e.A00();
        if (r0 == null) goto L12;
        r0.A07().A9a(A00(0, 9, 109), 3401, r4);
    L12:
        A00.reset();
    }

    public static void A03(final long r3) {
        if (r3 <= 0) goto L6;
        A00 = new C3789Yw();
        new C6P(r3);
        return;
    }
}
