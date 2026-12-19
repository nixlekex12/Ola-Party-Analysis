package org.webrtc.audioengine;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes12.dex */
class AppBackgroundMonitor implements Application.ActivityLifecycleCallbacks {
    private AppBackgroundMonitorListener mAppBackgroundMonitorListener;
    private Application mApplication;
    private Runnable mCheck;
    private Context mContext;
    private WeakReference<Activity> mCurrentActivity;
    private Handler mHandler;
    private boolean mIsBackground;

    public AppBackgroundMonitor(Context r3, AppBackgroundMonitorListener r4) {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mCheck = null;
        this.mApplication = null;
        this.mContext = r3;
        this.mAppBackgroundMonitorListener = r4;
    }

    static /* synthetic */ void access$000(AppBackgroundMonitor r0, Activity r1) {
        r0.onActivityCeased(r1);
    }

    private void onActivityCeased(Activity r2) {
        if (this.mIsBackground == true) goto L15;
        WeakReference<Activity> r0 = this.mCurrentActivity;
        if (r0 != null) goto L7;
    L8:
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.isChangingConfigurations() == true) goto L18;
        AppBackgroundMonitorListener r3 = this.mAppBackgroundMonitorListener;
        if (r3 == null) goto L19;
        this.mIsBackground = true;
        r3.notifyAppBackground(true);
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (r2 == r0.get()) goto L8;
        return;
    }

    public void init() {
        Context r0 = this.mContext;
        if (r0 != null) goto L5;
    L7:
        this.mIsBackground = false;
        this.mCheck = null;
        this.mCurrentActivity = null;
        return;
    L5:
        if ((r0 instanceof Application) == false) goto L7;
        Application r1 = (Application) r0;
        this.mApplication = r1;
        r1.registerActivityLifecycleCallbacks(this);
        AudioManagerAndroid.doLog("[NotifyApplicationBackground]registerNotifyApplicationBackgound");
        goto L7
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r5) {
        if (r5.isChangingConfigurations() == true) goto L6;
        final WeakReference r0 = new WeakReference(r5);
        Handler r6 = this.mHandler;
        Runnable r1 = new AnonymousClass1(this, r0);
        this.mCheck = r1;
        r6.postDelayed(r1, 2000);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        this.mCurrentActivity = new WeakReference(r3);
        Runnable r0 = this.mCheck;
        if (r0 == null) goto L6;
        this.mHandler.removeCallbacks(r0);
    L6:
        if (this.mIsBackground == false) goto L14;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.isChangingConfigurations() == true) goto L16;
        AppBackgroundMonitorListener r4 = this.mAppBackgroundMonitorListener;
        if (r4 == null) goto L17;
        this.mIsBackground = false;
        r4.notifyAppBackground(false);
        return;
    L17:
        return;
    L16:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        Runnable r0 = this.mCheck;
        if (r0 == null) goto L5;
        this.mHandler.removeCallbacks(r0);
    L5:
        onActivityCeased(r3);
    }

    public void uninit() {
        if (this.mApplication == null) goto L6;
        Application r0 = (Application) this.mContext;
        this.mApplication = r0;
        r0.unregisterActivityLifecycleCallbacks(this);
        this.mApplication = null;
        AudioManagerAndroid.doLog("[NotifyApplicationBackground]unregisterNotifyApplicationBackgound");
        return;
    }
}
