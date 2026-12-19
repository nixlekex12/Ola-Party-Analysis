package com.yy.mobile.perf.executor;

import android.os.Process;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.threadpool.d;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class FifoPriorityThreadPoolExecutor extends ThreadPoolExecutor {
    private final AtomicInteger a;
    private final UncaughtThrowableStrategy b;

    public static enum UncaughtThrowableStrategy extends Enum<UncaughtThrowableStrategy> {
        private static final /* synthetic */ UncaughtThrowableStrategy[] $VALUES = null;
        public static final UncaughtThrowableStrategy IGNORE = null;
        public static final UncaughtThrowableStrategy LOG = null;
        public static final UncaughtThrowableStrategy THROW = null;

        static {
            UncaughtThrowableStrategy r0 = new UncaughtThrowableStrategy("IGNORE", 0);
            IGNORE = r0;
            final String r3 = "LOG";
            final int r4 = 1;
            UncaughtThrowableStrategy r1 = new AnonymousClass1(r3, r4);
            LOG = r1;
            final String r5 = "THROW";
            final int r6 = 2;
            UncaughtThrowableStrategy r7 = new AnonymousClass2(r5, r6);
            THROW = r7;
            $VALUES = new UncaughtThrowableStrategy[]{r0, r1, r7};
        }

        private UncaughtThrowableStrategy(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ UncaughtThrowableStrategy(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static UncaughtThrowableStrategy valueOf(String r1) {
            return (UncaughtThrowableStrategy) Enum.valueOf(UncaughtThrowableStrategy.class, r1);
        }

        public static UncaughtThrowableStrategy[] values() {
            return (UncaughtThrowableStrategy[]) $VALUES.clone();
        }

        protected void handle(Throwable r1) {
        }
    }

    static /* synthetic */ class a {
    }

    public static class b implements ThreadFactory {
        int a;

        class a extends Thread {
            final /* synthetic */ b a;

            a(b r1, Runnable r2, String r3) {
                this.a = r1;
                super(r2, f.f(r3, "\u200bcom.yy.mobile.perf.executor.FifoPriorityThreadPoolExecutor$DefaultThreadFactory$1"));
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                super.run();
            }
        }

        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            a r0 = new a(this, r4, "YY_PerfSDK-thread-" + this.a);
            this.a = this.a + 1;
            return r0;
        }
    }

    static class c<T> extends FutureTask<T> implements com.yy.mobile.perf.executor.b, Comparable<com.yy.mobile.perf.executor.b> {
        private final int a;
        private final int b;

        public c(Runnable r1, T r2, int r3) {
            super(r1, r2);
            if ((r1 instanceof com.yy.mobile.perf.executor.b) == false) goto L5;
            int r4 = ((com.yy.mobile.perf.executor.b) r1).getPriority();
        L6:
            this.a = r4;
            this.b = r3;
            return;
        L5:
            r4 = 10;
            goto L6
        }

        public int a(com.yy.mobile.perf.executor.b r3) {
            int r0 = r3.getPriority() - this.a;
            if (r0 == 0) goto L5;
            return r0;
        L5:
            if ((r3 instanceof c) == true) goto L7;
            return r0;
        L7:
            return this.b - ((c) r3).b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.yy.mobile.perf.executor.b r1) {
            return a(r1);
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof c) == false) goto L10;
            c r5 = (c) r4;
            if (this.b == r5.b) goto L7;
            return false;
        L7:
            if (this.a != r5.a) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // com.yy.mobile.perf.executor.b
        public int getPriority() {
            return this.a;
        }

        public int hashCode() {
            return (this.a * 31) + this.b;
        }
    }

    public FifoPriorityThreadPoolExecutor(int r9, int r10, long r11, TimeUnit r13, ThreadFactory r14, UncaughtThrowableStrategy r15) {
        super(r9, r10, r11, r13, new PriorityBlockingQueue(), d.d(r14, "\u200bcom.yy.mobile.perf.executor.FifoPriorityThreadPoolExecutor"));
        this.a = new AtomicInteger();
        this.b = r15;
    }

    public FifoPriorityThreadPoolExecutor(int r9, UncaughtThrowableStrategy r10) {
        this(r9, r9, 0, TimeUnit.MILLISECONDS, new b(), r10);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r1, Throwable r2) {
        super.afterExecute(r1, r2);
        if (r2 == null) goto L5;
        return;
    L5:
        if ((r1 instanceof Future) == false) goto L20;
        Future r3 = (Future) r1;
        if (r3.isDone() == true) goto L9;
        return;
    L9:
        if (r3.isCancelled() == true) goto L22;
        r3.get();     // Catch: Throwable -> L12 InterruptedException -> L14
        return;
    L12:
        e = move-exception;
        this.b.handle(e);
        return;
    L22:
        return;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Runnable r3, T r4) {
        return new c(r3, r4, this.a.getAndIncrement());
    }
}
