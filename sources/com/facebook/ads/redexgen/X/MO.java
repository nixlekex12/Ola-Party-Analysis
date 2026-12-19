package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MO implements Animation.AnimationListener {
    public final /* synthetic */ C5V A00;
    public final /* synthetic */ UL A01;
    public final /* synthetic */ UL A02;

    public MO(UL r1, UL r2, C5V r3) {
        this.A01 = r1;
        this.A02 = r2;
        this.A00 = r3;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation r5) {
        UL.A0Q(this.A01, false);
        AbstractC3447Lo.A0H(this.A02);
        new Handler().postDelayed(new UO(this), 200);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation r1) {
    }
}
