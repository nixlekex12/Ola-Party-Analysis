package com.facebook.ads.internal.util.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class ANActivityLifecycleCallbacksListener implements Application.ActivityLifecycleCallbacks {
    public static final int ACTIVITY_CREATED = 1;
    public static final int ACTIVITY_DESTROYED = 6;
    public static final int ACTIVITY_PAUSED = 4;
    public static final int ACTIVITY_RESUMED = 3;
    public static final int ACTIVITY_STARTED = 2;
    public static final int ACTIVITY_STOPPED = 5;

    @Nullable
    private static ANActivityLifecycleCallbacksListener sANActivityLifecycleCallbacksListener;
    private static final Map<Activity, Integer> sActivityStateMap = null;

    static {
        sActivityStateMap = Collections.synchronizedMap(new WeakHashMap());
    }

    public ANActivityLifecycleCallbacksListener() {
    }

    @Nullable
    public static synchronized ANActivityLifecycleCallbacksListener getANActivityLifecycleCallbacksListener() {
        monitor-enter(ANActivityLifecycleCallbacksListener.class);
        ANActivityLifecycleCallbacksListener r1 = sANActivityLifecycleCallbacksListener;     // Catch: Throwable -> L7
        monitor-exit(ANActivityLifecycleCallbacksListener.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static void registerActivityCallbacks(Context r2) {
        Context r3 = r2.getApplicationContext();
        monitor-enter(ANActivityLifecycleCallbacksListener.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if ((r3 instanceof Application) == true) goto L7;
    L9:
        monitor-exit(ANActivityLifecycleCallbacksListener.class);     // Catch: Throwable -> L11
        return;
    L7:
        if (sANActivityLifecycleCallbacksListener != null) goto L9;
        ANActivityLifecycleCallbacksListener r1 = new ANActivityLifecycleCallbacksListener();     // Catch: Throwable -> L11
        sANActivityLifecycleCallbacksListener = r1;     // Catch: Throwable -> L11
        ((Application) r3).registerActivityLifecycleCallbacks(r1);     // Catch: Throwable -> L11
        goto L9
    }

    public static void unregisterActivityCallbacks(Context r2) {
        Context r3 = r2.getApplicationContext();
        monitor-enter(ANActivityLifecycleCallbacksListener.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if ((r3 instanceof Application) == false) goto L7;
        ((Application) r3).unregisterActivityLifecycleCallbacks(sANActivityLifecycleCallbacksListener);     // Catch: Throwable -> L9
        sANActivityLifecycleCallbacksListener = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(ANActivityLifecycleCallbacksListener.class);     // Catch: Throwable -> L9
    }

    public Map<Activity, Integer> getActivityStateMap() {
        return sActivityStateMap;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r2, Bundle r3) {
        sActivityStateMap.put(r2, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
        sActivityStateMap.put(r3, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
        sActivityStateMap.put(r3, 4);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
        sActivityStateMap.put(r3, 3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        sActivityStateMap.put(r3, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        sActivityStateMap.put(r3, 5);
    }
}
