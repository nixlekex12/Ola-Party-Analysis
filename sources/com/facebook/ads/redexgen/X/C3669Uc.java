package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3669Uc extends AnimationAnimationListenerC3446Ln {
    public final /* synthetic */ View A00;
    public final /* synthetic */ ScaleAnimation A01;

    public C3669Uc(View r1, ScaleAnimation r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.AnimationAnimationListenerC3446Ln, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation r3) {
        this.A00.startAnimation(this.A01);
    }
}
