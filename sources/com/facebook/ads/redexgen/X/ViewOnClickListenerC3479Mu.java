package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3479Mu implements View.OnClickListener {
    public final /* synthetic */ U6 A00;

    public ViewOnClickListenerC3479Mu(U6 r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A0B.ACI(C2U.A03);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
