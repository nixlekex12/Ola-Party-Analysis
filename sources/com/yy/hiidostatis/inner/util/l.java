package com.yy.hiidostatis.inner.util;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    private static l h;
    private ExecutorService a;
    private ExecutorService b;
    private ScheduledExecutorService c;
    private com.yy.mobile.perf.taskexecutor.c d;
    private com.yy.mobile.perf.taskexecutor.a e;
    private ScheduledExecutorService f;
    private i g;

    class a implements ThreadFactory {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "\u200bcom.yy.hiidostatis.inner.util.ThreadPool$1", "com.yy.hiidostatis.inner.util.ThreadPool$1#newThread");
            r0.setName(com.yy.base.taskexecutor.hook.f.f("hiido_fixed_thread", "\u200bcom.yy.hiidostatis.inner.util.ThreadPool$1"));
            return r0;
        }
    }

    class b implements ThreadFactory {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "\u200bcom.yy.hiidostatis.inner.util.ThreadPool$2", "com.yy.hiidostatis.inner.util.ThreadPool$2#newThread");
            r0.setName(com.yy.base.taskexecutor.hook.f.f("hiido_single_thread", "\u200bcom.yy.hiidostatis.inner.util.ThreadPool$2"));
            return r0;
        }
    }

    class c implements ThreadFactory {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "\u200bcom.yy.hiidostatis.inner.util.ThreadPool$3", "com.yy.hiidostatis.inner.util.ThreadPool$3#newThread");
            r0.setName(com.yy.base.taskexecutor.hook.f.f("hiido_scheduled_thread", "\u200bcom.yy.hiidostatis.inner.util.ThreadPool$3"));
            r0.setPriority(1);
            return r0;
        }
    }

    private l() {
        this.g = new i();
        if (com.yy.hiidostatis.api.a.a() != null) goto L5;
        this.a = com.yy.base.taskexecutor.hook.a.e(5, new a(this), "\u200bcom.yy.hiidostatis.inner.util.ThreadPool", "com.yy.hiidostatis.inner.util.ThreadPool#<init>");
        this.b = com.yy.base.taskexecutor.hook.a.i(new b(this), "\u200bcom.yy.hiidostatis.inner.util.ThreadPool", "com.yy.hiidostatis.inner.util.ThreadPool#<init>");
        this.c = com.yy.base.taskexecutor.hook.a.g(1, new c(this), "\u200bcom.yy.hiidostatis.inner.util.ThreadPool", "com.yy.hiidostatis.inner.util.ThreadPool#<init>");
        return;
    L5:
        com.yy.mobile.perf.taskexecutor.c r0 = com.yy.hiidostatis.api.a.a();
        this.d = r0;
        com.yy.mobile.perf.taskexecutor.a r1 = r0.a();
        this.e = r1;
        if (r1 != null) goto L10;
        this.b = com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.hiidostatis.inner.util.ThreadPool", "com.yy.hiidostatis.inner.util.ThreadPool#<init>");
        return;
    }

    public static l d() {
        if (h != null) goto L15;
        monitor-enter(l.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (h != null) goto L9;
        h = new l();     // Catch: Throwable -> L11
    L9:
        monitor-exit(l.class);     // Catch: Throwable -> L11
    L15:
        return h;
    }

    private ScheduledExecutorService e() {
        ScheduledExecutorService r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        ScheduledExecutorService r1 = this.f;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        ScheduledExecutorService r2 = com.yy.base.taskexecutor.hook.a.f(1, "\u200bcom.yy.hiidostatis.inner.util.ThreadPool", "com.yy.hiidostatis.inner.util.ThreadPool#getSpareExecutor");     // Catch: Throwable -> L13
        this.f = r2;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }

    public void a(Runnable r4) {
        com.yy.mobile.perf.taskexecutor.c r0 = this.d;
        if (r0 != null) goto L11;
        Executor r1 = this.a;
    L9:
        r1.execute(r4);
        return;
    L11:
        r0.execute(r4, 0);     // Catch: Throwable -> L7
        return;
    L7:
        r1 = e();
        goto L9
    }

    public void b(Runnable r3, long r4) {
        com.yy.mobile.perf.taskexecutor.c r0 = this.d;     // Catch: Throwable -> L10
        if (r0 != null) goto L14;
        ScheduledExecutorService r1 = this.c;     // Catch: Throwable -> L10
        TimeUnit r2 = TimeUnit.MILLISECONDS;     // Catch: Throwable -> L10
    L7:
        r1.schedule(r3, r4, r2);     // Catch: Throwable -> L10
        return;
    L14:
        r0.execute(r3, r4);     // Catch: Throwable -> L6
    L17:
        return;
    L6:
        r1 = e();     // Catch: Throwable -> L10
        r2 = TimeUnit.MILLISECONDS;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }

    public void c(Runnable r4) {
        com.yy.mobile.perf.taskexecutor.a r0 = this.e;
        if (r0 != null) goto L11;
        Executor r1 = this.b;
    L9:
        r1.execute(r4);
        return;
    L11:
        r0.execute(r4, 0);     // Catch: Throwable -> L7
        return;
    L7:
        r1 = e();
        goto L9
    }

    public i f() {
        return this.g;
    }
}
