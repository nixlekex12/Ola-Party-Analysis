package com.yy.pushsvc.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import androidx.lifecycle.w;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.report.PushReporter;

/* JADX INFO: loaded from: classes10.dex */
public class ActivityLifecycleHelper implements l {
    private static volatile boolean isDestroy;
    private static volatile boolean isForeground;

    static {
    }

    public ActivityLifecycleHelper() {
    }

    public static /* synthetic */ void a() {
        lambda$setActivityLifecycleCallback$0();
    }

    public static boolean isDestroy() {
        return isDestroy;
    }

    public static boolean isForeground() {
        return isForeground;
    }

    private static /* synthetic */ void lambda$setActivityLifecycleCallback$0() {
        w.h().getLifecycle().a(new ActivityLifecycleHelper());
    }

    private void onAppBackground() {
        PushLog.inst().log("ActivityLifecycle onAppBackground");
        isForeground = false;
        onForegroundChange(false);
    }

    private void onAppDestroy() {
        PushLog.inst().log("ActivityLifecycle onAppDestroy");
        isDestroy = true;
    }

    private void onAppForeground() {
        PushLog.inst().log("ActivityLifecycle onAppForeground");
        isForeground = true;
        onForegroundChange(true);
    }

    private static void onForegroundChange(boolean r4) {
        PushReporter.getInstance().reportEvent(YYPush.getInstance().getContext(), "report_foreground_" + r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("ActivityLifecycleHelper.registerNetWorkChangeReceiver//erro=" + th);
    }

    public static void setActivityLifecycleCallback(Context r1) {
        PushThreadPool.getMainExecutor().execute(new a());
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r1, @NonNull Lifecycle.Event r2) {
        if (r2 != Lifecycle.Event.ON_START) goto L6;
        onAppForeground();
        return;
    L6:
        if (r2 != Lifecycle.Event.ON_STOP) goto L9;
        onAppBackground();
        return;
    L9:
        if (r2 != Lifecycle.Event.ON_DESTROY) goto L14;
        onAppDestroy();
        return;
    }
}
