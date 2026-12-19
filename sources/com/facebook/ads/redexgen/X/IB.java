package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IB {
    public long A00;
    public long A01;
    public volatile long A02;

    public IB(long r3) {
        this.A02 = -9223372036854775807L;
        A02(r3);
    }

    public static long A00(long r4) {
        return (1000000 * r4) / 90000;
    }

    public static long A01(long r4) {
        return (90000 * r4) / 1000000;
    }

    private final synchronized void A02(long r6) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A02 != (-9223372036854775807L)) goto L6;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L10
        this.A00 = r6;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r0 = false;
        goto L7
    }

    public final long A03() {
        return this.A00;
    }

    public final long A04() {
        if (this.A02 == (-9223372036854775807L)) goto L6;
        long r0 = this.A02;
        return this.A01 + r0;
    L6:
        long r3 = this.A00;
        if (r3 != Long.MAX_VALUE) goto L10;
        return -9223372036854775807L;
    L10:
        return r3;
    }

    public final long A05() {
        if (this.A00 != Long.MAX_VALUE) goto L7;
        return 0;
    L7:
        if (this.A02 != (-9223372036854775807L)) goto L10;
        return -9223372036854775807L;
    L10:
        return this.A01;
    }

    public final long A06(long r6) {
        if (r6 != (-9223372036854775807L)) goto L6;
        return -9223372036854775807L;
    L6:
        if (this.A02 == (-9223372036854775807L)) goto L10;
        this.A02 = r6;
    L9:
        return this.A01 + r6;
    L10:
        long r3 = this.A00;
        if (r3 == Long.MAX_VALUE) goto L13;
        this.A01 = r3 - r6;
    L13:
        monitor-enter(this);
        this.A02 = r6;     // Catch: Throwable -> L17
        notifyAll();     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public final long A07(long r12) {
        if (r12 != (-9223372036854775807L)) goto L6;
        return -9223372036854775807L;
    L6:
        if (this.A02 == (-9223372036854775807L)) goto L10;
        long r9 = A01(this.A02);
        long closestWrapCount = (4294967296L + r9) / 8589934592L;
        long r5 = ((closestWrapCount - 1) * 8589934592L) + r12;
        long r7 = (8589934592L * closestWrapCount) + r12;
        long lastPts = r5 - r9;
        long r3 = Math.abs(lastPts);
        long lastPts2 = r7 - r9;
        if (r3 >= Math.abs(lastPts2)) goto L12;
    L9:
        r12 = r5;
        goto L10
    L12:
        r5 = r7;
    L10:
        long lastPts3 = A00(r12);
        return A06(lastPts3);
    }

    public final void A08() {
        this.A02 = -9223372036854775807L;
    }
}
