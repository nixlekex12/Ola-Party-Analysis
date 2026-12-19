package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class M0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ UY A00;

    public M0(UY r1) {
        this.A00 = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        r1.cancel();
    }
}
