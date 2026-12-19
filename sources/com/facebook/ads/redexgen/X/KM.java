package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KM implements InterfaceC3572Qj {
    public TransitionDrawable A00;
    public TransitionDrawable A01;
    public EnumC3571Qi A02;
    public final int A03;
    public final Drawable A04;
    public final Drawable A05;
    public final Handler A06;
    public final View A07;

    public KM(View r6, int r7, Drawable r8, Drawable r9) {
        this.A06 = new Handler();
        this.A02 = EnumC3571Qi.A05;
        this.A03 = r7;
        this.A07 = r6;
        this.A05 = r8;
        this.A04 = r9;
        TransitionDrawable r0 = new TransitionDrawable(new Drawable[]{r8, r9});
        this.A01 = r0;
        r0.setCrossFadeEnabled(true);
        TransitionDrawable r1 = new TransitionDrawable(new Drawable[]{r9, r8});
        this.A00 = r1;
        r1.setCrossFadeEnabled(true);
        AbstractC3447Lo.A0S(r6, this.A01);
    }

    public static /* synthetic */ Drawable A00(KM r0) {
        return r0.A04;
    }

    public static /* synthetic */ Drawable A01(KM r0) {
        return r0.A05;
    }

    public static /* synthetic */ View A02(KM r0) {
        return r0.A07;
    }

    public static /* synthetic */ EnumC3571Qi A03(KM r0, EnumC3571Qi r1) {
        r0.A02 = r1;
        return r1;
    }

    private void A04(boolean r5) {
        this.A06.removeCallbacksAndMessages(null);
        if (r5 == false) goto L6;
        this.A02 = EnumC3571Qi.A06;
        AbstractC3447Lo.A0S(this.A07, this.A00);
        this.A00.startTransition(this.A03);
        this.A06.postDelayed(new KN(this), this.A03);
        return;
    L6:
        AbstractC3447Lo.A0S(this.A07, this.A05);
        this.A02 = EnumC3571Qi.A05;
    }

    private void A05(boolean r5) {
        this.A06.removeCallbacksAndMessages(null);
        if (r5 == false) goto L6;
        this.A02 = EnumC3571Qi.A04;
        AbstractC3447Lo.A0S(this.A07, this.A01);
        this.A01.startTransition(this.A03);
        this.A06.postDelayed(new KO(this), this.A03);
        return;
    L6:
        AbstractC3447Lo.A0S(this.A07, this.A04);
        this.A02 = EnumC3571Qi.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void A3Y(boolean r1, boolean r2) {
        if (r2 == false) goto L5;
        A04(r1);
        return;
    L5:
        A05(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final EnumC3571Qi A82() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3572Qj
    public final void cancel() {
        this.A06.removeCallbacksAndMessages(null);
        this.A01.resetTransition();
        this.A00.resetTransition();
        if (this.A02 != EnumC3571Qi.A04) goto L7;
        EnumC3571Qi r0 = EnumC3571Qi.A05;
    L5:
        this.A02 = r0;
        return;
    L7:
        r0 = EnumC3571Qi.A03;
        goto L5
    }
}
