package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.m;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {
    private static final long b = 0;
    private static volatile int c;
    private final ExecutorService a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0159a {
    }

    public static final class b {
        private final boolean a;
        private int b;
        private int c;

        @NonNull
        private final ThreadFactory d;

        @NonNull
        private e e;
        private String f;
        private long g;

        b(boolean r3) {
            this.d = new c(null);
            this.e = e.d;
            this.a = r3;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f) == true) goto L10;
            g r0 = new g(this.b, this.c, this.g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.d, this.f, this.e, this.a), "\u200bcom.bumptech.glide.load.engine.executor.GlideExecutor$Builder", "com.bumptech.glide.load.engine.executor.GlideExecutor$Builder#build");
            if (this.g == 0) goto L8;
            r0.allowCoreThreadTimeOut(true);
        L8:
            return new a(r0);
        L10:
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f);
        }

        public b b(String r1) {
            this.f = r1;
            return this;
        }

        public b c(@IntRange int r1) {
            this.b = r1;
            this.c = r1;
            return this;
        }
    }

    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$c$a, reason: collision with other inner class name */
        class C0160a extends Thread {
            final /* synthetic */ c a;

            C0160a(c r1, Runnable r2) {
                this.a = r1;
                super(r2, "\u200bcom.bumptech.glide.load.engine.executor.GlideExecutor$DefaultPriorityThreadFactory$1");
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        /* synthetic */ c(C0159a r1) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r2) {
            return new C0160a(this, r2);
        }
    }

    private static final class d implements ThreadFactory {
        private final ThreadFactory a;
        private final String b;
        final e c;
        final boolean d;
        private final AtomicInteger e;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$d$a, reason: collision with other inner class name */
        class RunnableC0161a implements Runnable {
            final /* synthetic */ Runnable a;
            final /* synthetic */ d b;

            RunnableC0161a(d r1, Runnable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.d == false) goto L10;
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
            L10:
                this.a.run();     // Catch: Throwable -> L7
                return;
            L7:
                th = move-exception;
                this.b.c.a(th);
            }
        }

        d(ThreadFactory r2, String r3, e r4, boolean r5) {
            this.e = new AtomicInteger();
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r3) {
            Thread r4 = this.a.newThread(new RunnableC0161a(this, r3));
            r4.setName(f.f("glide-" + this.b + "-thread-" + this.e.getAndIncrement(), "\u200bcom.bumptech.glide.load.engine.executor.GlideExecutor$DefaultThreadFactory"));
            return r4;
        }
    }

    public interface e {
        public static final e a = null;
        public static final e b = null;
        public static final e c = null;
        public static final e d = null;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.a$e$a, reason: collision with other inner class name */
        class C0162a implements e {
            C0162a() {
            }

            @Override // com.bumptech.glide.load.engine.executor.a.e
            public void a(Throwable r1) {
            }
        }

        class b implements e {
            b() {
            }

            @Override // com.bumptech.glide.load.engine.executor.a.e
            public void a(Throwable r3) {
                if (r3 != null) goto L4;
                return;
            L4:
                if (m.u("GlideExecutor", 6) == false) goto L8;
                Log.e("GlideExecutor", "Request threw uncaught throwable", r3);
                return;
            }
        }

        class c implements e {
            c() {
            }

            @Override // com.bumptech.glide.load.engine.executor.a.e
            public void a(Throwable r3) {
                if (r3 != null) goto L5;
                return;
            L5:
                throw new RuntimeException("Request threw uncaught throwable", r3);
            }
        }

        static {
            a = new C0162a();
            b r0 = new b();
            b = r0;
            c = new c();
            d = r0;
        }

        void a(Throwable r1);
    }

    static {
        b = TimeUnit.SECONDS.toMillis(10);
    }

    @VisibleForTesting
    a(ExecutorService r1) {
        this.a = r1;
    }

    public static int a() {
        if (c != 0) goto L6;
        c = Math.min(4, com.bumptech.glide.load.engine.executor.b.a());
    L6:
        return c;
    }

    public static b b() {
        if (a() < 4) goto L5;
        int r0 = 2;
    L7:
        return new b(true).c(r0).b("animation");
    L5:
        r0 = 1;
        goto L7
    }

    public static a c() {
        return b().a();
    }

    public static b d() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a e() {
        return d().a();
    }

    public static b f() {
        return new b(false).c(a()).b("source");
    }

    public static a g() {
        return f().a();
    }

    public static a h() {
        return new a(new g(0, Integer.MAX_VALUE, b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(null), "source-unlimited", e.d, false), "\u200bcom.bumptech.glide.load.engine.executor.GlideExecutor", "com.bumptech.glide.load.engine.executor.GlideExecutor#newUnlimitedSourceExecutor"));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r2, @NonNull TimeUnit r4) throws InterruptedException {
        return this.a.awaitTermination(r2, r4);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable r2) {
        this.a.execute(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> r2) throws InterruptedException {
        return this.a.invokeAll(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> r2, long r3, @NonNull TimeUnit r5) throws InterruptedException {
        return this.a.invokeAll(r2, r3, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> r2) throws InterruptedException, ExecutionException {
        return (T) this.a.invokeAny(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> r2, long r3, @NonNull TimeUnit r5) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.a.invokeAny(r2, r3, r5);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable r2) {
        return this.a.submit(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable r2, T r3) {
        return this.a.submit(r2, r3);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> r2) {
        return this.a.submit(r2);
    }

    public String toString() {
        return this.a.toString();
    }
}
