package com.snapchat.kit.sdk.core.metrics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
class b implements Application.ActivityLifecycleCallbacks {

    @Nullable
    private WeakReference<Activity> a;
    private final ScheduledExecutorService b;
    private final List<a> c;

    b(ScheduledExecutorService r1) {
        this.b = r1;
        this.c = new ArrayList();
    }

    public void a(Context r1) {
        ((Application) r1.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    void a(a r2) {
        this.c.add(r2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r2) {
        WeakReference<Activity> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 != r0.get()) goto L10;
        this.a = null;
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r2) {
        this.a = new WeakReference(r2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        WeakReference<Activity> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 != r0.get()) goto L13;
        Iterator<a> r4 = this.c.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        a r1 = r4.next();
        this.b.execute(r1.c());
        goto L9
    L14:
        return;
    }
}
