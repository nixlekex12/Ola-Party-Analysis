package org.cocos2dx.lib.common;

import android.os.Handler;
import android.os.Looper;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes12.dex */
public class YYRtExecutor {
    private static final Handler mHandler = null;
    private static volatile Handler mWorkHandler;

    static {
        mHandler = new Handler(Looper.getMainLooper());
    }

    public YYRtExecutor() {
    }

    private static Handler getWorkThread() {
        if (mWorkHandler != null) goto L15;
        monitor-enter(YYRtExecutor.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mWorkHandler != null) goto L9;
        b r1 = new b("yyrt-work", "\u200borg.cocos2dx.lib.common.YYRtExecutor", "org.cocos2dx.lib.common.YYRtExecutor#getWorkThread");     // Catch: Throwable -> L11
        f.h(r1, "\u200borg.cocos2dx.lib.common.YYRtExecutor").start();     // Catch: Throwable -> L11
        mWorkHandler = new Handler(r1.getLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(YYRtExecutor.class);     // Catch: Throwable -> L11
    L15:
        return mWorkHandler;
    }

    public static boolean isInMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    public static void postDelay(long r1, Runnable r3) {
        mHandler.postDelayed(r3, r1);
    }

    public static void postToMain(Runnable r1) {
        mHandler.post(r1);
    }

    public static void postToMain(Runnable r1, long r2) {
        mHandler.postDelayed(r1, r2);
    }

    public static void postToWorkThread(Runnable r1) {
        getWorkThread().post(r1);
    }

    public static void runInMainThread(Runnable r1) {
        if (isInMainThread() == false) goto L5;
        r1.run();
        return;
    L5:
        postToMain(r1);
    }
}
