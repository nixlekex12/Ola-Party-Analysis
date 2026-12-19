package com.applovin.impl;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class ho {
    private final com.applovin.impl.sdk.k a;
    private Timer b;
    private long c;
    private long d;
    private final Runnable e;
    private long f;
    private final Object g;

    class a extends TimerTask {
        final /* synthetic */ ho a;

        a(ho r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ho.a(this.a).run();     // Catch: Throwable -> L12
            Object r1 = ho.c(this.a);
            monitor-enter(r1);
            ho.a(this.a, null);     // Catch: Throwable -> L9
            monitor-exit(r1);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        L12:
            th = move-exception;
        L27:
            th = move-exception;
            monitor-enter(ho.c(this.a));
            ho.a(this.a, null);     // Catch: Throwable -> L33
            throw th;
        L33:
            th = move-exception;
            throw th;
        L14:
            if (ho.b(this.a) == null) goto L20;
            ho.b(this.a).L();     // Catch: Throwable -> L27
            if (com.applovin.impl.sdk.t.a() == false) goto L18;
            ho.b(this.a).L().a("Timer", "Encountered error while executing timed task", th);     // Catch: Throwable -> L27
        L18:
            ho.b(this.a).B().a("Timer", "executingTimedTask", th);     // Catch: Throwable -> L27
        L20:
            monitor-enter(ho.c(this.a));
            ho.a(this.a, null);     // Catch: Throwable -> L24
            return;
        L24:
            th = move-exception;
            throw th;
        }
    }

    private ho(com.applovin.impl.sdk.k r2, Runnable r3) {
        this.g = new Object();
        this.a = r2;
        this.e = r3;
    }

    public static ho a(long r3, com.applovin.impl.sdk.k r5, Runnable r6) {
        if (r3 < 0) goto L16;
        if (r6 == null) goto L14;
        ho r0 = new ho(r5, r6);
        r0.c = System.currentTimeMillis();
        r0.d = r3;
        com.yy.base.taskexecutor.hook.h r7 = new com.yy.base.taskexecutor.hook.h("\u200bcom.applovin.impl.ho", "com.applovin.impl.ho#a");     // Catch: OutOfMemoryError -> L8
        r0.b = r7;     // Catch: OutOfMemoryError -> L8
        r7.schedule(r0.b(), r3);     // Catch: OutOfMemoryError -> L8
    L12:
        return r0;
    L8:
        e = move-exception;
        r5.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        r5.L().a("Timer", "Failed to create timer due to OOM error", e);
        goto L12
    L14:
        throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
    L16:
        throw new IllegalArgumentException("Cannot create a scheduled timer. Invalid fire time passed in: " + r3 + ".");
    }

    static /* synthetic */ Runnable a(ho r0) {
        return r0.e;
    }

    static /* synthetic */ Timer a(ho r0, Timer r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ com.applovin.impl.sdk.k b(ho r0) {
        return r0.a;
    }

    private TimerTask b() {
        return new a(this);
    }

    static /* synthetic */ Object c(ho r0) {
        return r0.g;
    }

    public void a() {
        Object r0 = this.g;
        monitor-enter(r0);
        Timer r1 = this.b;     // Catch: Throwable -> L25
        if (r1 != null) goto L28;
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L28:
        r1.cancel();     // Catch: Throwable -> L10
    L8:
        this.b = null;     // Catch: Throwable -> L25
        this.f = 0;     // Catch: Throwable -> L25
        goto L23
    L10:
        th = move-exception;
        com.applovin.impl.sdk.k r5 = this.a;     // Catch: Throwable -> L20
        if (r5 == null) goto L8;
        r5.L();     // Catch: Throwable -> L20
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L();     // Catch: Throwable -> L20
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L().a("Timer", "Encountered error while cancelling timer", th);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        this.b = null;     // Catch: Throwable -> L25
        this.f = 0;     // Catch: Throwable -> L25
        throw th;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public long c() {
        if (this.b == null) goto L7;
        long r0 = System.currentTimeMillis() - this.c;
        return this.d - r0;
    L7:
        return this.d - this.f;
    }

    public void d() {
        Object r0 = this.g;
        monitor-enter(r0);
        Timer r1 = this.b;     // Catch: Throwable -> L24
        if (r1 != null) goto L30;
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L30:
        r1.cancel();     // Catch: Throwable -> L10
        this.f = Math.max(1, System.currentTimeMillis() - this.c);     // Catch: Throwable -> L10
    L8:
        this.b = null;     // Catch: Throwable -> L24
        goto L22
    L10:
        th = move-exception;
        com.applovin.impl.sdk.k r3 = this.a;     // Catch: Throwable -> L19
        if (r3 == null) goto L8;
        r3.L();     // Catch: Throwable -> L19
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L();     // Catch: Throwable -> L19
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L().a("Timer", "Encountered error while pausing timer", th);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        this.b = null;     // Catch: Throwable -> L24
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    public void e() {
        Object r0 = this.g;
        monitor-enter(r0);
        long r1 = this.f;     // Catch: Throwable -> L27
        if (r1 > 0) goto L31;
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L27
        return;
    L31:
        long r5 = this.d - r1;     // Catch: Throwable -> L13
        this.d = r5;     // Catch: Throwable -> L13
        if (r5 >= 0) goto L10;
        this.d = 0;     // Catch: Throwable -> L13
    L10:
        com.yy.base.taskexecutor.hook.h r2 = new com.yy.base.taskexecutor.hook.h("\u200bcom.applovin.impl.ho", "com.applovin.impl.ho#e");     // Catch: Throwable -> L13
        this.b = r2;     // Catch: Throwable -> L13
        r2.schedule(b(), this.d);     // Catch: Throwable -> L13
        this.c = System.currentTimeMillis();     // Catch: Throwable -> L13
    L11:
        this.f = 0;     // Catch: Throwable -> L27
        goto L25
    L13:
        th = move-exception;
        com.applovin.impl.sdk.k r3 = this.a;     // Catch: Throwable -> L22
        if (r3 == null) goto L11;
        r3.L();     // Catch: Throwable -> L22
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.a.L();     // Catch: Throwable -> L22
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.a.L().a("Timer", "Encountered error while resuming timer", th);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        this.f = 0;     // Catch: Throwable -> L27
        throw th;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }
}
