package com.yy.base.taskexecutor.threadpool;

import com.google.gson.annotations.Expose;
import com.yy.base.annotation.KeepSerialize;
import com.yy.base.utils.u;

/* JADX INFO: loaded from: classes5.dex */
@KeepSerialize
public class ThreadPoolConfig {
    public int corePoolSize;
    public long keepAliveTime;
    public int maximumPoolSize;
    public int queueCapacity;
    public int queueCapacityThreshold;
    public String queueType;
    public String rejectedExecutionType;
    public boolean setTaskInterceptor;
    public String threadPoolName;

    @Expose(deserialize = true, serialize = false)
    public int threadPriority;

    public ThreadPoolConfig() {
        this.threadPoolName = ExecutorTypeEnum.NORMAL_EXECUTOR.getType();
        this.corePoolSize = u.f();
        this.maximumPoolSize = 30;
        this.queueCapacity = Integer.MAX_VALUE;
        this.queueType = QueueTypeEnum.LINKED_BLOCKING_QUEUE.getType();
        this.rejectedExecutionType = RejectedExecutionHandlerEnum.ABORT_POLICY.getType();
        this.threadPriority = 10;
        this.queueCapacityThreshold = this.queueCapacity;
        this.setTaskInterceptor = false;
    }
}
