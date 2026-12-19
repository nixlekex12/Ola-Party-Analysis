package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.My, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3483My implements View.OnClickListener {
    public final /* synthetic */ C3477Ms A00;
    public final /* synthetic */ U5 A01;

    public ViewOnClickListenerC3483My(U5 r1, C3477Ms r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A01();     // Catch: Throwable -> L8
        this.A01.A0B.ACI(C2U.A03);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
