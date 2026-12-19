package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3515Oe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ TT A00;

    public C3515Oe(TT r1) {
        this.A00 = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator r4) {
        Integer r2 = (Integer) r4.getAnimatedValue();
        ViewGroup.LayoutParams r1 = TT.A07(this.A00).getLayoutParams();
        r1.height = r2.intValue();
        TT.A07(this.A00).requestLayout();
    }
}
