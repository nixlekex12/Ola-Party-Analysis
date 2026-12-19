package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IZ implements Runnable {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ C3364Ic A04;

    public IZ(C3364Ic r1, int r2, int r3, int r4, float r5) {
        this.A04 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3364Ic.A00(this.A04).ADf(this.A03, this.A01, this.A02, this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
