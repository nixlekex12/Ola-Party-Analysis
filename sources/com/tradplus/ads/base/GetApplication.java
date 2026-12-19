package com.tradplus.ads.base;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class GetApplication {
    public GetApplication() {
    }

    private static Object getActivityThread() {
        Method r1 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);     // Catch: Exception -> L5
        r1.setAccessible(true);     // Catch: Exception -> L5
        return r1.invoke(null, new Object[0]);
    L8:
        return null;
    }

    public static Context getContext() {
        Object r0 = getActivityThread();     // Catch: Throwable -> L4
        return (Application) r0.getClass().getMethod("getApplication", new Class[0]).invoke(r0, new Object[0]);
    L4:
        return null;
    }
}
