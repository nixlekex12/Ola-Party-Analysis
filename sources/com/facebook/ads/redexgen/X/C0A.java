package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0A {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{71};
    }

    public C0A() {
    }

    private String A01(String r4) {
        int r2 = r4.lastIndexOf(46);
        int slashIndex = r4.lastIndexOf(47);
        if (r2 == (-1)) goto L10;
        if (r2 <= slashIndex) goto L10;
        int dotIndex = r2 + 2;
        int slashIndex2 = dotIndex + 4;
        int dotIndex2 = r4.length();
        if (slashIndex2 <= dotIndex2) goto L10;
        int slashIndex3 = r2 + 1;
        int dotIndex3 = r4.length();
        return r4.substring(slashIndex3, dotIndex3);
    L10:
        return A00(0, 0, 13);
    }

    public final String A03(String r6) {
        String r4 = A01(r6);
        String name = C0I.A02(r6);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return name;
    L5:
        StringBuilder r3 = new StringBuilder().append(name);
        String extension = A00(0, 1, 41);
        return r3.append(extension).append(r4).toString();
    }
}
