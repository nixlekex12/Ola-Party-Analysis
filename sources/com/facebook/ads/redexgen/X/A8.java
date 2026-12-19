package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class A8 {
    public int A00;
    public int A01;
    public long A02;
    public Handler A03;
    public Object A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final A6 A0A;
    public final A7 A0B;
    public final AH A0C;

    public A8(A6 r3, A7 r4, AH r5, int r6, Handler r7) {
        this.A0A = r3;
        this.A0B = r4;
        this.A0C = r5;
        this.A03 = r7;
        this.A01 = r6;
        this.A02 = -9223372036854775807L;
        this.A05 = true;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final Handler A03() {
        return this.A03;
    }

    public final A7 A04() {
        return this.A0B;
    }

    public final A8 A05() {
        AbstractC3336Ha.A04(!this.A09);
        if (this.A02 != (-9223372036854775807L)) goto L5;
        AbstractC3336Ha.A03(this.A05);
    L5:
        this.A09 = true;
        this.A0A.AFp(this);
        return this;
    }

    public final A8 A06(int r2) {
        AbstractC3336Ha.A04(!this.A09);
        this.A00 = r2;
        return this;
    }

    public final A8 A07(Object r2) {
        AbstractC3336Ha.A04(!this.A09);
        this.A04 = r2;
        return this;
    }

    public final AH A08() {
        return this.A0C;
    }

    public final Object A09() {
        return this.A04;
    }

    public final synchronized void A0A(boolean r2) {
        monitor-enter(this);
        this.A07 |= r2;     // Catch: Throwable -> L6
        this.A08 = true;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean A0B() {
        return this.A05;
    }

    public final synchronized boolean A0C() throws InterruptedException {
        monitor-enter(this);
        AbstractC3336Ha.A04(this.A09);     // Catch: Throwable -> L14
        if (this.A03.getLooper().getThread() == Thread.currentThread()) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L14
    L9:
        if (this.A08 == true) goto L11;
        wait();     // Catch: Throwable -> L14
        goto L9
    L11:
        boolean r1 = this.A07;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r1;
    L6:
        r0 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A0D() {
        monitor-enter(this);
        boolean r0 = this.A06;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
