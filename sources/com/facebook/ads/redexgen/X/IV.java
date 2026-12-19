package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IV implements Runnable {
    public final /* synthetic */ BC A00;
    public final /* synthetic */ C3364Ic A01;

    public IV(C3364Ic r1, BC r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3364Ic.A00(this.A01).ADW(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
