package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3363Ib implements Runnable {
    public final /* synthetic */ BC A00;
    public final /* synthetic */ C3364Ic A01;

    public RunnableC3363Ib(C3364Ic r1, BC r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.A00();     // Catch: Throwable -> L8
        C3364Ic.A00(this.A01).ADV(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
