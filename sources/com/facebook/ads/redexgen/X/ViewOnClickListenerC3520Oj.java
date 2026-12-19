package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3520Oj implements View.OnClickListener {
    public final /* synthetic */ TT A00;

    public ViewOnClickListenerC3520Oj(TT r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r9) {
        if (KL.A02(this) == false) goto L19;
        return;
    L19:
        boolean r4 = true;
        if (TT.A0j(this.A00) == true) goto L11;
        TT.A0u(this.A00, true);     // Catch: Throwable -> L16
        TT r1 = this.A00;     // Catch: Throwable -> L16
        TT.A0b(r1, ((C3293Ff) TT.A09(r1)).A0G().toString());     // Catch: Throwable -> L16
        if (TT.A0A(this.A00).A0H() < 0) goto L11;
        TT.A06(this.A00).postDelayed(TT.A0I(this.A00), TT.A0A(this.A00).A0H());     // Catch: Throwable -> L16
    L11:
        TT r2 = this.A00;     // Catch: Throwable -> L16
        if (TT.A0j(r2) == true) goto L14;
    L13:
        TT.A0c(r2, r4);     // Catch: Throwable -> L16
        return;
    L14:
        r4 = false;
    L16:
        th = move-exception;
        KL.A00(th, this);
    }
}
