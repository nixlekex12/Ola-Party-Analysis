package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EB implements Runnable {
    public final /* synthetic */ ED A00;
    public final /* synthetic */ Throwable A01;

    public EB(ED r1, Throwable r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L23;
        return;
    L23:
        ED r3 = this.A00;     // Catch: Throwable -> L20
        Throwable r2 = this.A01;     // Catch: Throwable -> L20
        if (r2 == null) goto L9;
        int r1 = 4;
    L11:
        if (ED.A0J(r3, 1, r1, r2) == false) goto L13;
        return;
    L13:
        if (ED.A0I(this.A00, 6, 3) == false) goto L15;
        return;
    L15:
        if (ED.A0I(this.A00, 7, 0) == false) goto L18;
        return;
    L18:
        throw new IllegalStateException();     // Catch: Throwable -> L20
    L9:
        r1 = 2;
    L20:
        th = move-exception;
        KL.A00(th, this);
    }
}
