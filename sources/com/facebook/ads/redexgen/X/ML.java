package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.internal.view.FullScreenAdToolbar;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ML implements View.OnClickListener {
    public final /* synthetic */ FullScreenAdToolbar A00;

    public ML(FullScreenAdToolbar r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r3) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
    L12:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (FullScreenAdToolbar.A00(this.A00) != null) goto L9;
        return;
    L9:
        if (FullScreenAdToolbar.A01(this.A00).A04() == false) goto L18;
        FullScreenAdToolbar.A00(this.A00).AB6();     // Catch: Throwable -> L12
        return;
    }
}
