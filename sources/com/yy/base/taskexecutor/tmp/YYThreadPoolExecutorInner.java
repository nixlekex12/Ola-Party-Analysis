package com.yy.base.taskexecutor.tmp;

import androidx.annotation.NonNull;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
public class YYThreadPoolExecutorInner extends ThreadPoolExecutor {

    public static enum UncaughtThrowableStrategy extends Enum<UncaughtThrowableStrategy> {
        private static final /* synthetic */ UncaughtThrowableStrategy[] $VALUES = null;
        public static final UncaughtThrowableStrategy IGNORE = null;
        public static final UncaughtThrowableStrategy LOG = null;
        public static final UncaughtThrowableStrategy THROW = null;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.tmp.YYThreadPoolExecutorInner$UncaughtThrowableStrategy$1, reason: invalid class name */
        final enum AnonymousClass1 extends UncaughtThrowableStrategy {
            private AnonymousClass1(String r2, int r3) {
                super(r2, r3, null);
            }

            /* synthetic */ AnonymousClass1(String r1, int r2, a r3) {
                this(r1, r2);
            }

            @Override // com.yy.base.taskexecutor.tmp.YYThreadPoolExecutorInner.UncaughtThrowableStrategy
            protected void handle(Throwable r3) {
                com.yy.base.a.c("YYThreadPoolExecutor", "Request threw uncaught throwable", new Object[]{r3});
            }
        }

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.tmp.YYThreadPoolExecutorInner$UncaughtThrowableStrategy$2, reason: invalid class name */
        final enum AnonymousClass2 extends UncaughtThrowableStrategy {
            private AnonymousClass2(String r2, int r3) {
                super(r2, r3, null);
            }

            /* synthetic */ AnonymousClass2(String r1, int r2, b r3) {
                this(r1, r2);
            }

            @Override // com.yy.base.taskexecutor.tmp.YYThreadPoolExecutorInner.UncaughtThrowableStrategy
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

        /* synthetic */ UncaughtThrowableStrategy(String r1, int r2, c r3) {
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

    private static final class YYPriorityPoolBlockingQueue extends PriorityBlockingQueue<Runnable> {
        private static final long serialVersionUID = -8433631594405999454L;
        private int mCapacity;
        private volatile YYThreadPoolExecutorInner mPool;
        private int poolSize;

        YYPriorityPoolBlockingQueue() {
            this.mCapacity = Integer.MAX_VALUE;
        }

        YYPriorityPoolBlockingQueue(int r1) {
            this.mCapacity = r1;
        }

        YYPriorityPoolBlockingQueue(boolean r2) {
            this.mCapacity = Integer.MAX_VALUE;
            if (r2 == false) goto L6;
            this.mCapacity = 0;
            return;
        }

        @Override // java.util.concurrent.PriorityBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        public /* bridge */ /* synthetic */ boolean offer(@NonNull Object r1) {
            return offer((Runnable) r1);
        }

        public boolean offer(@NonNull Runnable r2) {
            if (isEmpty() == false) goto L7;
            return super.offer(r2);
        L7:
            throw null;
        }
    }
}
