package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3461Mc implements View.OnClickListener {
    public final /* synthetic */ UA A00;

    public ViewOnClickListenerC3461Mc(UA r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        UA.A01(this.A00).ABX();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
