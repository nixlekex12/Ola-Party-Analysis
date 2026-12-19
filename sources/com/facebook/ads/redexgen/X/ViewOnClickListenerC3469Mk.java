package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3469Mk implements View.OnClickListener {
    public final /* synthetic */ C3472Mn A00;

    public ViewOnClickListenerC3469Mk(C3472Mn r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L14;
        return;
    L14:
    L11:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (C3472Mn.A03(this.A00) == false) goto L9;
        C3472Mn.A02(this.A00).A4L();     // Catch: Throwable -> L11
        return;
    L9:
        C3472Mn.A02(this.A00).A4M();     // Catch: Throwable -> L11
    }
}
