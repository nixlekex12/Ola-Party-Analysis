package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C5U implements View.OnLongClickListener {
    public final /* synthetic */ C5V A00;

    public C5U(C5V r1) {
        this.A00 = r1;
    }

    public /* synthetic */ C5U(C5V r1, C5R r2) {
        this(r1);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View r6) {
        if (C5V.A03(this.A00) != null) goto L5;
    L7:
        return true;
    L5:
        if (C5V.A01(this.A00) == null) goto L7;
        C5V.A03(this.A00).setBounds(0, 0, C5V.A01(this.A00).getWidth(), C5V.A01(this.A00).getHeight());
        C5V.A03(this.A00).A0D(!C5V.A03(this.A00).A0E());
        goto L7
    }
}
