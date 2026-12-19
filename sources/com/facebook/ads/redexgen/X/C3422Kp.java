package com.facebook.ads.redexgen.X;

import android.app.Activity;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3422Kp {
    public static final C3422Kp A04 = null;
    public long A00;
    public boolean A01;
    public final InterfaceC3421Ko A02;
    public final InterfaceC3437Le A03;

    static {
        A04 = new C3422Kp(new C3679Um(), new C3678Ul());
    }

    public C3422Kp(InterfaceC3437Le r3, InterfaceC3421Ko r4) {
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = true;
        this.A00 = -1;
    }

    public static C3422Kp A00() {
        return A04;
    }

    public final synchronized void A01() {
        monitor-enter(this);
        this.A01 = false;     // Catch: Throwable -> L7
        this.A00 = this.A03.A50();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void A02() {
        monitor-enter(this);
        this.A00 = -1;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean A03() {
        Activity lastResumedActivity = this.A02.A7G();
        boolean r6 = true;
        if (lastResumedActivity == null) goto L6;
        return true;
    L6:
        monitor-enter(C3422Kp.class);
    L19:
        th = move-exception;
        throw th;
    L8:
        if (this.A01 == false) goto L12;
        monitor-exit(C3422Kp.class);     // Catch: Throwable -> L19
        return true;
    L12:
        if (this.A00 >= 0) goto L14;
    L15:
        monitor-exit(C3422Kp.class);     // Catch: Throwable -> L19
        return r6;
    L14:
        if ((this.A03.A50() - this.A00) < 1000) goto L15;
        r6 = false;
        goto L15
    }
}
