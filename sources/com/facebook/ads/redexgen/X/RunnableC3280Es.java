package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Es, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3280Es implements Runnable {
    public final /* synthetic */ F1 A00;
    public final /* synthetic */ F4 A01;

    public RunnableC3280Es(F1 r1, F4 r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.ACH(this.A00.A00, this.A00.A01);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
