package com.applovin.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class q implements Application.ActivityLifecycleCallbacks {
    private final List a;
    private WeakReference b;
    private WeakReference c;

    public q(Context r3) {
        this.a = Collections.synchronizedList(new ArrayList());
        this.b = new WeakReference(null);
        this.c = new WeakReference(null);
        if ((r3 instanceof Activity) == false) goto L7;
        Activity r0 = (Activity) r3;
        this.b = new WeakReference(r0);
        if (r0.hasWindowFocus() == false) goto L7;
        this.c = this.b;
    L7:
        ((Application) r3.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    public Activity a() {
        return (Activity) this.c.get();
    }

    public void a(p r2) {
        this.a.add(r2);
    }

    public Activity b() {
        return (Activity) this.b.get();
    }

    public void b(p r2) {
        this.a.remove(r2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((p) r0.next()).onActivityCreated(r3, r4);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((p) r0.next()).onActivityDestroyed(r3);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
        this.c = new WeakReference(null);
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((p) r0.next()).onActivityPaused(r3);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
        WeakReference r0 = new WeakReference(r3);
        this.b = r0;
        this.c = r0;
        Iterator r1 = new ArrayList(this.a).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((p) r1.next()).onActivityResumed(r3);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((p) r0.next()).onActivitySaveInstanceState(r3, r4);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((p) r0.next()).onActivityStarted(r3);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        Iterator r0 = new ArrayList(this.a).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((p) r0.next()).onActivityStopped(r3);
        goto L4
    }
}
