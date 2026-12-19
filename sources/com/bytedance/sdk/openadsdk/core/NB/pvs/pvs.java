package com.bytedance.sdk.openadsdk.core.NB.pvs;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements Application.ActivityLifecycleCallbacks {
    private static volatile pvs pvs;
    private final icD icD;

    static {
    }

    private pvs(Application r1) {
        this.icD = icD.pvs(r1);
    }

    public static pvs pvs(Application r2) {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new pvs(r2);     // Catch: Throwable -> L11
        r2.registerActivityLifecycleCallbacks(pvs);     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r2) {
        icD r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r2) {
        icD r0 = this.icD;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public String pvs(String r2, long r3, int r5) {
        icD r0 = this.icD;
        if (r0 != null) goto L5;
        return "null";
    L5:
        return r0.pvs(r2, r3, r5);
    }
}
