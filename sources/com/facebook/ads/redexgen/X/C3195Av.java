package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3195Av extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C3765Xy A01;

    public C3195Av(C3765Xy r1, AudioTrack r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        this.A00.flush();     // Catch: Throwable -> L9
        this.A00.release();     // Catch: Throwable -> L9
        C3765Xy.A0G(this.A01).open();     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        KL.A00(th, this);
        return;
    L9:
        th = move-exception;
        C3765Xy.A0G(this.A01).open();     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    }
}
