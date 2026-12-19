package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3578Qp implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ KC A02;

    public C3578Qp(KC r1, int r2, int r3) {
        this.A02 = r1;
        this.A01 = r2;
        this.A00 = r3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r5) {
        KC.A08(this.A02, this.A00, this.A01, false);
        if (KC.A01(this.A02) == null) goto L6;
        KC.A01(this.A02).removeAllListeners();
        KC.A02(this.A02, null);
        return;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r4) {
        KC r2 = this.A02;
        if (this.A01 != KC.A00(r2)) goto L9;
        EnumC3571Qi r0 = EnumC3571Qi.A03;
    L5:
        KC.A03(r2, r0);
        if (KC.A01(this.A02) == null) goto L10;
        KC.A01(this.A02).removeAllListeners();
        KC.A02(this.A02, null);
        return;
    L10:
        return;
    L9:
        r0 = EnumC3571Qi.A05;
        goto L5
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r1) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r1) {
    }
}
