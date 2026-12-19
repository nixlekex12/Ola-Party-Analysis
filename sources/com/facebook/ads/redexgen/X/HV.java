package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class HV {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{64, 93, 74, 122, 73, 64, 75, 10, 23, 0, 48, 29, 10, 11, 6, 29};
    }

    public static long A00(HU r3) {
        return r3.A5p(A02(0, 7, 70), -1);
    }

    public static Uri A01(HU r4) {
        String r0 = r4.A5r(A02(7, 9, 12), null);
        if (r0 != null) goto L6;
        return null;
    L6:
        return Uri.parse(r0);
    }

    public static void A04(HW r3) {
        r3.A01(A02(7, 9, 12));
    }

    public static void A05(HW r3, long r4) {
        r3.A02(A02(0, 7, 70), r4);
    }

    public static void A06(HW r3, Uri r4) {
        r3.A03(A02(7, 9, 12), r4.toString());
    }
}
