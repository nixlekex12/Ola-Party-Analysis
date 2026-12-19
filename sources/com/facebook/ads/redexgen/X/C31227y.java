package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31227y {
    public static byte[] A03;
    public final String A00;
    public final String A01;
    public final Map<String, String> A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 80);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{-119, -77, -55, -57, -37, -51, -50, -38, -59, -53, -34, -55, -53, -42, -38, -49, -43, -44, 59, 60, 41, 43, 51, 60, 58, 41, 43, 45};
    }

    public C31227y(String r2, Map<String, String> mStaticEnvironmentData) {
        this(r2, mStaticEnvironmentData, false);
    }

    public C31227y(String r4, Map<String, String> r5, boolean r6) {
        this.A01 = r4;
        this.A02 = r5;
        if (r6 == false) goto L7;
        String r0 = A00(1, 1, 50);
    L5:
        this.A00 = r0;
        return;
    L7:
        r0 = A00(0, 1, 9);
        goto L5
    }

    public final Map<String, String> A02() {
        HashMap r3 = new HashMap();
        r3.put(A00(18, 10, 120), this.A01);
        r3.put(A00(2, 16, 22), this.A00);
        Map<String, String> data = this.A02;
        r3.putAll(data);
        return r3;
    }
}
