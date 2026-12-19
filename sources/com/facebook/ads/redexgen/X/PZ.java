package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PZ implements Runnable {
    public final /* synthetic */ C3638Sx A00;

    public PZ(C3638Sx r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L13;
        return;
    L13:
    L10:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (C3638Sx.A0n(this.A00) == false) goto L15;
        C3638Sx.A0a(this.A00);     // Catch: Throwable -> L10
        return;
    }
}
