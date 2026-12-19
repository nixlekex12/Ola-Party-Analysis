package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private static volatile Handler pvs;

    public so() {
    }

    public static Handler icD() {
        if (pvs != null) goto L15;
        monitor-enter(so.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(so.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public static Handler pvs() {
        return com.bytedance.sdk.component.so.pvs.pvs.pvs().icD();
    }
}
