package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class OI {
    public static float A00(C1G r2) {
        int height = r2.A0D().A01();
        int width = r2.A0D().A00();
        if (width > 0) goto L5;
        return -1.0f;
    L5:
        return height / width;
    }

    public static int A01(double r3) {
        int availableWidth = (int) (((double) (LC.A00().widthPixels - (OL.A07 * 2))) / r3);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = AbstractC3447Lo.A01(16);
        int ctaTextHeight = AbstractC3506Nv.A0A;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = OL.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing;
        int ctaMargin3 = ctaMargin2 + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = LC.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin3;
    }

    public static OH A03(ViewOnClickListenerC3652Tl r1, String r2) {
        return new OH(r1, r2);
    }

    public static boolean A04(double r3) {
        if (r3 >= 0.9d) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A05(double r2, int r4) {
        if (A02(r4) >= A01(r2)) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A06(int r1, int r2, double r3) {
        if (r1 != 2) goto L5;
    L6:
        return true;
    L5:
        if (A05(r3, r2) == true) goto L6;
        return false;
    }
}
