package com.facebook.ads.redexgen.X;

import android.view.Surface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3362Ia implements Runnable {
    public final /* synthetic */ Surface A00;
    public final /* synthetic */ C3364Ic A01;

    public RunnableC3362Ia(C3364Ic r1, Surface r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        C3364Ic.A00(this.A01).ACt(this.A00);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
