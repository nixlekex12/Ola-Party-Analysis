package com.tradplus.ads.base.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tradplus.ads.common.util.TaskUtil;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class TPTaskManager {
    private static TPTaskManager mInstance;
    private HandlerThread autoAdHandlerThread;
    private Handler autoThreadHandler;
    private HandlerThread loadHandlerThread;
    private Handler loadThreadHandler;
    private ExecutorService mDownloadPool;
    private ExecutorService mDyCorePool;
    private HandlerThread mHandlerThread;
    private ExecutorService mHttpPool;
    private Handler mMainHandler;
    private ExecutorService mNormalPool;
    private ExecutorService mSinglePool;
    private Handler mThreadHandler;
    private HandlerThread refreshAdHandlerThread;
    private Handler refreshThreadHandler;
    private HandlerThread thresholdHandlerThread;
    private Handler thresholdThreadHandler;
    private HandlerThread volleyHandlerThread;
    private Handler volleyThreadHandler;

    static {
    }

    protected TPTaskManager() {
        this.mSinglePool = a.h("\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.mDownloadPool = a.h("\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.mNormalPool = a.b("\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.mDyCorePool = a.d(TaskUtil.getCPUProcessors(8), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.mHttpPool = a.d(4, "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.mMainHandler = new Handler(Looper.getMainLooper());
        b r2 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.mHandlerThread = r2;
        f.h(r2, "\u200bcom.tradplus.ads.base.common.TPTaskManager").start();
        this.mThreadHandler = new Handler(this.mHandlerThread.getLooper());
        b r3 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.volleyHandlerThread = r3;
        f.h(r3, "\u200bcom.tradplus.ads.base.common.TPTaskManager").start();
        this.volleyThreadHandler = new Handler(this.volleyHandlerThread.getLooper());
        b r4 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.thresholdHandlerThread = r4;
        f.h(r4, "\u200bcom.tradplus.ads.base.common.TPTaskManager").start();
        this.thresholdThreadHandler = new Handler(this.thresholdHandlerThread.getLooper());
        b r5 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.loadHandlerThread = r5;
        f.h(r5, "\u200bcom.tradplus.ads.base.common.TPTaskManager").start();
        this.loadThreadHandler = new Handler(this.loadHandlerThread.getLooper());
        b r6 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.refreshAdHandlerThread = r6;
        f.h(r6, "\u200bcom.tradplus.ads.base.common.TPTaskManager").start();
        this.refreshThreadHandler = new Handler(this.refreshAdHandlerThread.getLooper());
        b r7 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPTaskManager", "com.tradplus.ads.base.common.TPTaskManager#<init>");
        this.autoAdHandlerThread = r7;
        f.h(r7, "\u200bcom.tradplus.ads.base.common.TPTaskManager").start();
        this.autoThreadHandler = new Handler(this.autoAdHandlerThread.getLooper());
    }

    public static synchronized TPTaskManager getInstance() {
        monitor-enter(TPTaskManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        mInstance = new TPTaskManager();     // Catch: Throwable -> L10
    L7:
        TPTaskManager r1 = mInstance;     // Catch: Throwable -> L10
        monitor-exit(TPTaskManager.class);
        return r1;
    }

    public void downloadRun(Runnable r2) {
        this.mDownloadPool.execute(r2);
    }

    public void fastRun(Runnable r2) {
        this.mSinglePool.execute(r2);
    }

    public Handler getAutoThreadHandler() {
        return this.autoThreadHandler;
    }

    public Handler getLoadThreadHandler() {
        return this.loadThreadHandler;
    }

    public Handler getRefreshThreadHandler() {
        return this.refreshThreadHandler;
    }

    public Handler getThreadHandler() {
        return this.mThreadHandler;
    }

    public Handler getThresholdThreadHandler() {
        return this.thresholdThreadHandler;
    }

    public Handler getVolleyThreadHandler() {
        return this.volleyThreadHandler;
    }

    public void runDyCorePool(Runnable r2) {
        this.mDyCorePool.execute(r2);
    }

    public void runHttpOrCoreThread(int r2, Runnable r3) {
        if (2 != r2) goto L5;
    L8:
        getInstance().runHttpPool(r3);
        return;
    L5:
        if (3 == r2) goto L8;
        getInstance().runDyCorePool(r3);
    }

    public void runHttpPool(Runnable r2) {
        this.mHttpPool.execute(r2);
    }

    public void runNormalTask(Runnable r2) {
        this.mNormalPool.execute(r2);
    }

    public void runOnMainThread(Runnable r2) {
        this.mMainHandler.post(r2);
    }

    public void runOnMainThreadDelayed(Runnable r2, long r3) {
        this.mMainHandler.postDelayed(r2, r3);
    }
}
