package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3180Ag implements Runnable {
    public final /* synthetic */ C3182Ai A00;
    public final /* synthetic */ BC A01;

    public RunnableC3180Ag(C3182Ai r1, BC r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.A00();     // Catch: Throwable -> L8
        C3182Ai.A00(this.A00).AAp(this.A01);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
