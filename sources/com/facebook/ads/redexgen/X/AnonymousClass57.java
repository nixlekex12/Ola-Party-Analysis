package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.57, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass57 {
    public static String[] A00;

    static {
        A00 = new String[]{"UqypfisWbLbbWLDfIVvpiaUsz0iS", "wEiCJDeLGzLJebV", "cX", "dRMEhdR7kDOm9Ob", "SmhGT229bW5LAFpAZzaxeRYqKvMDeGhX", "QcSoUKFtoryhyFMFYIfDI81ChPsDlMu7", "SBvSWfqovIH0ljTVzoffsyrdWCNw", "n"};
    }

    public static int A00(AnonymousClass53 r4, C4Y r5, View r6, View r7, AbstractC30464o r8, boolean r9) {
        if (r8.A0W() != 0) goto L5;
        return 0;
    L5:
        if (r4.A03() == 0) goto L19;
        if (r6 == null) goto L20;
        if (r7 == null) goto L21;
        if (r9 == false) goto L12;
        int r3 = r5.A0C(r7);
        int r10 = r5.A0F(r6);
        String[] r2 = A00;
        String r1 = r2[4];
        String r11 = r2[5];
        if (r1.charAt(28) == r11.charAt(28)) goto L18;
        String[] r12 = A00;
        r12[3] = "xd2oZUwi45Npmqe";
        r12[1] = "1k2xoHfklbXXQiR";
        int extend = r5.A0B();
        return Math.min(extend, r3 - r10);
    L18:
        throw new RuntimeException();
    L12:
        return Math.abs(r8.A0p(r6) - r8.A0p(r7)) + 1;
    L21:
        return 0;
    L20:
        return 0;
    L19:
        return 0;
    }

    public static int A01(AnonymousClass53 r3, C4Y r4, View r5, View r6, AbstractC30464o r7, boolean r8) {
        if (r7.A0W() != 0) goto L5;
        return 0;
    L5:
        if (r3.A03() == 0) goto L15;
        if (r5 == null) goto L16;
        if (r6 == null) goto L17;
        if (r8 == false) goto L12;
        int r2 = r4.A0C(r6) - r4.A0F(r5);
        int r1 = r7.A0p(r5);
        int laidOutArea = r7.A0p(r6);
        float r9 = r2 / (Math.abs(r1 - laidOutArea) + 1);
        int laidOutArea2 = r3.A03();
        return (int) (r9 * laidOutArea2);
    L12:
        return r3.A03();
    L17:
        return 0;
    L16:
        return 0;
    L15:
        return 0;
    }

    public static int A02(AnonymousClass53 r5, C4Y r6, View r7, View r8, AbstractC30464o r9, boolean r10, boolean r11) {
        if (r9.A0W() == 0) goto L12;
        int r4 = r5.A03();
        String[] r2 = A00;
        if (r2[3].length() != r2[1].length()) goto L7;
        String[] r3 = A00;
        r3[6] = "xSzU3PMpL9LC7k2G9V08vNIV3nIP";
        r3[0] = "UsrmTbcEPDcBULmsiiLKltF5MwgK";
        if (r4 == 0) goto L12;
        if (r7 == null) goto L12;
        if (r8 == null) goto L12;
        int maxPosition = Math.min(r9.A0p(r7), r9.A0p(r8));
        int r1 = r9.A0p(r7);
        int minPosition = r9.A0p(r8);
        int r12 = Math.max(r1, minPosition);
        if (r11 == false) goto L18;
        int minPosition2 = r5.A03();
        int laidOutArea = Math.max(0, (minPosition2 - r12) - 1);
    L16:
        if (r10 == true) goto L19;
        return laidOutArea;
    L19:
        int itemsBefore = r6.A0C(r8);
        int minPosition3 = r6.A0F(r7);
        int maxPosition2 = Math.abs(itemsBefore - minPosition3);
        int itemsBefore2 = r9.A0p(r7);
        int minPosition4 = r9.A0p(r8);
        float r13 = laidOutArea * (maxPosition2 / (Math.abs(itemsBefore2 - minPosition4) + 1));
        int itemsBefore3 = r6.A0A();
        int minPosition5 = r6.A0F(r7);
        return Math.round(r13 + (itemsBefore3 - minPosition5));
    L18:
        laidOutArea = Math.max(0, maxPosition);
        goto L16
    L7:
        throw new RuntimeException();
    L12:
        return 0;
    }
}
