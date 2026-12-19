package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3516Of extends AnimatorListenerAdapter {
    public final /* synthetic */ TT A00;
    public final /* synthetic */ boolean A01;

    public C3516Of(TT r1, boolean r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        super.onAnimationEnd(r3);
        TT.A0G(this.A00).setTranslationY(0.0f);
        TT.A0Z(this.A00);
        if (this.A01 == true) goto L8;
        if (TT.A0E(this.A00) == null) goto L8;
        TT.A0E(this.A00).destroy();
    L8:
        if (TT.A0H(this.A00) == null) goto L15;
        KP r1 = TT.A0H(this.A00);
        if (this.A01 == false) goto L14;
        int r0 = 8;
    L12:
        r1.setVisibility(r0);
        return;
    L14:
        r0 = 0;
        goto L12
    }
}
