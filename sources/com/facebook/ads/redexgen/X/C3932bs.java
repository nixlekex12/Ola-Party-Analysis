package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3932bs {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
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

    public static void A01() {
        A00 = new byte[]{0, 4, 9, 1, -2, 3, -61, -1, 11, 2, -61, -5, 10, 3, -8, 9, -2, 4, 3, 8, -61};
    }

    public C3932bs() {
    }

    public final String A02(GL r5) {
        String r3 = r5.getClass().getGenericInterfaces()[0].toString();
        String r1 = A00(0, 21, 47);
        if (r3.startsWith(r1) == true) goto L5;
        return r3;
    L5:
        return r3.substring(r1.length());
    }

    public final String A03(AbstractC30956o r2) {
        return A02(r2);
    }
}
