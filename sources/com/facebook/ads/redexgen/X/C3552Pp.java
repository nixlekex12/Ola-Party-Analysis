package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3552Pp {
    public static byte[] A03;
    public final int A00;
    public final int A01;
    public final C1G A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 75);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{-27, -29, -12, -26, -27, -16, -10, 12, 10, 27, 13, 18, 23, 13};
    }

    public C3552Pp(int r1, int r2, C1G r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A02 = r3;
    }

    public final int A02() {
        return this.A01;
    }

    public final C1G A03() {
        return this.A02;
    }

    public final Map<String, String> A04() {
        HashMap r4 = new HashMap();
        StringBuilder r3 = new StringBuilder().append(this.A01);
        String r5 = A00(0, 0, 12);
        r4.put(A00(7, 7, 94), r3.append(r5).toString());
        r4.put(A00(0, 7, 55), this.A00 + r5);
        return r4;
    }
}
