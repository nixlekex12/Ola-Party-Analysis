package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC31448u {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 51);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-2, -15, -17, -5, -2, -16, -21, -16, -19, 0, -19, -18, -19, -1, -15};
    }

    public static C8w A00(C3779Ym r5) {
        return new YD(r5);
    L4:
        e = move-exception;
        AnonymousClass89 r6 = r5.A07();
        int r4 = C8A.A2K;
        C8B r3 = new C8B(e);
        r6.A9a(A02(0, 15, 89), r4, r3);
        return new YG();
    }

    public static EN A01(C3779Ym r1) {
        return new EN(r1);
    }
}
