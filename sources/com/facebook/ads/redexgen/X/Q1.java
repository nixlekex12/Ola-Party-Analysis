package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Q1 {
    public static byte[] A09;
    public static String[] A0A;
    public String A00;
    public String A01;
    public final C31087f A02;
    public final J2 A03;
    public final JA A04;
    public final Q0 A05;
    public final String A06;
    public final Map<String, String> A07;
    public final boolean A08;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 9);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A09 = new byte[]{-110, -91, -92, -92, -97, -98, -113, -109, -100, -103, -109, -101, -128, -109, -110, -110, -115, -116, 125, -116, 127, -117, -125, -112, -103, -113, -118, -114, -116, -99, -113, -118, -98, -109, -102, -94, -118, -96, -101, -59, -42, -59, -50, -44, -65, -59, -40, -44, -46, -63, 123, -116, 123, -124, -118, 117, -118, -113, -122, 123, -46, -52, -40, -48, -54, -41, -38, -52, -49, -110, -117, -100, -117, -110, -123, -119, -107, -109, -106, -110, -117, -102, -117, -122, 127, -112, 127, -122, 121, -120, 123, -121, 127, -40, -63};
    }

    static {
        A0A = new String[]{"wShQC8dEdCdDsonD9ckCi5w9U", "b5c2oWnzHv5UWiyt71KIAMilmtcSqC1N", "4oZvc6d7ZwR5AqDgCDxuZ3", "CpRmP5RSNkzg3ZlMUDzKwsVogZKCCIfv", "sNKw3geGf4TvnRH7EsTwjKTQ1PVdzKbr", "vkOXVJfFXuiRjckYDq31YMz3bRLaI4ty", "WCP05eFM3owSSVORqqhL5dWCzqIHotme", "3PgjMBtjqMKuKf4b6dM3cFumw"};
        A04();
    }

    public Q1(C31087f r2, Q0 r3, J2 r4, Map<String, String> metricsData, String r6) {
        this.A02 = r2;
        this.A05 = r3;
        this.A03 = r4;
        this.A07 = metricsData;
        this.A06 = r6;
        this.A04 = new JA(r6, r4);
        this.A08 = C3369Ih.A1m(r3.getContext());
    }

    private void A01() {
        HashMap r4 = new HashMap();
        r4.put(A00(50, 10, 13), A00(60, 9, 98));
        A07(r4);
    }

    private void A02() {
        this.A04.A04(J9.A0Z, null);
    }

    private void A03() {
        HashMap r4 = new HashMap();
        r4.put(A00(50, 10, 13), A00(23, 16, 34));
        A07(r4);
    }

    private void A05(String r7) {
        HashMap r5 = new HashMap();
        r5.put(A00(83, 10, 17), String.valueOf(r7));
        HashMap r4 = new HashMap();
        r4.put(A00(50, 10, 13), A00(69, 14, 29));
        r4.put(A00(39, 11, 87), LJ.A01(r5));
        A07(r4);
    }

    private void A06(String r7, float r8, float r9) {
        HashMap r5 = new HashMap();
        r5.put(A00(12, 11, 21), r7);
        r5.put(A00(93, 1, 87), String.valueOf(r8));
        r5.put(A00(94, 1, 63), String.valueOf(r9));
        HashMap r4 = new HashMap();
        r4.put(A00(50, 10, 13), A00(0, 12, 39));
        r4.put(A00(39, 11, 87), LJ.A01(r5));
        A07(r4);
    }

    private void A07(Map<String, String> data) {
        if (TextUtils.isEmpty(this.A06) == false) goto L5;
        return;
    L5:
        data.putAll(this.A07);
        data.putAll(Q2.A01(this.A02, this.A00, this.A01));
        this.A03.A9w(this.A06, data);
        if (A0A[2].length() != 22) goto L8;
        String[] r2 = A0A;
        r2[0] = "HxovkwELrWr5bBRZF5CQfpfOo";
        r2[7] = "TU6dTWUJiKZlmHYRZZZtjyCrH";
        return;
    L8:
        throw new RuntimeException();
    }

    @JavascriptInterface
    public void initializeLogging(String r2, String r3) {
        if (this.A08 == true) goto L5;
        return;
    L5:
        this.A00 = r2;
        this.A01 = r3;
    }

    @JavascriptInterface
    public void logButtonClick(String r2, float r3, float r4) {
        if (this.A08 == true) goto L5;
        return;
    L5:
        A06(r2, r3, r4);
    }

    @JavascriptInterface
    public void logEndCardShowUp() {
        if (this.A08 == true) goto L5;
        return;
    L5:
        A03();
    }

    @JavascriptInterface
    public void logGameLoad() {
        if (this.A08 == true) goto L5;
        return;
    L5:
        A01();
    }

    @JavascriptInterface
    public void logLevelComplete(String r2) {
        if (this.A08 == true) goto L5;
        return;
    L5:
        A05(r2);
    }

    @JavascriptInterface
    public void onCTAClick() {
        A02();
        this.A05.A0A();
    }
}
