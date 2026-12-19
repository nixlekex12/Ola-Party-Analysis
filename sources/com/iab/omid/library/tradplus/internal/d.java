package com.iab.omid.library.tradplus.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Application.ActivityLifecycleCallbacks {
    private boolean a;
    protected boolean b;
    private a c;

    public interface a {
        void a(boolean r1);
    }

    public d() {
    }

    private void a(boolean r2) {
        if (this.b == r2) goto L10;
        this.b = r2;
        if (this.a == false) goto L11;
        b(r2);
        a r0 = this.c;
        if (r0 == null) goto L12;
        r0.a(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    private boolean a() {
        if (b().importance != 100) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return true;
    L8:
        if (d() == true) goto L13;
        return false;
    L13:
        return true;
    L5:
        r0 = false;
        goto L6
    }

    public void a(@NonNull Context r2) {
        if ((r2 instanceof Application) == false) goto L6;
        ((Application) r2).registerActivityLifecycleCallbacks(this);
        return;
    }

    public void a(a r1) {
        this.c = r1;
    }

    @VisibleForTesting
    ActivityManager.RunningAppProcessInfo b() {
        ActivityManager.RunningAppProcessInfo r0 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r0);
        return r0;
    }

    protected void b(boolean r1) {
    }

    public boolean c() {
        return this.b;
    }

    protected boolean d() {
        return false;
    }

    public void e() {
        this.a = true;
        boolean r0 = a();
        this.b = r0;
        b(r0);
    }

    public void f() {
        this.a = false;
        this.c = null;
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
    public void onActivityResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r1) {
        a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r1) {
        a(a());
    }
}
