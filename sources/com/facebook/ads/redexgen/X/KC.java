package com.facebook.ads.redexgen.X;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KC implements InterfaceC3572Qj {
    public static byte[] A06;
    public static String[] A07;
    public ValueAnimator A00;
    public EnumC3571Qi A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 98);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A06 = new byte[]{40, 25, 44, 40, -9, 35, 32, 35, 38};
    }

    static {
        A07 = new String[]{"A7BI5", "gKWOMBrJHuMwvM90e1kQxbLVjOWHbC33", "UYN9ptwwhG6kseDSIUjMW4tKOOJXD2Z7", "Ja75eMPfNEu2gmMNMrA6", "IMMQ3U1D8CAOequczoeO", "aOtgKGua3vuGYyvCOzm8c8DJStBVo0w", "j", "V23k2coZlnHKKs"};
        A05();
    }

    public KC(View r2, int r3, int r4, int r5) {
        this.A01 = EnumC3571Qi.A05;
        this.A02 = r3;
        this.A05 = r2;
        this.A04 = r4;
        this.A03 = r5;
    }

    public static /* synthetic */ int A00(KC r0) {
        return r0.A04;
    }

    public static /* synthetic */ ValueAnimator A01(KC r0) {
        return r0.A00;
    }

    public static /* synthetic */ ValueAnimator A02(KC r0, ValueAnimator r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ EnumC3571Qi A03(KC r0, EnumC3571Qi r1) {
        r0.A01 = r1;
        return r1;
    }

    private void A06(int r5, int r6) {
        if (r5 != this.A04) goto L7;
        EnumC3571Qi r0 = EnumC3571Qi.A04;
    L5:
        this.A01 = r0;
        ObjectAnimator r1 = ObjectAnimator.ofInt((TextView) this.A05, A04(0, 9, 82), new int[]{r5, r6});
        this.A00 = r1;
        r1.setEvaluator(new ArgbEvaluator());
        this.A00.setDuration(this.A02);
        this.A00.addListener(new C3578Qp(this, r5, r6));
        this.A00.start();
        return;
    L7:
        r0 = EnumC3571Qi.A06;
        goto L5
    }

    private void A07(int r5, int r6, boolean r7) {
        if (r7 == false) goto L5;
        A06(r5, r6);
        return;
    L5:
        View r3 = this.A05;
        if (A07[4].length() != 20) goto L8;
        String[] r2 = A07;
        r2[7] = "Y4rCa4lywlEdVv";
        r2[0] = "Hdg5N";
        ((TextView) r3).setTextColor(r6);
        if (r6 != this.A03) goto L13;
        EnumC3571Qi r0 = EnumC3571Qi.A03;
    L12:
        this.A01 = r0;
        return;
    L13:
        r0 = EnumC3571Qi.A05;
        goto L12
    L8:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A08(KC r0, int r1, int r2, boolean r3) {
        r0.A07(r1, r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void A3Y(boolean r3, boolean r4) {
        if (r4 == false) goto L9;
        int endColor = this.A03;
    L4:
        if (r4 == false) goto L8;
        int startColor = this.A04;
    L6:
        A07(endColor, startColor, r3);
        return;
    L8:
        startColor = this.A03;
        goto L6
    L9:
        endColor = this.A04;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final EnumC3571Qi A82() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void cancel() {
        ValueAnimator r0 = this.A00;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
