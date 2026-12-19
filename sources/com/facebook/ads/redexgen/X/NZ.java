package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NZ implements Runnable {
    public final /* synthetic */ C3485Na A00;
    public final /* synthetic */ InterfaceC3486Nb A01;

    public NZ(C3485Na r1, InterfaceC3486Nb r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A01.AAn();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
