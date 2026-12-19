package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3577Qo extends AnimatorListenerAdapter {
    public final /* synthetic */ KF A00;

    public C3577Qo(KF r1) {
        this.A00 = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        if (KF.A06(this.A00) == false) goto L5;
        AbstractC3447Lo.A0L(KF.A00(this.A00));
    L5:
        KF.A00(this.A00).setAlpha(1.0f);
        KF.A03(this.A00, EnumC3571Qi.A03);
        if (KF.A01(this.A00) == null) goto L9;
        KF.A01(this.A00).setListener(null);
        KF.A02(this.A00, null);
        return;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        if (KF.A06(this.A00) == false) goto L5;
        AbstractC3447Lo.A0H(KF.A00(this.A00));
    L5:
        KF.A03(this.A00, EnumC3571Qi.A05);
        if (KF.A01(this.A00) == null) goto L9;
        KF.A01(this.A00).setListener(null);
        KF.A02(this.A00, null);
        return;
    }
}
