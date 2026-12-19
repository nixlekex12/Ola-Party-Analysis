package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NG implements View.OnClickListener {
    public final /* synthetic */ NJ A00;

    public NG(NJ r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (NJ.A01(this.A00).canGoForward() == false) goto L15;
        NJ.A01(this.A00).goForward();     // Catch: Throwable -> L10
        return;
    }
}
