package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HX extends Thread {
    public final /* synthetic */ ConditionVariable A00;
    public final /* synthetic */ C3698Vg A01;

    public HX(C3698Vg r1, String r2, ConditionVariable r3) {
        this.A01 = r1;
        this.A00 = r3;
        super(r2);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L24;
        return;
    L24:
        C3698Vg r1 = this.A01;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.A00.open();     // Catch: Throwable -> L11
        C3698Vg.A09(this.A01);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return;
    L11:
        th = th;
    L22:
        throw th;     // Catch: Throwable -> L17
    L14:
        th = th;
    L17:
        th = move-exception;
        KL.A00(th, this);
    }
}
