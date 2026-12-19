package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3580Qr implements Animator.AnimatorListener {
    public final /* synthetic */ KA A00;

    public C3580Qr(KA r1) {
        this.A00 = r1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        KA.A07(this.A00, false);
        KA.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        KA.A03(this.A00, EnumC3571Qi.A05);
        AbstractC3447Lo.A0H(KA.A02(this.A00));
        KA.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r1) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r1) {
    }
}
