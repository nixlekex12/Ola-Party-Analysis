package com.tp.adx.sdk.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class InnerTaskManager {
    public static InnerTaskManager g;
    public ExecutorService a;
    public ExecutorService b;
    public HandlerThread c;
    public Handler d;
    public ExecutorService e;
    public Handler f;

    public InnerTaskManager() {
        this.a = a.b("\u200bcom.tp.adx.sdk.common.InnerTaskManager", "com.tp.adx.sdk.common.InnerTaskManager#<init>");
        this.b = a.h("\u200bcom.tp.adx.sdk.common.InnerTaskManager", "com.tp.adx.sdk.common.InnerTaskManager#<init>");
        this.f = new Handler(Looper.getMainLooper());
        b r2 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tp.adx.sdk.common.InnerTaskManager", "com.tp.adx.sdk.common.InnerTaskManager#<init>");
        this.c = r2;
        f.h(r2, "\u200bcom.tp.adx.sdk.common.InnerTaskManager").start();
        this.d = new Handler(this.c.getLooper());
        this.e = a.d(4, "\u200bcom.tp.adx.sdk.common.InnerTaskManager", "com.tp.adx.sdk.common.InnerTaskManager#<init>");
    }

    public static synchronized InnerTaskManager getInstance() {
        monitor-enter(InnerTaskManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (g != null) goto L7;
        g = new InnerTaskManager();     // Catch: Throwable -> L10
    L7:
        InnerTaskManager r1 = g;     // Catch: Throwable -> L10
        monitor-exit(InnerTaskManager.class);
        return r1;
    }

    public void downloadRun(Runnable r2) {
        this.b.execute(r2);
    }

    public Handler getThreadHandler() {
        return this.d;
    }

    public void runHttpPool(Runnable r2) {
        this.e.execute(r2);
    }

    public void runNormalTask(Runnable r2) {
        this.a.execute(r2);
    }

    public void runOnMainThread(Runnable r2) {
        this.f.post(r2);
    }

    public void runOnMainThreadDelayed(Runnable r2, long r3) {
        this.f.postDelayed(r2, r3);
    }
}
