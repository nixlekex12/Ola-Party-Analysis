package com.alibaba.sdk.android.oss.common;

import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.g;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class LogThreadPoolManager {
    private static LogThreadPoolManager sThreadPoolManager;
    private final Runnable mAccessBufferThread;
    private final RejectedExecutionHandler mHandler;
    protected final ScheduledFuture<?> mTaskHandler;
    private final Queue<Runnable> mTaskQueue;
    private final ThreadPoolExecutor mThreadPool;
    private final ScheduledExecutorService scheduler;

    static {
        sThreadPoolManager = new LogThreadPoolManager();
    }

    private LogThreadPoolManager() {
        this.mTaskQueue = new LinkedList();
        RejectedExecutionHandler r10 = new AnonymousClass1(this);
        this.mHandler = r10;
        ScheduledExecutorService r1 = a.f(1, "\u200bcom.alibaba.sdk.android.oss.common.LogThreadPoolManager", "com.alibaba.sdk.android.oss.common.LogThreadPoolManager#<init>");
        this.scheduler = r1;
        TimeUnit r17 = TimeUnit.MILLISECONDS;
        this.mThreadPool = new g(1, 1, 5000, r17, new ArrayBlockingQueue(500), new AnonymousClass2(this), r10, "\u200bcom.alibaba.sdk.android.oss.common.LogThreadPoolManager", "com.alibaba.sdk.android.oss.common.LogThreadPoolManager#<init>");
        Runnable r12 = new AnonymousClass3(this);
        this.mAccessBufferThread = r12;
        this.mTaskHandler = r1.scheduleAtFixedRate(r12, 0, 1000, r17);
    }

    static /* synthetic */ Queue access$000(LogThreadPoolManager r0) {
        return r0.mTaskQueue;
    }

    static /* synthetic */ boolean access$100(LogThreadPoolManager r0) {
        return r0.hasMoreAcquire();
    }

    static /* synthetic */ ThreadPoolExecutor access$200(LogThreadPoolManager r0) {
        return r0.mThreadPool;
    }

    private boolean hasMoreAcquire() {
        return !this.mTaskQueue.isEmpty();
    }

    public static LogThreadPoolManager newInstance() {
        if (sThreadPoolManager != null) goto L6;
        sThreadPoolManager = new LogThreadPoolManager();
    L6:
        return sThreadPoolManager;
    }

    public void addExecuteTask(Runnable r2) {
        if (r2 == null) goto L5;
        this.mThreadPool.execute(r2);
        return;
    }
}
