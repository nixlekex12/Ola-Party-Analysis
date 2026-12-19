package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3605Rq implements Runnable {
    public final /* synthetic */ C3347Hl A00;

    public RunnableC3605Rq(C3347Hl r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3347Hl.A03(this.A00);     // Catch: Throwable -> L8
        throw null;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
