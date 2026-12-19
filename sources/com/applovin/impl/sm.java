package com.applovin.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class sm {
    private static final ExecutorService o = null;
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final ScheduledThreadPoolExecutor c;
    private final ScheduledThreadPoolExecutor d;
    private final ScheduledThreadPoolExecutor e;
    private final ScheduledThreadPoolExecutor f;
    private final ScheduledThreadPoolExecutor g;
    private final ScheduledThreadPoolExecutor h;
    private final ScheduledThreadPoolExecutor i;
    private final Map j;
    private final List k;
    private final Object l;
    private boolean m;
    private boolean n;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[b.values().length];
            a = r0;
            r0[b.a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[b.b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[b.c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[b.d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b f = null;
        private static final /* synthetic */ b[] g = null;

        static {
            a = new b("CORE", 0);
            b = new b("CACHING", 1);
            c = new b("MEDIATION", 2);
            d = new b("TIMEOUT", 3);
            f = new b("OTHER", 4);
            g = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, f};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) g.clone();
        }
    }

    private class c implements ThreadFactory {
        private final String a;
        final /* synthetic */ sm b;

        class a implements Thread.UncaughtExceptionHandler {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread r3, Throwable r4) {
                sm.b(this.a.b);
                if (com.applovin.impl.sdk.t.a() == false) goto L6;
                sm.b(this.a.b).a("TaskManager", "Caught unhandled exception", r4);
                return;
            }
        }

        c(sm r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            com.yy.base.taskexecutor.hook.f r1 = new com.yy.base.taskexecutor.hook.f(r5, "AppLovinSdk:" + this.a, "\u200bcom.applovin.impl.sm$c", "com.applovin.impl.sm$c#newThread");
            r1.setDaemon(true);
            r1.setPriority(((Integer) sm.a(this.b).a(oj.R)).intValue());
            r1.setUncaughtExceptionHandler(new a(this));
            return r1;
        }
    }

    private static class d implements Runnable {
        private final com.applovin.impl.sdk.k a;
        private final String b;
        private final com.applovin.impl.sdk.t c;
        private final xl d;
        private final b f;

        public d(com.applovin.impl.sdk.k r1, xl r2, b r3) {
            this.a = r1;
            this.c = r1.L();
            this.b = r2.c();
            this.d = r2;
            this.f = r3;
        }

        static /* synthetic */ b a(d r0) {
            return r0.f;
        }

        static /* synthetic */ xl b(d r0) {
            return r0.d;
        }

        @Override // java.lang.Runnable
        public void run() {
            x3.a();     // Catch: Throwable -> L18
            if (this.a.A0() == true) goto L6;
        L12:
            ScheduledFuture r1 = this.d.b(Thread.currentThread(), ((Long) this.a.a(oj.L)).longValue());     // Catch: Throwable -> L18
            this.d.run();     // Catch: Throwable -> L18
            if (r1 == null) goto L16;
            r1.cancel(false);     // Catch: Throwable -> L18
        L16:
            if (com.applovin.impl.sdk.t.a() == false) goto L36;
            com.applovin.impl.sdk.t r2 = this.c;
            String r3 = this.b;
            StringBuilder r4 = new StringBuilder();
        L26:
            r4.append(this.f);
            r4.append(" queue finished task ");
            r4.append(this.d.c());
            r2.d(r3, r4.toString());
            return;
        L36:
            return;
        L6:
            if (this.d.d() == true) goto L12;
            if (com.applovin.impl.sdk.t.a() == false) goto L11;
            this.c.d(this.b, "Task re-scheduled...");     // Catch: Throwable -> L18
        L11:
            this.a.l0().a(this.d, this.f, 2000);     // Catch: Throwable -> L18
        L18:
            th = move-exception;
        L28:
            th = move-exception;
            if (com.applovin.impl.sdk.t.a() == false) goto L32;
            this.c.d(this.b, this.f + " queue finished task " + this.d.c());
        L32:
            throw th;
        L20:
            if (com.applovin.impl.sdk.t.a() == false) goto L22;
            this.c.a(this.b, "Task failed execution", th);     // Catch: Throwable -> L28
        L22:
            this.d.a(th);     // Catch: Throwable -> L28
            if (com.applovin.impl.sdk.t.a() == false) goto L37;
            r2 = this.c;
            r3 = this.b;
            r4 = new StringBuilder();
            goto L26
        }
    }

    static {
        o = com.yy.base.taskexecutor.hook.a.d(4, "\u200bcom.applovin.impl.sm", "com.applovin.impl.sm#<clinit>");
    }

    public sm(com.applovin.impl.sdk.k r3) {
        this.j = new HashMap();
        this.k = new ArrayList(5);
        this.l = new Object();
        this.a = r3;
        this.b = r3.L();
        this.n = ((Boolean) r3.a(oj.U)).booleanValue();
        this.c = b("auxiliary_operations", ((Integer) r3.a(oj.P)).intValue());
        this.d = b("shared_thread_pool", ((Integer) r3.a(oj.O)).intValue());
        this.e = b("core", ((Integer) r3.a(oj.V)).intValue());
        this.g = b("caching", ((Integer) r3.a(oj.W)).intValue());
        this.h = b("mediation", ((Integer) r3.a(oj.X)).intValue());
        this.f = b("timeout", ((Integer) r3.a(oj.Y)).intValue());
        this.i = b("other", ((Integer) r3.a(oj.Z)).intValue());
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(sm r0) {
        return r0.a;
    }

    private ScheduledThreadPoolExecutor a(d r2) {
        int r3 = a.a[d.a(r2).ordinal()];
        if (r3 == 1) goto L19;
        if (r3 == 2) goto L17;
        if (r3 == 3) goto L15;
        if (r3 == 4) goto L13;
        return this.i;
    L13:
        return this.f;
    L15:
        return this.h;
    L17:
        return this.g;
    L19:
        return this.e;
    }

    private void a(final d r5, long r6, boolean r8) {
        if (this.n == false) goto L5;
        final ScheduledThreadPoolExecutor r0 = a(r5);
    L7:
        if (r6 <= 0) goto L11;
        if (r8 == false) goto L10;
        w1.a(r6, this.a, new b70(r0, r5));
        return;
    L10:
        r0.schedule(r5, r6, TimeUnit.MILLISECONDS);
        return;
    L11:
        r0.submit(r5);
        return;
    L5:
        r0 = this.d;
        goto L7
    }

    private static /* synthetic */ void a(ScheduledThreadPoolExecutor r0, d r1) {
        r0.execute(r1);
    }

    static /* synthetic */ com.applovin.impl.sdk.t b(sm r0) {
        return r0.b;
    }

    private ScheduledThreadPoolExecutor b(String r4, int r5) {
        return new com.yy.base.taskexecutor.hook.c(r5, new c(this, r4), "\u200bcom.applovin.impl.sm", "com.applovin.impl.sm#b");
    }

    public static /* synthetic */ void b(ScheduledThreadPoolExecutor r0, d r1) {
        a(r0, r1);
    }

    private boolean b(d r4) {
        if (d.b(r4).d() == false) goto L5;
        return false;
    L5:
        Object r0 = this.l;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (this.m == false) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return false;
    L11:
        this.k.add(r4);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return true;
    }

    public List a(List r5, ExecutorService r6) {
    L8:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.b.a("TaskManager", "Awaiting tasks were interrupted", th);
        return null;
    L16:
        return null;
    L4:
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.a("TaskManager", "Awaiting " + r5.size() + " tasks...");     // Catch: Throwable -> L8
    L6:
        return r6.invokeAll(r5);
    }

    public ExecutorService a() {
        if (this.n == false) goto L6;
        return this.i;
    L6:
        return this.c;
    }

    public ExecutorService a(String r3, int r4) {
        return com.yy.base.taskexecutor.hook.a.e(r4, new c(this, r3), "\u200bcom.applovin.impl.sm", "com.applovin.impl.sm#a");
    }

    public void a(xl r5) {
        if (r5 == null) goto L21;
        if (this.n == false) goto L6;
        ScheduledThreadPoolExecutor r0 = this.e;
    L22:
    L14:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.b.a(r5.c(), "Task failed execution", th);
    L18:
        r5.a(th);
        return;
    L8:
        if (zp.h() == false) goto L10;
        r0.submit(new d(this.a, r5, b.a));     // Catch: Throwable -> L14
        return;
    L10:
        ScheduledFuture r1 = r5.b(Thread.currentThread(), ((Long) this.a.a(oj.L)).longValue());     // Catch: Throwable -> L14
        r5.run();     // Catch: Throwable -> L14
        if (r1 == null) goto L24;
        r1.cancel(false);     // Catch: Throwable -> L14
        return;
    L24:
        return;
    L6:
        r0 = this.d;
        goto L22
    L21:
        throw new IllegalArgumentException("No task specified");
    }

    public void a(xl r4, ke r5) {
        String r6 = r5.b();
        ScheduledThreadPoolExecutor r0 = (ScheduledThreadPoolExecutor) this.j.get(r6);
        if (r0 != null) goto L5;
        r0 = b(r6, 1);
        this.j.put(r6, r0);
    L5:
        r0.submit(new d(this.a, r4, b.c));
    }

    public void a(xl r3, b r4) {
        a(r3, r4, 0);
    }

    public void a(xl r7, b r8, long r9) {
        a(r7, r8, r9, false);
    }

    public void a(xl r4, b r5, long r6, boolean r8) {
        if (r4 == null) goto L15;
        if (r6 < 0) goto L13;
        d r0 = new d(this.a, r4, r5);
        if (b(r0) == true) goto L9;
        a(r0, r6, r8);
        return;
    L9:
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.b.d(r4.c(), "Task execution delayed until after init");
        return;
    L17:
        return;
    L13:
        throw new IllegalArgumentException("Invalid delay (millis) specified: " + r6);
    L15:
        throw new IllegalArgumentException("No task specified");
    }

    public void a(Runnable r5, b r6) {
        if (this.n == false) goto L5;
        com.applovin.impl.sdk.k r1 = this.a;
        d r0 = new d(r1, new kn(r1, "auxiliaryOperation", r5), r6);
        a(r0).submit(r0);
        return;
    L5:
        this.c.submit(r5);
    }

    public ExecutorService b() {
        if (this.n == false) goto L6;
        return this.g;
    L6:
        return o;
    }

    public ScheduledFuture b(xl r3, b r4, long r5) {
        if (this.n == false) goto L7;
        ScheduledThreadPoolExecutor r6 = a(new d(this.a, r3, r4));
    L6:
        return r6.schedule(r3, r5, TimeUnit.MILLISECONDS);
    L7:
        r6 = this.c;
        goto L6
    }

    public Executor c() {
        if (this.n == false) goto L6;
        return this.e;
    L6:
        return this.d;
    }

    public boolean d() {
        return this.m;
    }

    public void e() {
        Object r0 = this.l;
        monitor-enter(r0);
        this.m = true;     // Catch: Throwable -> L12
        Iterator r1 = this.k.iterator();     // Catch: Throwable -> L12
    L7:
        if (r1.hasNext() == false) goto L9;
        d r2 = (d) r1.next();     // Catch: Throwable -> L12
        a(d.b(r2), d.a(r2));     // Catch: Throwable -> L12
        goto L7
    L9:
        this.k.clear();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void f() {
        Object r0 = this.l;
        monitor-enter(r0);
        this.m = false;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
