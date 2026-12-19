package com.yy.base.taskexecutor.threadpool;

import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class YYNormalThreadPoolExecutor extends ThreadPoolExecutor {
    private final AtomicInteger a;
    private final UncaughtThrowableStrategy b;
    private final RejectedExecutionHandler c;

    static class MyLinkedBlockingDeque extends LinkedBlockingDeque<Runnable> {
        volatile ThreadPoolExecutor mPool;
        private int maxPoolSize;
        private int poolSize;

        public MyLinkedBlockingDeque(int r1, int r2) {
            this.maxPoolSize = r2;
            this.poolSize = r1;
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public /* bridge */ /* synthetic */ boolean offer(@NonNull Object r1) {
            return offer((Runnable) r1);
        }

        public synchronized boolean offer(@NonNull Runnable r3) {
            monitor-enter(this);
        L26:
            th = move-exception;
            throw th;
        L4:
            if (isEmpty() == false) goto L8;
            boolean r4 = super.offer(r3);     // Catch: Throwable -> L26
            monitor-exit(this);
            return r4;
        L8:
            this.poolSize = this.mPool.getPoolSize();     // Catch: Throwable -> L26
            if (this.mPool == null) goto L16;
            if (this.mPool.getActiveCount() >= this.poolSize) goto L16;
            boolean r5 = super.offer(r3);     // Catch: Throwable -> L26
            monitor-exit(this);
            return r5;
        L16:
            if (this.mPool != null) goto L19;
        L23:
            boolean r6 = super.offer(r3);     // Catch: Throwable -> L26
            monitor-exit(this);
            return r6;
        L19:
            if (this.mPool.getPoolSize() >= (this.mPool.getMaximumPoolSize() - 2)) goto L23;
            monitor-exit(this);
            return false;
        }
    }

    static class MyLinkedBlockingQueque extends LinkedBlockingQueue<Runnable> {
        volatile ThreadPoolExecutor mPool;
        private int maxPoolSize;
        private int poolSize;

        public MyLinkedBlockingQueque(int r1, int r2) {
            this.maxPoolSize = r2;
            this.poolSize = r1;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        public /* bridge */ /* synthetic */ boolean offer(@NonNull Object r1) {
            return offer((Runnable) r1);
        }

        public synchronized boolean offer(@NonNull Runnable r4) {
            monitor-enter(this);
        L41:
            th = move-exception;
            throw th;
        L4:
            if (isEmpty() == false) goto L8;
            boolean r5 = super.offer(r4);     // Catch: Throwable -> L41
            monitor-exit(this);
            return r5;
        L8:
            this.poolSize = this.mPool.getPoolSize();     // Catch: Throwable -> L41
            if (com.yy.base.g.f == false) goto L25;
            if (this.mPool == null) goto L18;
            if (this.mPool.getActiveCount() >= (this.poolSize - 2)) goto L18;
            boolean r6 = super.offer(r4);     // Catch: Throwable -> L41
            monitor-exit(this);
            return r6;
        L18:
            if (this.mPool != null) goto L21;
        L38:
            boolean r7 = super.offer(r4);     // Catch: Throwable -> L41
            monitor-exit(this);
            return r7;
        L21:
            if (this.mPool.getPoolSize() >= (this.mPool.getMaximumPoolSize() - 2)) goto L38;
            monitor-exit(this);
            return false;
        L25:
            if (this.mPool == null) goto L32;
            if (this.mPool.getActiveCount() >= this.poolSize) goto L32;
            boolean r8 = super.offer(r4);     // Catch: Throwable -> L41
            monitor-exit(this);
            return r8;
        L32:
            if (this.mPool == null) goto L38;
            if (this.mPool.getPoolSize() >= (this.mPool.getMaximumPoolSize() - 2)) goto L38;
            monitor-exit(this);
            return false;
        }
    }

    public static enum UncaughtThrowableStrategy extends Enum<UncaughtThrowableStrategy> {
        private static final /* synthetic */ UncaughtThrowableStrategy[] $VALUES = null;
        public static final UncaughtThrowableStrategy IGNORE = null;
        public static final UncaughtThrowableStrategy LOG = null;
        public static final UncaughtThrowableStrategy THROW = null;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.threadpool.YYNormalThreadPoolExecutor$UncaughtThrowableStrategy$1, reason: invalid class name */
        final enum AnonymousClass1 extends UncaughtThrowableStrategy {
            private AnonymousClass1(String r2, int r3) {
                super(r2, r3, null);
            }

            /* synthetic */ AnonymousClass1(String r1, int r2, o r3) {
                this(r1, r2);
            }

            @Override // com.yy.base.taskexecutor.threadpool.YYNormalThreadPoolExecutor.UncaughtThrowableStrategy
            protected void handle(Throwable r3) {
                com.yy.base.a.c("YYNormalThreadPoolExecutor", "Request threw uncaught throwable", new Object[]{r3});
            }
        }

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.threadpool.YYNormalThreadPoolExecutor$UncaughtThrowableStrategy$2, reason: invalid class name */
        final enum AnonymousClass2 extends UncaughtThrowableStrategy {
            private AnonymousClass2(String r2, int r3) {
                super(r2, r3, null);
            }

            /* synthetic */ AnonymousClass2(String r1, int r2, p r3) {
                this(r1, r2);
            }

            @Override // com.yy.base.taskexecutor.threadpool.YYNormalThreadPoolExecutor.UncaughtThrowableStrategy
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

        /* synthetic */ UncaughtThrowableStrategy(String r1, int r2, q r3) {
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

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.threadpool.YYNormalThreadPoolExecutor$a$a, reason: collision with other inner class name */
        class RunnableC0839a implements Runnable {
            final /* synthetic */ ThreadPoolExecutor a;
            final /* synthetic */ Runnable b;
            final /* synthetic */ a c;

            RunnableC0839a(a r1, ThreadPoolExecutor r2, Runnable r3) {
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
                com.yy.base.a.c("YYNormalThreadPoolExecutor", "task is rejected retry error:%s" + th.toString() + "!", new Object[0]);
            }
        }

        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r4, ThreadPoolExecutor r5) {
            if (com.yy.base.g.f == true) goto L7;
            com.yy.base.a.c("YYNormalThreadPoolExecutor", "task is rejected by:" + r5.toString() + "!", new Object[0]);
            u.X(new RunnableC0839a(this, r5, r4), 200);
            return;
        L7:
            throw new RuntimeException("task is rejected by:" + r5.toString() + "!");
        }
    }

    public YYNormalThreadPoolExecutor(int r15, int r16, long r17, TimeUnit r19, ThreadFactory r20, UncaughtThrowableStrategy r21) {
        int r11 = r16;
        if (r11 <= 1) goto L5;
        int r2 = r11 + 2;
    L7:
        if (d1.q() == false) goto L16;
        if (d1.l("threadpool_queue_opt", 1) == 1) goto L16;
        if (r11 <= 1) goto L13;
        int r1 = r11 + 2;
    L14:
        BlockingQueue r0 = new MyLinkedBlockingDeque(r15, r1);
    L20:
        super(r15, r2, r17, r19, r0, r20, a(r15, r16));
        this.a = new AtomicInteger();
        this.c = null;
        if (d1.q() == true) goto L23;
    L25:
        ((MyLinkedBlockingQueque) getQueue()).mPool = this;
    L26:
        this.b = r21;
        Object[] r3 = new Object[2];
        r3[0] = Integer.valueOf(r15);
        if (r11 <= 1) goto L29;
        r11 = r11 + 2;
    L29:
        r3[1] = Integer.valueOf(r11);
        com.yy.base.a.q("YYNormalThreadPoolExecutor", "init corePoolSize:%d, maximumPoolSize:%d", r3);
        return;
    L23:
        if (d1.l("threadpool_queue_opt", 1) == 1) goto L25;
        ((MyLinkedBlockingDeque) getQueue()).mPool = this;
        goto L26
    L13:
        r1 = r11;
    L16:
        if (r11 <= 1) goto L18;
        int r4 = r11 + 2;
    L19:
        r0 = new MyLinkedBlockingQueque(r15, r4);
        goto L20
    L18:
        r4 = r11;
        goto L19
    L5:
        r2 = r11;
        goto L7
    }

    private static RejectedExecutionHandler a(int r0, int r1) {
        return new a();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r1, Throwable r2) {
        super.afterExecute(r1, r2);
        if (r2 == null) goto L5;
        return;
    L5:
        if ((r1 instanceof Future) == false) goto L23;
        Future r3 = (Future) r1;
        if (r3.isDone() == true) goto L9;
        return;
    L9:
        if (r3.isCancelled() == true) goto L25;
        r3.get();     // Catch: ExecutionException -> L12 InterruptedException -> L16
    L29:
        return;
    L16:
        e = e;
        if (this.b == null) goto L28;
    L15:
        this.b.handle(e);
        return;
    L28:
        return;
    L12:
        e = e;
        if (this.b != null) goto L15;
        return;
    L25:
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean r1) {
        super.allowCoreThreadTimeOut(r1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r1) {
        super.execute(r1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        com.yy.base.a.q("YYNormalThreadPoolExecutor", "shutdown", new Object[0]);
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        com.yy.base.a.q("YYNormalThreadPoolExecutor", "shutdownNow", new Object[0]);
        return shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public String toString() {
        String r0 = super.toString();
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        r1.append("[maxPoolSize:");
        r1.append(getMaximumPoolSize());
        r1.append(",isTerminating:");
        r1.append(isTerminating());
        r1.append(",isShownDown:");
        if (isShutdown() == false) goto L5;
    L8:
        boolean r2 = true;
    L9:
        r1.append(r2);
        r1.append("]");
        return r1.toString();
    L5:
        if (isTerminating() == true) goto L8;
        r2 = false;
        goto L9
    }
}
