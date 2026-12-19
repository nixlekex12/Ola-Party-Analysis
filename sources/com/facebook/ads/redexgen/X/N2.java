package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N2 implements View.OnClickListener {
    public final /* synthetic */ C2W A00;
    public final /* synthetic */ C3477Ms A01;
    public final /* synthetic */ U5 A02;

    public N2(U5 r1, C3477Ms r2, C2W r3) {
        this.A02 = r1;
        this.A01 = r2;
        this.A00 = r3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r4) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.A01();     // Catch: Throwable -> L8
        this.A02.A0B.ACS(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
