package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3538Pb implements View.OnClickListener {
    public final /* synthetic */ C3638Sx A00;

    public ViewOnClickListenerC3538Pb(C3638Sx r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r9) {
        if (KL.A02(this) == false) goto L19;
        return;
    L19:
        boolean r4 = true;
        if (C3638Sx.A0n(this.A00) == true) goto L11;
        C3638Sx.A0y(this.A00, true);     // Catch: Throwable -> L16
        C3638Sx r1 = this.A00;     // Catch: Throwable -> L16
        C3638Sx.A0d(r1, ((C3293Ff) C3638Sx.A0D(r1)).A0G().toString());     // Catch: Throwable -> L16
        if (this.A00.A05.A0H() < 0) goto L11;
        C3638Sx.A0B(this.A00).postDelayed(C3638Sx.A0L(this.A00), this.A00.A05.A0H());     // Catch: Throwable -> L16
    L11:
        C3638Sx r2 = this.A00;     // Catch: Throwable -> L16
        if (C3638Sx.A0n(r2) == true) goto L14;
    L13:
        C3638Sx.A0f(r2, r4);     // Catch: Throwable -> L16
        return;
    L14:
        r4 = false;
    L16:
        th = move-exception;
        KL.A00(th, this);
    }
}
