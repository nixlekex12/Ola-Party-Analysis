package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VZ extends AbstractC3962cY implements View.OnAttachStateChangeListener {
    public final View A00;

    public VZ(View r2) {
        this.A00 = r2;
        r2.addOnAttachStateChangeListener(this);
        if (A04() == false) goto L6;
        A00();
        return;
    }

    public final void A03() {
        A00();
    }

    public final boolean A04() {
        return C3T.A0H(this.A00);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r1) {
        A00();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r1) {
        A01();
    }
}
