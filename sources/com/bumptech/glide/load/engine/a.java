package com.bumptech.glide.load.engine;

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

/* JADX INFO: loaded from: classes.dex */
final class a {
    private final boolean a;
    private final Executor b;

    @VisibleForTesting
    final Map<com.bumptech.glide.load.c, d> c;
    private final ReferenceQueue<n<?>> d;
    private n.a e;
    private volatile boolean f;

    @Nullable
    private volatile c g;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0156a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        class RunnableC0157a implements Runnable {
            final /* synthetic */ Runnable a;
            final /* synthetic */ ThreadFactoryC0156a b;

            RunnableC0157a(ThreadFactoryC0156a r1, Runnable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        ThreadFactoryC0156a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r5) {
            return new com.yy.base.taskexecutor.hook.f(new RunnableC0157a(this, r5), "glide-active-resources", "\u200bcom.bumptech.glide.load.engine.ActiveResources$1", "com.bumptech.glide.load.engine.ActiveResources$1#newThread");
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
    static final class d extends WeakReference<n<?>> {
        final com.bumptech.glide.load.c a;
        final boolean b;

        @Nullable
        t<?> c;

        d(@NonNull com.bumptech.glide.load.c r1, @NonNull n<?> r2, @NonNull ReferenceQueue<? super n<?>> r3, boolean r4) {
            super(r2, r3);
            this.a = (com.bumptech.glide.load.c) com.bumptech.glide.util.l.d(r1);
            if (r2.e() == false) goto L6;
            if (r4 == false) goto L6;
            t<?> r5 = (t) com.bumptech.glide.util.l.d(r2.d());
        L7:
            this.c = r5;
            this.b = r2.e();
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
        this(r4, com.yy.base.taskexecutor.hook.a.i(new ThreadFactoryC0156a(), "\u200bcom.bumptech.glide.load.engine.ActiveResources", "com.bumptech.glide.load.engine.ActiveResources#<init>"));
    }

    @VisibleForTesting
    a(boolean r2, Executor r3) {
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.a = r2;
        this.b = r3;
        r3.execute(new b(this));
    }

    synchronized void a(com.bumptech.glide.load.c r4, n<?> r5) {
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
        t<?> r2 = r8.c;     // Catch: Throwable -> L13
        if (r2 == null) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L13
        n<?> r0 = new n(r2, true, false, r8.a, this.e);
        this.e.c(r8.a, r0);
        return;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    synchronized void d(com.bumptech.glide.load.c r2) {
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
    synchronized n<?> e(com.bumptech.glide.load.c r2) {
        monitor-enter(this);
        d r3 = this.c.get(r2);     // Catch: Throwable -> L13
        if (r3 == null) goto L6;
        n<?> r0 = r3.get();     // Catch: Throwable -> L13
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

    void f(n.a r2) {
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
