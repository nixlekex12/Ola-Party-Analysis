package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3271Ej implements Runnable {
    public final /* synthetic */ CD A00;

    public RunnableC3271Ej(CD r1) {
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
        if (CD.A0M(this.A00) == true) goto L15;
        CD.A05(this.A00).ABC(this.A00);     // Catch: Throwable -> L10
        return;
    }
}
