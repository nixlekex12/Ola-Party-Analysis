package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KA implements InterfaceC3572Qj {
    public static String[] A06;
    public ValueAnimator A00;
    public EnumC3571Qi A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    static {
        A06 = new String[]{"Zp1jBMTXyTngXAjRlLP1q6RZbaUI", "nHljDkT3i8Wirocu51jroGsoJHOhv1cR", "sP6X6aS", "KZL6M4", "KoOjzqZIxieUbLbPf8D", "B1jmqrSafv9jI6Lw73IRSYcL6IlnF6YH", "FLN3m70EKIfdw8", "ppmNyXlbfQKy53gkSU0tUatt7Y3PBdXb"};
    }

    public KA(View r2, int r3, int r4, int r5) {
        this.A01 = EnumC3571Qi.A05;
        this.A05 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A03 = r5;
    }

    private ValueAnimator A00(View r4, int r5, int r6) {
        ValueAnimator r2 = ValueAnimator.ofInt(new int[]{r5, r6});
        r2.setDuration(this.A02);
        r2.addUpdateListener(new C3581Qs(this, r4));
        return r2;
    }

    public static /* synthetic */ ValueAnimator A01(KA r0, ValueAnimator r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ View A02(KA r0) {
        return r0.A05;
    }

    public static /* synthetic */ EnumC3571Qi A03(KA r0, EnumC3571Qi r1) {
        r0.A01 = r1;
        return r1;
    }

    private void A04() {
        ValueAnimator r0 = this.A00;
        if (r0 == null) goto L10;
        r0.removeAllListeners();
        if (A06[1].charAt(28) != 'v') goto L7;
        String[] r2 = A06;
        r2[7] = "75AaLozsvbqC7RPKNa9MBDOQqsQ1eQ5U";
        r2[5] = "oWQ9IgFva7oIaP1s8z2NxAvwjcynmKEe";
        this.A00 = null;
        return;
    L7:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A05(KA r0) {
        r0.A04();
    }

    public static /* synthetic */ void A06(KA r0, boolean r1) {
        r0.A08(r1);
    }

    public static /* synthetic */ void A07(KA r0, boolean r1) {
        r0.A09(r1);
    }

    private void A08(boolean r4) {
        if (r4 == false) goto L5;
        this.A01 = EnumC3571Qi.A06;
        ValueAnimator r1 = A00(this.A05, this.A03, this.A04);
        this.A00 = r1;
        r1.addListener(new C3580Qr(this));
        this.A00.start();
        return;
    L5:
        this.A05.setTranslationY(this.A04);
        AbstractC3447Lo.A0H(this.A05);
        this.A01 = EnumC3571Qi.A05;
    }

    private void A09(boolean r5) {
        AbstractC3447Lo.A0L(this.A05);
        if (r5 == false) goto L6;
        this.A01 = EnumC3571Qi.A04;
        ValueAnimator r1 = A00(this.A05, this.A04, this.A03);
        this.A00 = r1;
        r1.addListener(new C3579Qq(this));
        this.A00.start();
        return;
    L6:
        View r3 = this.A05;
        if (A06[1].charAt(28) != 'v') goto L9;
        A06[4] = "CRQ3If4kF9c";
        r3.setTranslationY(this.A03);
        this.A01 = EnumC3571Qi.A03;
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void A3Y(boolean r1, boolean r2) {
        if (r2 == false) goto L5;
        A08(r1);
        return;
    L5:
        A09(r1);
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
