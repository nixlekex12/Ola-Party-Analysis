package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class BE extends Thread {
    public final /* synthetic */ AbstractC3756Xp A00;

    public BE(AbstractC3756Xp r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        AbstractC3756Xp.A0P(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
