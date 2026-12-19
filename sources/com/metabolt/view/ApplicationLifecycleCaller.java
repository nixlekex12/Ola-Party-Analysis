package com.metabolt.view;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.metabolt.log.MetaBoltLog;
import java.lang.ref.WeakReference;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class ApplicationLifecycleCaller implements Application.ActivityLifecycleCallbacks {
    private HashSet<Activity> mActiveActivityStack;
    WeakReference<Application> mAppInstanceRef;
    UnityPlayerMgr mPlayer;
    Handler mUIHandler;

    public ApplicationLifecycleCaller(Application r2, UnityPlayerMgr r3) {
        this.mAppInstanceRef = new WeakReference(r2);
        this.mUIHandler = new Handler(r2.getMainLooper());
        this.mPlayer = r3;
        this.mActiveActivityStack = new HashSet();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
        this.mActiveActivityStack.remove(r3);
        MetaBoltLog.warn("UnityPlayerMgr", "Lifecycle " + r3 + " onActivityPaused");
        this.mPlayer.onUnityPlayerPaused();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r4) {
        this.mActiveActivityStack.add(r4);
        MetaBoltLog.warn("UnityPlayerMgr", "Lifecycle " + r4 + " onActivityResumed");
        this.mUIHandler.postDelayed(new AnonymousClass1(this), 1000);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r1) {
    }

    public void release() {
        this.mUIHandler = null;
        this.mAppInstanceRef = null;
        this.mPlayer = null;
        this.mActiveActivityStack.clear();
        this.mActiveActivityStack = null;
    }
}
