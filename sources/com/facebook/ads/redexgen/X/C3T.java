package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C3T {
    public static final C3S A00 = null;

    static {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        A00 = new C0U();
        return;
    L7:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        A00 = new C29330d();
        return;
    L10:
        if (Build.VERSION.SDK_INT < 23) goto L13;
        A00 = new C1E();
        return;
    L13:
        if (Build.VERSION.SDK_INT < 21) goto L16;
        A00 = new C29671m();
        return;
    L16:
        if (Build.VERSION.SDK_INT < 19) goto L19;
        A00 = new C29822b();
        return;
    L19:
        if (Build.VERSION.SDK_INT < 18) goto L22;
        A00 = new C3I();
        return;
    L22:
        if (Build.VERSION.SDK_INT < 17) goto L25;
        A00 = new C30936l();
        return;
    L25:
        if (Build.VERSION.SDK_INT < 16) goto L28;
        A00 = new F5();
        return;
    L28:
        if (Build.VERSION.SDK_INT < 15) goto L30;
        A00 = new C3818a1();
        return;
    L30:
        A00 = new C3S();
    }

    public static int A00(View r1) {
        return A00.A03(r1);
    }

    public static int A01(View r1) {
        return A00.A04(r1);
    }

    public static int A02(View r1) {
        return A00.A05(r1);
    }

    public static int A03(View r1) {
        return A00.A06(r1);
    }

    public static Display A04(View r1) {
        return A00.A07(r1);
    }

    public static C30173k A05(View r1, C30173k r2) {
        return A00.A08(r1, r2);
    }

    public static C30173k A06(View r1, C30173k r2) {
        return A00.A09(r1, r2);
    }

    public static void A07(View r1) {
        A00.A0A(r1);
    }

    public static void A08(View r1) {
        A00.A0B(r1);
    }

    public static void A09(View r1, int r2) {
        A00.A0C(r1, r2);
    }

    public static void A0A(View r1, Drawable r2) {
        A00.A0D(r1, r2);
    }

    public static void A0B(View r1, AnonymousClass37 r2) {
        A00.A0E(r1, r2);
    }

    public static void A0C(View r1, C3D r2) {
        A00.A0F(r1, r2);
    }

    public static void A0D(View r1, Runnable r2) {
        A00.A0G(r1, r2);
    }

    public static void A0E(View r1, Runnable r2, long r3) {
        A00.A0H(r1, r2, r3);
    }

    public static boolean A0F(View r1) {
        return A00.A0K(r1);
    }

    public static boolean A0G(View r1) {
        return A00.A0I(r1);
    }

    public static boolean A0H(View r1) {
        return A00.A0J(r1);
    }
}
