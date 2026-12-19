package com.facebook.ads.redexgen.X;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3574Ql implements Animator.AnimatorListener {
    public final /* synthetic */ KI A00;

    public C3574Ql(KI r1) {
        this.A00 = r1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r3) {
        KI.A06(this.A00, false);
        if (KI.A01(this.A00) == null) goto L6;
        KI.A01(this.A00).removeAllListeners();
        KI.A02(this.A00, null);
        return;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        KI.A04(this.A00, EnumC3571Qi.A05);
        AbstractC3447Lo.A0H(KI.A03(this.A00));
        if (KI.A01(this.A00) == null) goto L6;
        KI.A01(this.A00).removeAllListeners();
        KI.A02(this.A00, null);
        return;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r1) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r1) {
    }
}
