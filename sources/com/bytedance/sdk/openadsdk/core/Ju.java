package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class Ju {
    public static float Jd;
    public static long NB;
    public static AtomicBoolean icD;
    public static volatile boolean pvs;
    private static volatile int sUS;
    private static volatile Handler so;
    public static long vG;
    private static volatile HandlerThread yiw;

    static {
        icD = new AtomicBoolean(false);
        vG = 0;
        sUS = 0;
        Jd = 1.0f;
        so = null;
        b r0 = new b("csj_init_handle", 10, "\u200bcom.bytedance.sdk.openadsdk.core.Ju", "com.bytedance.sdk.openadsdk.core.Ju#<clinit>");
        yiw = r0;
        f.h(r0, "\u200bcom.bytedance.sdk.openadsdk.core.Ju").start();
        NB = System.currentTimeMillis();
    }

    public Ju() {
    }

    public static int Jd() {
        return sUS;
    }

    public static boolean NB() {
        if (Jd() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static Handler icD() {
        if (yiw != null) goto L5;
    L18:
        monitor-enter(Ju.class);
    L27:
        th = move-exception;
        throw th;
    L20:
        if (yiw != null) goto L22;
    L23:
        b r1 = new b("csj_init_handle", -1, "\u200bcom.bytedance.sdk.openadsdk.core.Ju", "com.bytedance.sdk.openadsdk.core.Ju#icD");     // Catch: Throwable -> L27
        yiw = r1;     // Catch: Throwable -> L27
        f.h(r1, "\u200bcom.bytedance.sdk.openadsdk.core.Ju").start();     // Catch: Throwable -> L27
        so = new Handler(yiw.getLooper());     // Catch: Throwable -> L27
    L24:
        monitor-exit(Ju.class);     // Catch: Throwable -> L27
    L26:
        return so;
    L22:
        if (yiw.isAlive() == true) goto L24;
    L5:
        if (yiw.isAlive() == false) goto L18;
        if (so != null) goto L26;
        monitor-enter(Ju.class);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (so != null) goto L13;
        so = new Handler(yiw.getLooper());     // Catch: Throwable -> L15
    L13:
        monitor-exit(Ju.class);     // Catch: Throwable -> L15
        goto L26
    }

    public static long pvs() {
        return NB;
    }

    public static void pvs(int r0) {
        sUS = r0;
    }

    public static void pvs(long r0) {
        NB = r0;
    }

    public static void sUS() {
        long r0 = SystemClock.elapsedRealtime();
        if ((r0 - vG) > 10000) goto L5;
        return;
    L5:
        vG = r0;
        final String r1 = "onSharedPreferenceChanged";
        com.bytedance.sdk.openadsdk.utils.ae.pvs(new AnonymousClass1(r1));
    }

    public static Handler vG() {
        return new Handler(Looper.getMainLooper());
    }
}
