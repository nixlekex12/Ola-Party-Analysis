package com.yy.base.taskexecutor.threadpool;

import com.yy.base.utils.u;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static ThreadPoolConfig a() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = ExecutorTypeEnum.CACHED_EXECUTOR.getType();
        r0.corePoolSize = 0;
        r0.maximumPoolSize = Integer.MAX_VALUE;
        r0.queueType = QueueTypeEnum.SYNCHRONOUS_QUEUE.getType();
        r0.keepAliveTime = 60;
        r0.threadPriority = 10;
        return r0;
    }

    public static ThreadPoolConfig b() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = ExecutorTypeEnum.HIGH_EXECUTOR.getType();
        r0.corePoolSize = 0;
        r0.maximumPoolSize = 10;
        r0.queueType = QueueTypeEnum.SYNCHRONOUS_QUEUE.getType();
        r0.keepAliveTime = 30;
        r0.threadPriority = com.yy.base.taskexecutor.q.a;
        return r0;
    }

    public static ThreadPoolConfig c() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = ExecutorTypeEnum.LOW_EXECUTOR.getType();
        r0.corePoolSize = u.f();
        r0.maximumPoolSize = 15;
        r0.keepAliveTime = 30;
        r0.threadPriority = 12;
        r0.queueCapacityThreshold = 30;
        return r0;
    }

    public static ThreadPoolConfig d() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = ExecutorTypeEnum.NORMAL_EXECUTOR.getType();
        r0.corePoolSize = u.f();
        r0.maximumPoolSize = 60;
        r0.queueCapacity = 20;
        r0.keepAliveTime = 60;
        r0.threadPriority = 10;
        r0.queueCapacityThreshold = 15;
        r0.setTaskInterceptor = true;
        return r0;
    }

    public static ThreadPoolConfig e() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = "YYGuaranteeTask";
        if (com.yy.base.g.c() == false) goto L5;
        int r1 = 1;
    L6:
        r0.corePoolSize = r1;
        r0.maximumPoolSize = 10;
        r0.queueType = QueueTypeEnum.LINKED_BLOCKING_QUEUE.getType();
        r0.keepAliveTime = 10;
        r0.threadPriority = 12;
        return r0;
    L5:
        r1 = 3;
        goto L6
    }

    public static ThreadPoolConfig f() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = "YYHPGuaranteeTask";
        r0.corePoolSize = 1;
        r0.maximumPoolSize = 4;
        r0.queueType = QueueTypeEnum.LINKED_BLOCKING_QUEUE.getType();
        r0.keepAliveTime = 10;
        r0.threadPriority = 10;
        return r0;
    }

    public static ThreadPoolConfig g() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = ExecutorTypeEnum.LOW_SCHEDULE.getType();
        r0.corePoolSize = 1;
        r0.maximumPoolSize = Integer.MAX_VALUE;
        r0.keepAliveTime = 10;
        r0.threadPriority = 12;
        return r0;
    }

    public static ThreadPoolConfig h() {
        ThreadPoolConfig r0 = new ThreadPoolConfig();
        r0.threadPoolName = ExecutorTypeEnum.NORMAL_SCHEDULE.getType();
        r0.corePoolSize = 4;
        r0.maximumPoolSize = Integer.MAX_VALUE;
        r0.keepAliveTime = 20;
        r0.threadPriority = 10;
        return r0;
    }
}
