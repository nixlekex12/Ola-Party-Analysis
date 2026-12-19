package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3625Sk extends AnimationAnimationListenerC3446Ln {
    public final /* synthetic */ C3624Sj A00;

    public C3625Sk(C3624Sj r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AnimationAnimationListenerC3446Ln, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation r2) {
        AbstractC3447Lo.A0H(this.A00.A01);
        this.A00.A00.ABu();
    }
}
