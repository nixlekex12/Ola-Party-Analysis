package com.opensource.svgaplayer.load;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
final class a {
    private final boolean a;
    private final Executor b;

    @VisibleForTesting
    final Map<com.opensource.svgaplayer.cache.a, d> c;
    private final ReferenceQueue<e> d;
    private e.a e;
    private volatile boolean f;

    @Nullable
    private volatile c g;

    /* JADX INFO: renamed from: com.opensource.svgaplayer.load.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0598a implements ThreadFactory {

        /* JADX INFO: renamed from: com.opensource.svgaplayer.load.a$a$a, reason: collision with other inner class name */
        class RunnableC0599a implements Runnable {
            final /* synthetic */ Runnable a;
            final /* synthetic */ ThreadFactoryC0598a b;

            RunnableC0599a(ThreadFactoryC0598a r1, Runnable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        ThreadFactoryC0598a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r5) {
            return new com.yy.base.taskexecutor.hook.f(new RunnableC0599a(this, r5), "svga-active-resources", "\u200bcom.opensource.svgaplayer.load.ActiveResources$1", "com.opensource.svgaplayer.load.ActiveResources$1#newThread");
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b();
        }
    }

    @VisibleForTesting
    interface c {
        void a();
    }

    @VisibleForTesting
    static final class d extends WeakReference<e> {
        final com.opensource.svgaplayer.cache.a a;
        final boolean b;

        @Nullable
        f c;

        d(@NonNull com.opensource.svgaplayer.cache.a r1, @NonNull e r2, @NonNull ReferenceQueue<? super e> r3, boolean r4) {
            super(r2, r3);
            this.a = (com.opensource.svgaplayer.cache.a) com.opensource.svgaplayer.utils.b.a(r1);
            if (r2.d() == false) goto L6;
            if (r4 == false) goto L6;
            f r5 = (f) com.opensource.svgaplayer.utils.b.a(r2.c());
        L7:
            this.c = r5;
            this.b = r2.d();
            return;
        L6:
            r5 = null;
            goto L7
        }

        void a() {
            this.c = null;
            clear();
        }
    }

    a(boolean r4) {
        this(r4, com.yy.base.taskexecutor.hook.a.i(new ThreadFactoryC0598a(), "\u200bcom.opensource.svgaplayer.load.ActiveResources", "com.opensource.svgaplayer.load.ActiveResources#<init>"));
    }

    @VisibleForTesting
    a(boolean r2, Executor r3) {
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.a = r2;
        this.b = r3;
        r3.execute(new b(this));
    }

    synchronized void a(com.opensource.svgaplayer.cache.a r4, e r5) {
        monitor-enter(this);
        d r0 = new d(r4, r5, this.d, this.a);     // Catch: Throwable -> L8
        d r6 = this.c.put(r4, r0);     // Catch: Throwable -> L8
        if (r6 == null) goto L6;
        r6.a();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    void b() {
    L3:
        if (this.f == true) goto L9;
        c((d) this.d.remove());     // Catch: InterruptedException -> L8
        c r0 = this.g;     // Catch: InterruptedException -> L8
        if (r0 == null) goto L3;
        r0.a();     // Catch: InterruptedException -> L8
    L8:
        Thread.currentThread().interrupt();
        goto L3
    }

    void c(@NonNull d r8) {
        monitor-enter(this);
        this.c.remove(r8.a);     // Catch: Throwable -> L13
        if (r8.b == false) goto L11;
        f r2 = r8.c;     // Catch: Throwable -> L13
        if (r2 == null) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L13
        e r0 = new e(r2, true, false, r8.a, this.e);
        this.e.b(r8.a, r0);
        return;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    synchronized void d(com.opensource.svgaplayer.cache.a r2) {
        monitor-enter(this);
        d r3 = this.c.remove(r2);     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        r3.a();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Nullable
    synchronized e e(com.opensource.svgaplayer.cache.a r2) {
        monitor-enter(this);
        d r3 = this.c.get(r2);     // Catch: Throwable -> L13
        if (r3 == null) goto L6;
        e r0 = r3.get();     // Catch: Throwable -> L13
        if (r0 != null) goto L11;
        c(r3);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return r0;
    L6:
        monitor-exit(this);
        return null;
    L13:
        th = move-exception;
        throw th;
    }

    void f(e.a r2) {
        monitor-enter(r2);
        monitor-enter(this);     // Catch: Throwable -> L11
        this.e = r2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        monitor-exit(r2);     // Catch: Throwable -> L11
        return;
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
