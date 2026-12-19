package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ny, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3509Ny implements View.OnClickListener {
    public final /* synthetic */ O1 A00;

    public ViewOnClickListenerC3509Ny(O1 r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r7) {
        if (KL.A02(this) == false) goto L19;
        return;
    L19:
        O1.A01(this.A00).ACB();     // Catch: Throwable -> L16
        if (O1.A00(this.A00) == null) goto L9;
        AbstractC3447Lo.A0L(O1.A00(this.A00));     // Catch: Throwable -> L16
    L9:
        View[] r4 = O1.A06(this.A00);     // Catch: Throwable -> L16
        int r3 = r4.length;     // Catch: Throwable -> L16
        int r1 = 0;
    L10:
        if (r1 >= r3) goto L12;
        AbstractC3447Lo.A0N(r4[r1], 0);     // Catch: Throwable -> L16
        r1 = r1 + 1;     // Catch: Throwable -> L16
        goto L10
    L12:
        AbstractC3447Lo.A0J(this.A00);     // Catch: Throwable -> L16
        if (O1.A02(this.A00) == null) goto L22;
        AbstractC3447Lo.A0N(O1.A02(this.A00), 0);     // Catch: Throwable -> L16
        O1.A02(this.A00).A0b(QM.A02, 14);     // Catch: Throwable -> L16
        return;
    L22:
        return;
    L16:
        th = move-exception;
        KL.A00(th, this);
    }
}
