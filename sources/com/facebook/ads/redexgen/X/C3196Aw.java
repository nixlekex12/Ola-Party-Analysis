package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3196Aw extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C3765Xy A01;

    public C3196Aw(C3765Xy r1, AudioTrack r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.release();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
