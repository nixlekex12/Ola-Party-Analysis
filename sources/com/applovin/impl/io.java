package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class io {
    private long a;
    private long b;
    private long c;
    private final ThreadLocal d;

    public io(long r2) {
        this.d = new ThreadLocal();
        d(r2);
    }

    public static long c(long r2) {
        return (r2 * 1000000) / 90000;
    }

    public static long e(long r2) {
        return (r2 * 90000) / 1000000;
    }

    public synchronized long a() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L11
        if (r0 != Long.MAX_VALUE) goto L7;
    L8:
        r0 = -9223372036854775807L;
    L9:
        monitor-exit(this);
        return r0;
    L7:
        if (r0 != 9223372036854775806L) goto L9;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized long a(long r6) {
        monitor-enter(this);
        if (r6 != (-9223372036854775807L)) goto L20;
        monitor-exit(this);
        return -9223372036854775807L;
    L20:
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.b != (-9223372036854775807L)) goto L13;
        long r0 = this.a;     // Catch: Throwable -> L17
        if (r0 != 9223372036854775806L) goto L12;
        r0 = ((Long) a1.a((Long) this.d.get())).longValue();     // Catch: Throwable -> L17
    L12:
        this.b = r0 - r6;     // Catch: Throwable -> L17
        notifyAll();     // Catch: Throwable -> L17
    L13:
        this.c = r6;     // Catch: Throwable -> L17
        long r7 = r6 + this.b;
        monitor-exit(this);
        return r7;
    }

    public synchronized long b() {
        monitor-enter(this);
        long r0 = this.c;     // Catch: Throwable -> L9
        if (r0 == (-9223372036854775807L)) goto L6;
        long r1 = r0 + this.b;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r1;
    L6:
        r1 = a();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized long b(long r9) {
        monitor-enter(this);
        if (r9 != (-9223372036854775807L)) goto L18;
        monitor-exit(this);
        return -9223372036854775807L;
    L18:
        long r2 = this.c;     // Catch: Throwable -> L15
        if (r2 == (-9223372036854775807L)) goto L12;
        long r0 = e(r2);     // Catch: Throwable -> L15
        long r3 = (4294967296L + r0) / 8589934592L;     // Catch: Throwable -> L15
        long r6 = ((r3 - 1) * 8589934592L) + r9;     // Catch: Throwable -> L15
        r9 = r9 + (r3 * 8589934592L);     // Catch: Throwable -> L15
        if (Math.abs(r6 - r0) >= Math.abs(r9 - r0)) goto L12;
        r9 = r6;
    L12:
        long r10 = a(c(r9));     // Catch: Throwable -> L15
        monitor-exit(this);
        return r10;
    L15:
        th = move-exception;
        throw th;
    }

    public synchronized long c() {
        monitor-enter(this);
        long r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void d(long r6) {
        monitor-enter(this);
        this.a = r6;     // Catch: Throwable -> L10
        if (r6 != Long.MAX_VALUE) goto L6;
        long r7 = 0;
    L7:
        this.b = r7;     // Catch: Throwable -> L10
        this.c = -9223372036854775807L;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r7 = -9223372036854775807L;
    L10:
        th = move-exception;
        throw th;
    }
}
