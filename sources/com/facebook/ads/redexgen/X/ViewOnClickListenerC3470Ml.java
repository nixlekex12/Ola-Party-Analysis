package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ml, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3470Ml implements View.OnClickListener {
    public final /* synthetic */ C3472Mn A00;

    public ViewOnClickListenerC3470Ml(C3472Mn r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3472Mn.A02(this.A00).A9N();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
