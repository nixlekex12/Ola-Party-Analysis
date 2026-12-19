package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YV implements RI {
    public static byte[] A01;
    public final C3779Ym A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 127);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-2, -45, -20, -24, -45, -10, 21, 21, 18, -45, -8, 21, 27, 26, 15, 20, 13, -45, -6, 21, 17, 11, 20, 102, 100, 86, 99, 30, 82, 88, 86, 95, 101};
    }

    public YV(C3779Ym r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RI
    public final Map<String, String> A5o(boolean r6) {
        HashMap r4 = new HashMap();
        if (C6E.A00().A04() == true) goto L5;
        String r3 = C31358l.A00().A01(this.A00, true).A03();
        r4.put(A00(0, 23, 39), r3);
    L5:
        String r5 = AbstractC31388o.A06(new C8K(this.A00), this.A00, r6);
        r4.put(A00(23, 10, 114), r5);
        return r4;
    }
}
