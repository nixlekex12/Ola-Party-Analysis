package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N0 implements View.OnClickListener {
    public final /* synthetic */ C3477Ms A00;
    public final /* synthetic */ U5 A01;

    public N0(U5 r1, C3477Ms r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A01();     // Catch: Throwable -> L8
        this.A01.A0B.A9O();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
