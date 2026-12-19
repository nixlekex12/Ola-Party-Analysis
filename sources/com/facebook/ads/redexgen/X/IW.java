package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IW implements Runnable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C3364Ic A02;
    public final /* synthetic */ String A03;

    public IW(C3364Ic r1, String r2, long r3, long r5) {
        this.A02 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A00 = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3364Ic.A00(this.A02).ADU(this.A03, this.A01, this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
