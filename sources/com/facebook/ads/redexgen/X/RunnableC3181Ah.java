package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3181Ah implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C3182Ai A01;

    public RunnableC3181Ah(C3182Ai r1, int r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3182Ai.A00(this.A01).AAs(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
