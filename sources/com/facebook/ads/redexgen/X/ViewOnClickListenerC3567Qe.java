package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3567Qe implements View.OnClickListener {
    public final /* synthetic */ C7C A00;

    public ViewOnClickListenerC3567Qe(C7C r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r5) {
        if (KL.A02(this) == false) goto L21;
        return;
    L21:
    L18:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (C7C.A02(this.A00) != null) goto L10;
        return;
    L10:
        if (C7C.A01(this.A00) == null) goto L12;
        C7C.A01(this.A00).A04(J9.A0p, null);     // Catch: Throwable -> L18
    L12:
        C7C.A00(this.A00).A0E().A35();     // Catch: Throwable -> L18
        switch(C3568Qf.A00[C7C.A03(this.A00).getState().ordinal()]) {
            case 1: goto L16;
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L15;
            default: goto L22;
        };     // Catch: Throwable -> L18
    L15:
        C7C.A05(this.A00).A0e(true, 8);     // Catch: Throwable -> L18
        return;
    L16:
        C7C.A04(this.A00).A0b(QM.A04, 12);     // Catch: Throwable -> L18
        return;
    }
}
