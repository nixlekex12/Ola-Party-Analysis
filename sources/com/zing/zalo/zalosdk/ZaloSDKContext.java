package com.zing.zalo.zalosdk;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class ZaloSDKContext {
    private static Application application;
    private static ZaloSDKContext instance;
    private static final Object lock = null;

    static {
        lock = new Object();
    }

    private ZaloSDKContext() {
    }

    public static ZaloSDKContext getInstance() {
        Object r0 = lock;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (instance != null) goto L7;
        instance = new ZaloSDKContext();     // Catch: Throwable -> L10
    L7:
        ZaloSDKContext r1 = instance;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    public static void init(Application r0) {
        application = r0;
    }

    public Context getApplicationContext() {
        return application.getApplicationContext();
    }
}
