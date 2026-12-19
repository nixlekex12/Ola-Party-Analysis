package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3342Hg {
    public boolean A00;

    public C3342Hg() {
    }

    public final synchronized void A00() throws InterruptedException {
        monitor-enter(this);
    L11:
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == true) goto L6;
        wait();     // Catch: Throwable -> L8
        goto L11
    L6:
        monitor-exit(this);
    }

    public final synchronized boolean A01() {
        monitor-enter(this);
        boolean r1 = this.A00;     // Catch: Throwable -> L6
        this.A00 = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r1;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A02() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        this.A00 = true;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }
}
