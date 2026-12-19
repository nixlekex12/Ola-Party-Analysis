package com.bytedance.sdk.component.sUS.pvs.yiw;

import android.os.Handler;
import android.os.HandlerThread;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static volatile Handler icD = null;
    private static volatile HandlerThread pvs = null;
    private static int vG = 3000;

    static {
        b r0 = new b("csj_ad_log", 10, "\u200bcom.bytedance.sdk.component.sUS.pvs.yiw.pvs", "com.bytedance.sdk.component.sUS.pvs.yiw.pvs#<clinit>");
        pvs = r0;
        f.h(r0, "\u200bcom.bytedance.sdk.component.sUS.pvs.yiw.pvs").start();
    }

    public pvs() {
    }

    public static int icD() {
        if (vG > 0) goto L6;
        vG = 3000;
    L6:
        return vG;
    }

    public static Handler pvs() {
        if (pvs != null) goto L5;
    L18:
        monitor-enter(pvs.class);
    L27:
        th = move-exception;
        throw th;
    L20:
        if (pvs != null) goto L22;
    L23:
        b r1 = new b("csj_init_handle", -1, "\u200bcom.bytedance.sdk.component.sUS.pvs.yiw.pvs", "com.bytedance.sdk.component.sUS.pvs.yiw.pvs#pvs");     // Catch: Throwable -> L27
        pvs = r1;     // Catch: Throwable -> L27
        f.h(r1, "\u200bcom.bytedance.sdk.component.sUS.pvs.yiw.pvs").start();     // Catch: Throwable -> L27
        icD = new Handler(pvs.getLooper());     // Catch: Throwable -> L27
    L24:
        monitor-exit(pvs.class);     // Catch: Throwable -> L27
    L26:
        return icD;
    L22:
        if (pvs.isAlive() == true) goto L24;
    L5:
        if (pvs.isAlive() == false) goto L18;
        if (icD != null) goto L26;
        monitor-enter(pvs.class);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (icD != null) goto L13;
        icD = new Handler(pvs.getLooper());     // Catch: Throwable -> L15
    L13:
        monitor-exit(pvs.class);     // Catch: Throwable -> L15
        goto L26
    }
}
