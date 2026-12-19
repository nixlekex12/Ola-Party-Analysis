package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class JB implements View.OnAttachStateChangeListener {
    public final /* synthetic */ J9 A00;
    public final /* synthetic */ JA A01;

    public JB(JA r1, J9 r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r4) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r1) {
    }
}
