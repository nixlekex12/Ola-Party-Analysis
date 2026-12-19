package com.yy.gslbsdk.thread;

import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private volatile e a;
    private final Map<String, String> b;
    private volatile boolean c;

    class a implements com.yy.gslbsdk.thread.a.InterfaceC1001a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.gslbsdk.thread.a.InterfaceC1001a
        public void a(String r2) {
            b.a(this.a).remove(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.gslbsdk.thread.b$b, reason: collision with other inner class name */
    private static class C1002b implements e {
        private final ThreadPoolExecutor a;

        public C1002b(int r12, int r13) {
            g r10 = new g(r12, r13, 60, TimeUnit.SECONDS, new SynchronousQueue(), new c(), "\u200bcom.yy.gslbsdk.thread.ThreadPoolMgr$CustomThreadPoolExecutor", "com.yy.gslbsdk.thread.ThreadPoolMgr$CustomThreadPoolExecutor#<init>");
            this.a = r10;
            r10.prestartAllCoreThreads();
        }

        @Override // com.yy.gslbsdk.thread.b.e
        public boolean addTask(Runnable r2) {
            this.a.execute(r2);     // Catch: RejectedExecutionException -> L5
            return true;
        L5:
            e = move-exception;
            com.yy.gslbsdk.util.e.g("ThreadPoolMgr", e);
            return false;
        }
    }

    static class c implements ThreadFactory {
        private final ThreadGroup a;
        private final AtomicInteger b;
        private final String c;

        c() {
            this.b = new AtomicInteger(1);
            this.a = Thread.currentThread().getThreadGroup();
            this.c = "dnspool-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            f r8 = new f(this.a, r10, this.c + this.b.getAndIncrement(), 0, "\u200bcom.yy.gslbsdk.thread.ThreadPoolMgr$DefaultThreadFactory", "com.yy.gslbsdk.thread.ThreadPoolMgr$DefaultThreadFactory#newThread");
            if (r8.isDaemon() == false) goto L5;
            r8.setDaemon(false);
        L5:
            r8.setPriority(10);
            return r8;
        }
    }

    private static final class d {
        private static final b a = null;

        static {
            a = new b(null);
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    public interface e {
        boolean addTask(Runnable r1);
    }

    private b() {
        this.b = new ConcurrentHashMap();
    }

    /* synthetic */ b(a r1) {
        this();
    }

    static /* synthetic */ Map a(b r0) {
        return r0.b;
    }

    private synchronized void c(int r2, int r3) {
        monitor-enter(this);
        this.c = true;     // Catch: Throwable -> L7
        this.a = new C1002b(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private e e() {
        if (this.a != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.a != null) goto L8;
        c(com.yy.gslbsdk.util.c.m, com.yy.gslbsdk.util.c.n);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.a;
    }

    public static b f() {
        return d.a();
    }

    public synchronized int b(com.yy.gslbsdk.thread.a r4) {
        monitor-enter(this);
        if (r4 != null) goto L23;
        int r5 = 5;
    L5:
        monitor-exit(this);
        return r5;
    L23:
        r4.b(new a(this));     // Catch: Throwable -> L20
        if (this.b.containsKey(r4.a()) == false) goto L24;
        monitor-exit(this);
        return 0;
    L24:
    L17:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("ThreadPoolMgr", "ThreadPoolMgr.addTask() exception:" + e.getMessage());     // Catch: Throwable -> L20
    L19:
        r5 = 8;
        goto L5
    L13:
        if (e().addTask(r4) == false) goto L19;
        this.b.put(r4.a(), "running");     // Catch: Exception -> L17 Throwable -> L20
        monitor-exit(this);
        return 0;
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized void d(e r2) {
        monitor-enter(this);
        if (r2 != null) goto L12;
    L10:
        monitor-exit(this);
        return;
    L12:
        this.c = false;     // Catch: Throwable -> L7
        this.a = r2;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }
}
