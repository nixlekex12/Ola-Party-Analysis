package com.tp.adx.sdk.common;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class GlobalInner {
    public static GlobalInner d;
    public WeakReference<Activity> a;
    public Context b;
    public String c;

    public GlobalInner() {
    }

    public static GlobalInner getInstance() {
        if (d != null) goto L15;
        monitor-enter(GlobalInner.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new GlobalInner();     // Catch: Throwable -> L11
    L9:
        monitor-exit(GlobalInner.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    public Activity getActivity() {
        WeakReference<Activity> r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public Context getContext() {
        if (this.b != null) goto L17;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L17;
        Application r0 = null;
        Method r2 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);     // Catch: Throwable -> L9 Exception -> L11
        r2.setAccessible(true);     // Catch: Throwable -> L9 Exception -> L11
        Object r3 = r2.invoke(null, new Object[0]);     // Catch: Throwable -> L9 Exception -> L11
    L12:
        r0 = (Application) r3.getClass().getMethod("getApplication", new Class[0]).invoke(r3, new Object[0]);     // Catch: Throwable -> L9
    L15:
        this.b = r0;
    L11:
        r3 = null;
    L9:
        th = move-exception;
        th.printStackTrace();
    L17:
        return this.b;
    }

    public String getWxAppId() {
        return this.c;
    }

    public synchronized void refreshContext(Context r2) {
        monitor-enter(this);
        if (r2 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        this.b = r2.getApplicationContext();     // Catch: Throwable -> L11
        if ((r2 instanceof Activity) == false) goto L9;
        this.a = new WeakReference((Activity) r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void setWxAppId(String r1) {
        this.c = r1;
    }
}
