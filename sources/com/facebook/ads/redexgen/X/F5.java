package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class F5 extends C3818a1 {
    public F5() {
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final int A03(View r2) {
        return r2.getImportantForAccessibility();
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final int A05(View r2) {
        return r2.getMinimumHeight();
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final int A06(View r2) {
        return r2.getMinimumWidth();
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final void A0A(View r1) {
        r1.postInvalidateOnAnimation();
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public void A0C(View r2, int r3) {
        if (r3 != 4) goto L5;
        r3 = 2;
    L5:
        r2.setImportantForAccessibility(r3);
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final void A0D(View r1, Drawable r2) {
        r1.setBackground(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final void A0G(View r1, Runnable r2) {
        r1.postOnAnimation(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final void A0H(View r1, Runnable r2, long r3) {
        r1.postOnAnimationDelayed(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.C3S
    public final boolean A0I(View r2) {
        return r2.hasTransientState();
    }
}
