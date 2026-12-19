package com.yy.base.taskexecutor.threadpool;

import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class YYNormalScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor {
    private final UncaughtThrowableStrategy a;

    public static enum UncaughtThrowableStrategy extends Enum<UncaughtThrowableStrategy> {
        private static final /* synthetic */ UncaughtThrowableStrategy[] $VALUES = null;
        public static final UncaughtThrowableStrategy IGNORE = null;
        public static final UncaughtThrowableStrategy LOG = null;
        public static final UncaughtThrowableStrategy THROW = null;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.threadpool.YYNormalScheduledThreadPoolExecutor$UncaughtThrowableStrategy$1, reason: invalid class name */
        final enum AnonymousClass1 extends UncaughtThrowableStrategy {
            private AnonymousClass1(String r2, int r3) {
                super(r2, r3, null);
            }

            /* synthetic */ AnonymousClass1(String r1, int r2, l r3) {
                this(r1, r2);
            }

            @Override // com.yy.base.taskexecutor.threadpool.YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy
            protected void handle(Throwable r3) {
                com.yy.base.a.c("YYNormalScheduledPool", "Request threw uncaught throwable", new Object[]{r3});
            }
        }

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.threadpool.YYNormalScheduledThreadPoolExecutor$UncaughtThrowableStrategy$2, reason: invalid class name */
        final enum AnonymousClass2 extends UncaughtThrowableStrategy {
            private AnonymousClass2(String r2, int r3) {
                super(r2, r3, null);
            }

            /* synthetic */ AnonymousClass2(String r1, int r2, m r3) {
                this(r1, r2);
            }

            @Override // com.yy.base.taskexecutor.threadpool.YYNormalScheduledThreadPoolExecutor.UncaughtThrowableStrategy
            protected void handle(Throwable r2) {
                super.handle(r2);
                throw new RuntimeException(r2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            UncaughtThrowableStrategy r0 = new UncaughtThrowableStrategy("IGNORE", 0);
            IGNORE = r0;
            AnonymousClass1 r1 = new AnonymousClass1("LOG", 1, null);
            LOG = r1;
            AnonymousClass2 r3 = new AnonymousClass2("THROW", 2, 0 == true ? 1 : 0);
            THROW = r3;
            $VALUES = new UncaughtThrowableStrategy[]{r0, r1, r3};
        }

        private UncaughtThrowableStrategy(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ UncaughtThrowableStrategy(String r1, int r2, n r3) {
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

    class a implements RejectedExecutionHandler {

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.threadpool.YYNormalScheduledThreadPoolExecutor$a$a, reason: collision with other inner class name */
        class RunnableC0838a implements Runnable {
            final /* synthetic */ ThreadPoolExecutor a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ a c;

            RunnableC0838a(a r1, ThreadPoolExecutor r2, Runnable r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.execute(this.b);     // Catch: Throwable -> L4
                return;
            L4:
                th = move-exception;
                com.yy.base.a.c("YYNormalScheduledPool", "task is rejected retry error:%s" + th.toString() + "!", new Object[0]);
            }
        }

        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r4, ThreadPoolExecutor r5) {
            if (com.yy.base.g.f == true) goto L7;
            com.yy.base.a.c("YYNormalScheduledPool", "task is rejected by:" + r5.toString() + "!", new Object[0]);
            u.X(new RunnableC0838a(this, r5, r4), 200);
            return;
        L7:
            throw new RuntimeException("task is rejected by:" + r5.toString() + "!");
        }
    }

    public YYNormalScheduledThreadPoolExecutor(int r2, long r3, TimeUnit r5, ThreadFactory r6, UncaughtThrowableStrategy r7) {
        super(r2, r6, a(r2));
        setKeepAliveTime(r3, r5);
        this.a = r7;
    }

    public YYNormalScheduledThreadPoolExecutor(int r8, UncaughtThrowableStrategy r9, String r10) {
        this(r8, 20, TimeUnit.SECONDS, new com.yy.base.taskexecutor.a(r10), r9);
    }

    private static RejectedExecutionHandler a(int r0) {
        return new a();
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
        this.a.handle(e);
        return;
    L22:
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean r1) {
        super.allowCoreThreadTimeOut(false);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r1) {
        super.execute(r1);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Runnable r1, T r2) {
        return super.newTaskFor(r1, r2);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return new ArrayList();
    }
}
