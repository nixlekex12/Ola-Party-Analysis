package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class QX extends AnimatorListenerAdapter {
    public final /* synthetic */ C7T A00;

    public QX(C7T r1) {
        this.A00 = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r5) {
        L7.A00(this.A00.A00).postDelayed(new LK(this), 2000);
    }
}
