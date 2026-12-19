package com.bytedance.sdk.component.so;

import com.yy.base.taskexecutor.hook.a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends NB {
    public static boolean Jd;
    private static volatile ThreadPoolExecutor Mxy;
    private static volatile ThreadPoolExecutor NB;
    private static volatile ThreadPoolExecutor Wyp;
    public static vG icD;
    public static final int pvs = 0;
    private static volatile ScheduledExecutorService qh;
    private static volatile ThreadPoolExecutor sUS;
    private static volatile ThreadPoolExecutor so;
    public static int vG;
    private static volatile ThreadPoolExecutor yiw;

    static {
        pvs = Runtime.getRuntime().availableProcessors();
        vG = 120;
        Jd = true;
    }

    public sUS() {
    }

    public static ExecutorService Jd() {
        if (so != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (so != null) goto L9;
        pvs r1 = new pvs.C0219pvs().pvs("log").icD(10).pvs(4).pvs(20).pvs(TimeUnit.SECONDS).pvs(new PriorityBlockingQueue()).pvs(so()).pvs(NB.pvs().createThreadFactory(10, "log")).pvs();     // Catch: Throwable -> L11
        so = r1;     // Catch: Throwable -> L11
        r1.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return so;
    }

    public static void Jd(so r1) {
        if (Wyp != null) goto L5;
        NB();
    L5:
        if (r1 != null) goto L7;
        return;
    L7:
        if (Wyp == null) goto L11;
        Wyp.execute(r1);
        return;
    }

    public static vG Mxy() {
        return icD;
    }

    public static ExecutorService NB() {
        if (Wyp != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (Wyp != null) goto L9;
        pvs r1 = new pvs.C0219pvs().pvs("aidl").icD(10).pvs(2).pvs(30).pvs(TimeUnit.SECONDS).pvs(new PriorityBlockingQueue()).pvs(so()).pvs(NB.pvs().createThreadFactory(10, "aidl")).pvs();     // Catch: Throwable -> L11
        Wyp = r1;     // Catch: Throwable -> L11
        r1.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return Wyp;
    }

    public static void NB(so r1) {
        if (yiw != null) goto L5;
        icD(5);
    L5:
        if (r1 != null) goto L7;
        return;
    L7:
        if (yiw == null) goto L11;
        yiw.execute(r1);
        return;
    }

    public static ExecutorService Wyp() {
        if (Mxy != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (Mxy != null) goto L9;
        pvs r1 = new pvs.C0219pvs().pvs("computation").pvs(3).icD(10).pvs(20).pvs(TimeUnit.SECONDS).pvs(new PriorityBlockingQueue()).pvs(so()).pvs(NB.pvs().createThreadFactory(10, "computation")).pvs();     // Catch: Throwable -> L11
        Mxy = r1;     // Catch: Throwable -> L11
        r1.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return Mxy;
    }

    public static ExecutorService icD() {
        if (NB != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (NB != null) goto L9;
        NB = new pvs.C0219pvs().pvs("init").pvs(0).icD(10).pvs(5).pvs(TimeUnit.SECONDS).pvs(new SynchronousQueue()).pvs(so()).pvs(NB.pvs().createThreadFactory(10, "init")).pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return NB;
    }

    public static ExecutorService icD(int r4) {
        if (yiw != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (yiw != null) goto L9;
        pvs r5 = new pvs.C0219pvs().pvs("ad").pvs(2).icD(r4).pvs(20).pvs(TimeUnit.SECONDS).pvs(new LinkedBlockingQueue()).pvs(so()).pvs(NB.pvs().createThreadFactory(r4, "ad")).pvs();     // Catch: Throwable -> L11
        yiw = r5;     // Catch: Throwable -> L11
        r5.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return yiw;
    }

    public static void icD(so r1) {
        if (sUS != null) goto L6;
        vG();
    L6:
        if (sUS == null) goto L9;
        sUS.execute(r1);
        return;
    }

    public static void icD(so r0, int r1) {
        if (r0 == null) goto L4;
        r0.setPriority(r1);
    L4:
        vG(r0);
    }

    public static ExecutorService pvs(int r4) {
        if (sUS != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sUS != null) goto L9;
        pvs r5 = new pvs.C0219pvs().pvs("io").pvs(2).icD(r4).pvs(20).pvs(TimeUnit.SECONDS).pvs(new LinkedBlockingQueue()).pvs(so()).pvs(NB.pvs().createThreadFactory(r4, "io")).pvs();     // Catch: Throwable -> L11
        sUS = r5;     // Catch: Throwable -> L11
        r5.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return sUS;
    }

    public static void pvs(so r1) {
        if (NB != null) goto L5;
        icD();
    L5:
        if (r1 != null) goto L7;
        return;
    L7:
        if (NB == null) goto L11;
        NB.execute(r1);
        return;
    }

    public static void pvs(so r0, int r1) {
        icD(r0);
    }

    public static void pvs(so r1, int r2, int r3) {
        if (sUS != null) goto L5;
        pvs(r3);
    L5:
        if (r1 != null) goto L7;
        return;
    L7:
        if (sUS == null) goto L11;
        r1.setPriority(r2);
        sUS.execute(r1);
        return;
    }

    public static void pvs(vG r0) {
        icD = r0;
    }

    public static void pvs(boolean r0) {
        Jd = r0;
    }

    public static ScheduledExecutorService sUS() {
        if (qh != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (qh != null) goto L9;
        qh = a.k(NB.pvs().createThreadFactory(5, "scheduled"), "\u200bcom.bytedance.sdk.component.so.sUS", "com.bytedance.sdk.component.so.sUS#sUS");     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return qh;
    }

    public static RejectedExecutionHandler so() {
        return new AnonymousClass1();
    }

    public static ExecutorService vG() {
        return pvs(10);
    }

    public static void vG(int r0) {
        vG = r0;
    }

    public static void vG(so r1) {
        if (so != null) goto L5;
        Jd();
    L5:
        if (r1 != null) goto L7;
        return;
    L7:
        if (so == null) goto L11;
        so.execute(r1);
        return;
    }

    public static void vG(so r0, int r1) {
        if (r0 == null) goto L4;
        r0.setPriority(r1);
    L4:
        Jd(r0);
    }

    public static boolean yiw() {
        return Jd;
    }
}
