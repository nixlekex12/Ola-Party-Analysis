package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3586Qx implements Runnable {
    public final /* synthetic */ R0 A00;

    public RunnableC3586Qx(R0 r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        R0.A0D(this.A00);     // Catch: Throwable -> L8
        R0.A00(this.A00).removeCallbacks(this);     // Catch: Throwable -> L8
        R0.A00(this.A00).postDelayed(this, 250);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
