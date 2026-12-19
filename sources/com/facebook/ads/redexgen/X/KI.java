package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KI implements InterfaceC3572Qj {
    public int A00;
    public ValueAnimator A01;
    public EnumC3571Qi A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public KI(View r2, int r3, int r4, int r5) {
        this.A02 = EnumC3571Qi.A05;
        this.A05 = r2;
        this.A03 = r3;
        this.A00 = r4;
        this.A04 = r5;
    }

    private ValueAnimator A00(int r4, int r5, View r6) {
        ValueAnimator r2 = ValueAnimator.ofInt(new int[]{r4, r5});
        r2.setDuration(this.A03);
        r2.addUpdateListener(new C3575Qm(this, r6));
        return r2;
    }

    public static /* synthetic */ ValueAnimator A01(KI r0) {
        return r0.A01;
    }

    public static /* synthetic */ ValueAnimator A02(KI r0, ValueAnimator r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ View A03(KI r0) {
        return r0.A05;
    }

    public static /* synthetic */ EnumC3571Qi A04(KI r0, EnumC3571Qi r1) {
        r0.A02 = r1;
        return r1;
    }

    public static /* synthetic */ void A05(KI r0, boolean r1) {
        r0.A07(r1);
    }

    public static /* synthetic */ void A06(KI r0, boolean r1) {
        r0.A08(r1);
    }

    private void A07(boolean r4) {
        if (r4 == false) goto L5;
        this.A02 = EnumC3571Qi.A06;
        ValueAnimator r1 = A00(this.A00, this.A04, this.A05);
        this.A01 = r1;
        r1.addListener(new C3574Ql(this));
        this.A01.start();
        return;
    L5:
        ViewGroup.LayoutParams r2 = this.A05.getLayoutParams();
        r2.height = this.A04;
        this.A05.setLayoutParams(r2);
        AbstractC3447Lo.A0H(this.A05);
        this.A02 = EnumC3571Qi.A05;
    }

    private void A08(boolean r4) {
        AbstractC3447Lo.A0L(this.A05);
        if (r4 == false) goto L6;
        this.A02 = EnumC3571Qi.A04;
        ValueAnimator r1 = A00(this.A04, this.A00, this.A05);
        this.A01 = r1;
        r1.addListener(new C3573Qk(this));
        this.A01.start();
        return;
    L6:
        ViewGroup.LayoutParams r2 = this.A05.getLayoutParams();
        r2.height = this.A00;
        this.A05.setLayoutParams(r2);
        this.A02 = EnumC3571Qi.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void A3Y(boolean r1, boolean r2) {
        if (r2 == false) goto L5;
        A07(r1);
        return;
    L5:
        A08(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final EnumC3571Qi A82() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void cancel() {
        ValueAnimator r0 = this.A01;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
