package com.vungle.ads.internal.executor;

import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleThreadPoolExecutor extends ThreadPoolExecutor {

    @NotNull
    public static final a Companion = null;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: com.vungle.ads.internal.executor.VungleThreadPoolExecutor$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0680a extends com.vungle.ads.internal.task.e {
            final /* synthetic */ Runnable $command;
            final /* synthetic */ Runnable $fail;

            C0680a(Runnable r1, Runnable r2) {
                this.$command = r1;
                this.$fail = r2;
            }

            @Override // com.vungle.ads.internal.task.e, java.lang.Comparable
            public int compareTo(@NotNull Object r2) {
                Intrinsics.checkNotNullParameter(r2, "other");
                if ((r2 instanceof com.vungle.ads.internal.task.e) == false) goto L6;
                int r0 = getPriority();
                return Intrinsics.h(((com.vungle.ads.internal.task.e) r2).getPriority(), r0);
            L6:
                return 0;
            }

            @Override // com.vungle.ads.internal.task.e
            public int getPriority() {
                return ((com.vungle.ads.internal.task.e) this.$command).getPriority();
            }

            @Override // java.lang.Runnable
            public void run() {
                a.access$wrapRunnableWithFail(VungleThreadPoolExecutor.Companion, this.$command, this.$fail);
            }
        }

        @Metadata
        public static final class b implements b {
            final /* synthetic */ Runnable $command;
            final /* synthetic */ Runnable $fail;

            b(Runnable r1, Runnable r2) {
                this.$command = r1;
                this.$fail = r2;
            }

            @Override // java.lang.Comparable
            public int compareTo(@NotNull Object r3) {
                Intrinsics.checkNotNullParameter(r3, "other");
                Runnable r0 = this.$command;
                if ((r0 instanceof com.vungle.ads.internal.task.e) == true) goto L5;
                return 0;
            L5:
                return ((com.vungle.ads.internal.task.e) r0).compareTo(r3);
            }

            @Override // java.lang.Runnable
            public void run() {
                a.access$wrapRunnableWithFail(VungleThreadPoolExecutor.Companion, this.$command, this.$fail);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ Object a(Callable r0, Function0 r1) {
            return m108getWrappedCallableWithFallback$lambda0(r0, r1);
        }

        public static final /* synthetic */ Callable access$getWrappedCallableWithFallback(a r0, Callable r1, Function0 r2) {
            return r0.getWrappedCallableWithFallback(r1, r2);
        }

        public static final /* synthetic */ b access$getWrappedRunnableWithFail(a r0, Runnable r1, Runnable r2) {
            return r0.getWrappedRunnableWithFail(r1, r2);
        }

        public static final /* synthetic */ void access$wrapRunnableWithFail(a r0, Runnable r1, Runnable r2) {
            r0.wrapRunnableWithFail(r1, r2);
        }

        private final <T> Callable<T> getWrappedCallableWithFallback(final Callable<T> r2, final Function0<Unit> r3) {
            return new h(r2, r3);
        }

        /* JADX INFO: renamed from: getWrappedCallableWithFallback$lambda-0, reason: not valid java name */
        private static final Object m108getWrappedCallableWithFallback$lambda0(Callable r1, Function0 r2) {
            Intrinsics.checkNotNullParameter(r1, "$command");
            Intrinsics.checkNotNullParameter(r2, "$failFallback");
            return r1.call();
        L5:
            r2.invoke();
            return null;
        }

        private final b getWrappedRunnableWithFail(Runnable r2, Runnable r3) {
            if ((r2 instanceof com.vungle.ads.internal.task.e) == false) goto L7;
            return new C0680a(r2, r3);
        L7:
            return new b(r2, r3);
        }

        private final void wrapRunnableWithFail(Runnable r1, Runnable r2) {
            r1.run();     // Catch: OutOfMemoryError -> L4
            return;
        L4:
            r2.run();
        }
    }

    @Metadata
    public interface b extends Comparable<Object>, Runnable {
    }

    static {
        Companion = new a(null);
    }

    public VungleThreadPoolExecutor(int r10, int r11, long r12, @Nullable TimeUnit r14, @Nullable BlockingQueue<Runnable> r15, @Nullable ThreadFactory r16) {
        super(r10, r11, r12, r14, r15, com.yy.base.taskexecutor.threadpool.d.d(r16, "\u200bcom.vungle.ads.internal.executor.VungleThreadPoolExecutor"));
        allowCoreThreadTimeOut(true);
    }

    public static /* synthetic */ void a() {
        m105execute$lambda0();
    }

    public static /* synthetic */ void b() {
        m107submit$lambda2();
    }

    public static /* synthetic */ void c() {
        m106submit$lambda1();
    }

    /* JADX INFO: renamed from: execute$lambda-0, reason: not valid java name */
    private static final void m105execute$lambda0() {
        new OutOfMemory("execute error").logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX INFO: renamed from: submit$lambda-1, reason: not valid java name */
    private static final void m106submit$lambda1() {
        new OutOfMemory("submit error").logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX INFO: renamed from: submit$lambda-2, reason: not valid java name */
    private static final void m107submit$lambda2() {
        new OutOfMemory("submit error with error").logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(@NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "command");
        super.execute(a.access$getWrappedRunnableWithFail(Companion, r4, new e()));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        o.Companion.e("VungleThreadPool", "execute error: " + e);
    }

    public final void execute(@NotNull Runnable r4, @NotNull Runnable r5) {
        Intrinsics.checkNotNullParameter(r4, "command");
        Intrinsics.checkNotNullParameter(r5, "fail");
        super.execute(a.access$getWrappedRunnableWithFail(Companion, r4, r5));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        o.Companion.e("VungleThreadPool", "execute error with fail: " + e);
        r5.run();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    @NotNull
    public Future<?> submit(@NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        Future<?> r5 = super.submit(a.access$getWrappedRunnableWithFail(Companion, r4, new g()));     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "{\n            super.subm…\n            })\n        }");     // Catch: Exception -> L5
        return r5;
    L5:
        e = move-exception;
        o.Companion.e("VungleThreadPool", "submit error: " + e);
        return new com.vungle.ads.internal.executor.b(null);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    @NotNull
    public <T> Future<T> submit(@NotNull Runnable r3, T r4) {
        Intrinsics.checkNotNullParameter(r3, "task");
        Future<T> r5 = super.submit(a.access$getWrappedRunnableWithFail(Companion, r3, new f()), r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "{\n            super.subm…     }, result)\n        }");     // Catch: Exception -> L5
        return r5;
    L5:
        e = move-exception;
        o.Companion.e("VungleThreadPool", "submit error with result: " + e);
        return new com.vungle.ads.internal.executor.b(null);
    }

    @NotNull
    public final Future<?> submit(@NotNull Runnable r4, @NotNull Runnable r5) {
        Intrinsics.checkNotNullParameter(r4, "task");
        Intrinsics.checkNotNullParameter(r5, "fail");
        Future<?> r6 = super.submit(a.access$getWrappedRunnableWithFail(Companion, r4, r5));     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "{\n            super.subm…il(task, fail))\n        }");     // Catch: Exception -> L5
        return r6;
    L5:
        e = move-exception;
        o.Companion.e("VungleThreadPool", "submit error with fail: " + e);
        r5.run();
        return new com.vungle.ads.internal.executor.b(null);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    @NotNull
    public <T> Future<T> submit(@NotNull Callable<T> r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        Future<T> r5 = super.submit(a.access$getWrappedCallableWithFallback(Companion, r4, AnonymousClass3.INSTANCE));     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "{\n            super.subm…\n            })\n        }");     // Catch: Exception -> L5
        return r5;
    L5:
        e = move-exception;
        o.Companion.e("VungleThreadPool", "submit callable: " + e);
        return new com.vungle.ads.internal.executor.b(null);
    }
}
