package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class mnm {
    private static volatile vA<com.bytedance.sdk.openadsdk.icD.pvs> icD = null;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context pvs = null;
    private static int vG = -1;

    private static class pvs {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application pvs;

        static {
            Object r1 = icD();     // Catch: Throwable -> L5
            pvs = (Application) r1.getClass().getMethod("getApplication", new Class[0]).invoke(r1, new Object[0]);     // Catch: Throwable -> L5
            com.bytedance.sdk.component.utils.Ju.pvs("MyApplication", "application get success");     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("MyApplication", "application get failed", th);
        }

        private static Object icD() {
            Method r1 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);     // Catch: Throwable -> L5
            r1.setAccessible(true);     // Catch: Throwable -> L5
            return r1.invoke(null, new Object[0]);
        L5:
            th = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
            return null;
        }

        @Nullable
        public static Application pvs() {
            return pvs;
        }
    }

    static {
    }

    public mnm() {
    }

    public static com.bytedance.sdk.openadsdk.core.settings.sUS Jd() {
        return com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj();
    }

    public static com.bytedance.sdk.openadsdk.Wyp.vG.icD NB() {
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == true) goto L7;
        return com.bytedance.sdk.openadsdk.Wyp.vG.vG.pvs();
    L7:
        return com.bytedance.sdk.openadsdk.icD.pvs.Jd.pvs();
    }

    public static int icD() {
        if (vG >= 0) goto L8;
        Context r0 = pvs();
        if (r0 == null) goto L8;
        vG = ViewConfiguration.get(r0).getScaledTouchSlop();
    L8:
        return vG;
    }

    public static Context pvs() {
        if (pvs != null) goto L6;
        pvs(null);
    L6:
        return pvs;
    }

    public static void pvs(Context r2) {
        if (pvs == null) goto L5;
        return;
    L5:
        monitor-enter(mnm.class);
    L19:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L17;
        if (r2 == null) goto L24;
        pvs = r2;     // Catch: Throwable -> L19
        Context r3 = r2.getApplicationContext();     // Catch: Throwable -> L19
        if (r3 == null) goto L12;
        pvs = r3;     // Catch: Throwable -> L19
    L12:
        monitor-exit(mnm.class);     // Catch: Throwable -> L19
        return;
    L24:
        Application r4 = pvs.pvs();     // Catch: Throwable -> L23
        if (r4 == null) goto L17;
        pvs = r4;     // Catch: Throwable -> L23
    L17:
        monitor-exit(mnm.class);     // Catch: Throwable -> L19
    }

    public static vA<com.bytedance.sdk.openadsdk.icD.pvs> vG() {
        if (icD != null) goto L15;
        monitor-enter(mnm.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new cR(pvs);     // Catch: Throwable -> L11
    L9:
        monitor-exit(mnm.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }
}
