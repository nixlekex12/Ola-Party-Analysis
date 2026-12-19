package com.zing.zalo.zalosdk.core;

import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class ZTaskExecutor {
    private static ThreadPoolExecutor mExecutor;

    static class MyThreadFactory implements ThreadFactory {
        private final String namePrefix;
        private final AtomicInteger threadNumber;

        public MyThreadFactory(String r3) {
            this.threadNumber = new AtomicInteger(1);
            this.namePrefix = "pool-" + r3 + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            f r0 = new f(r5, this.namePrefix + this.threadNumber.getAndIncrement(), "\u200bcom.zing.zalo.zalosdk.core.ZTaskExecutor$MyThreadFactory", "com.zing.zalo.zalosdk.core.ZTaskExecutor$MyThreadFactory#newThread");
            r0.setPriority(10);
            return r0;
        }
    }

    static {
        g r9 = new g(1, 1, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(100), "\u200bcom.zing.zalo.zalosdk.core.ZTaskExecutor", "com.zing.zalo.zalosdk.core.ZTaskExecutor#<clinit>");
        mExecutor = r9;
        r9.setThreadFactory(new MyThreadFactory("TaskExecutor"));
        mExecutor.allowCoreThreadTimeOut(true);
    }

    public ZTaskExecutor() {
    }

    public static void queueRunnable(Runnable r1) {
        mExecutor.execute(r1);
    }
}
