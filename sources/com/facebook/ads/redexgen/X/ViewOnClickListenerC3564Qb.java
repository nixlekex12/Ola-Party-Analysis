package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3564Qb implements View.OnClickListener {
    public final /* synthetic */ C3429Kw A00;

    public ViewOnClickListenerC3564Qb(C3429Kw r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r5) {
        if (KL.A02(this) == false) goto L18;
        return;
    L18:
        C3429Kw.A01(this.A00).A04(J9.A0d, null);     // Catch: Throwable -> L15
        C3429Kw.A00(this.A00).A0E().A3B();     // Catch: Throwable -> L15
        if (C3429Kw.A02(this.A00) != null) goto L10;
        return;
    L10:
        if (C3429Kw.A08(this.A00) == false) goto L13;
        C3429Kw.A02(this.A00).setVolume(1.0f);     // Catch: Throwable -> L15
    L12:
        this.A00.A09();     // Catch: Throwable -> L15
        return;
    L13:
        C3429Kw.A02(this.A00).setVolume(0.0f);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        KL.A00(th, this);
    }
}
