package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MG implements Animation.AnimationListener {
    public final /* synthetic */ ViewOnClickListenerC3208Bi A00;

    public MG(ViewOnClickListenerC3208Bi r1) {
        this.A00 = r1;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation r5) {
        ViewOnClickListenerC3208Bi.A0A(this.A00);
        if (ViewOnClickListenerC3208Bi.A00(this.A00) <= 0) goto L6;
        ViewOnClickListenerC3208Bi.A03(this.A00).postDelayed(ViewOnClickListenerC3208Bi.A04(this.A00), ViewOnClickListenerC3208Bi.A00(this.A00));
        return;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation r1) {
    }
}
