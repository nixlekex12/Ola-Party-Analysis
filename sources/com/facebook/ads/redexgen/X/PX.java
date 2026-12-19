package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PX implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C3638Sx A00;

    public PX(C3638Sx r1) {
        this.A00 = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator r4) {
        Integer r2 = (Integer) r4.getAnimatedValue();
        ViewGroup.LayoutParams r1 = C3638Sx.A0K(this.A00).getLayoutParams();
        r1.height = r2.intValue();
        C3638Sx.A0K(this.A00).requestLayout();
    }
}
