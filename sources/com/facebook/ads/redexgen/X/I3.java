package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class I3 {
    public int A00;
    public final Object A01;
    public final PriorityQueue<Integer> A02;

    public I3() {
        this.A01 = new Object();
        this.A02 = new PriorityQueue(10, Collections.reverseOrder());
        this.A00 = Integer.MIN_VALUE;
    }

    public final void A00(int r4) {
        Object r2 = this.A01;
        monitor-enter(r2);
        this.A02.add(Integer.valueOf(r4));     // Catch: Throwable -> L7
        this.A00 = Math.max(this.A00, r4);     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A01(int r3) throws InterruptedException {
        Object r1 = this.A01;
        monitor-enter(r1);
    L12:
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.A00 == r3) goto L7;
        this.A01.wait();     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(r1);     // Catch: Throwable -> L9
    }

    public final void A02(int r4) throws I2 {
        Object r2 = this.A01;
        monitor-enter(r2);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.A00 != r4) goto L9;
        monitor-exit(r2);     // Catch: Throwable -> L10
        return;
    L9:
        throw new I2(r4, this.A00);     // Catch: Throwable -> L10
    }

    public final void A03(int r4) {
        Object r2 = this.A01;
        monitor-enter(r2);
        this.A02.remove(Integer.valueOf(r4));     // Catch: Throwable -> L11
        if (this.A02.isEmpty() == false) goto L7;
        int r0 = Integer.MIN_VALUE;
    L8:
        this.A00 = r0;     // Catch: Throwable -> L11
        this.A01.notifyAll();     // Catch: Throwable -> L11
        monitor-exit(r2);     // Catch: Throwable -> L11
        return;
    L7:
        r0 = this.A02.peek().intValue();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
