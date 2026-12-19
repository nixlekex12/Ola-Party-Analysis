package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3493Ni {
    public static byte[] A01;
    public static String[] A02;
    public final Map<String, String> A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 113);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {71, 90, 86, 80, 67, 125, 74, 75, 76, 86, 81, 5, 30, 4, 18, 25};
        String[] r2 = A02;
        String r1 = r2[6];
        String r4 = r2[1];
        if (r1.charAt(15) == r4.charAt(15)) goto L7;
        A02[3] = "rnLFNN7HWa";
        A01 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"CvydOG1rdpeZVjh1I2HxFGGpkCBtP1uR", "LPAb8wO4e9Bm4297vBHQiNlf50jewka4", "p6i6iSivtdsam", "kr1L5mV", "OjxdnAkOIagRjcigNYlctVvlDEXS237l", "CTcf", "XEPmNqkHOtxVdZCukAC2cQoZWEBCmlPv", "qw43eBE0dfm3vpW8jqKcT1ME9HQ7Rm2E"};
        A01();
    }

    public C3493Ni() {
        this.A00 = new HashMap();
    }

    public C3493Ni(Map<String, String> extraData) {
        this.A00 = extraData;
    }

    public final C3493Ni A02(C3439Lg r6) {
        if (r6 == null) goto L4;
        Map<String, String> r4 = this.A00;
        String r3 = LJ.A01(r6.A04());
        r4.put(A00(11, 5, 0), r3);
    L4:
        return this;
    }

    public final C3493Ni A03(RE r3) {
        if (r3 == null) goto L4;
        this.A00.putAll(r3.A0S());
    L4:
        return this;
    }

    public final C3493Ni A04(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L5;
        this.A00.put(A00(0, 11, 83), r5);
    L5:
        return this;
    }

    public final Map<String, String> A05() {
        return this.A00;
    }
}
