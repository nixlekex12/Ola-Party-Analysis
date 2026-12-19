package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OH implements View.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC3652Tl A00;
    public final /* synthetic */ String A01;

    public OH(ViewOnClickListenerC3652Tl r1, String r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A09(this.A01);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
