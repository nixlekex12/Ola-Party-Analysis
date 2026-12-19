package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Window;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements Application.ActivityLifecycleCallbacks {
    public static long icD;
    public static boolean pvs;
    public static long vG;
    private final LinkedList<Activity> IP;
    private final AtomicBoolean Jd;
    private volatile WeakReference<Activity> Ju;
    private int Mxy;
    private final RunnableC0259pvs NB;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.pvs>> Wyp;
    private Handler kj;
    private HandlerThread qh;
    private final Jd sUS;
    private final icD so;
    private final vG yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    class Jd implements Runnable {
        final /* synthetic */ pvs pvs;

        Jd(pvs r1) {
            this.pvs = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.Ju.icD().removeMessages(1001);
            if (com.bytedance.sdk.openadsdk.core.mnm.pvs() != null) goto L5;
            return;
        L5:
            com.bytedance.sdk.openadsdk.core.sUS.pvs.icD();
        }
    }

    public class NB implements Runnable {
        private boolean Jd;
        private long icD;
        final /* synthetic */ pvs pvs;
        private long vG;

        public NB(pvs r1, long r2, long r4, boolean r6) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r4;
            this.Jd = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.Jd == false) goto L5;
            com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs(this.icD / 1000, this.vG / 1000);
        L5:
            pvs.icD(this.pvs);
        }
    }

    private static class icD implements Runnable {
        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().sR().pvs() == false) goto L5;
            return;
        L5:
            if (com.bytedance.sdk.component.utils.mnm.so(com.bytedance.sdk.openadsdk.core.mnm.pvs()) == false) goto L9;
            com.bytedance.sdk.openadsdk.icD.pvs.Jd.pvs(com.bytedance.sdk.openadsdk.core.qh.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()));
            return;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.pvs$pvs, reason: collision with other inner class name */
    static class RunnableC0259pvs implements Runnable {
        RunnableC0259pvs() {
        }

        @Override // java.lang.Runnable
        public void run() {
            final String r1 = "reportPvFromBackGround";
            ae.vG(new AnonymousClass1(this, r1));
        }
    }

    class vG implements Runnable {
        final /* synthetic */ pvs pvs;

        vG(pvs r1) {
            this.pvs = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit() == false) goto L6;
            Handler r0 = com.bytedance.sdk.openadsdk.core.Ju.icD();
            Message r1 = Message.obtain(r0, pvs.pvs(this.pvs));
            r1.what = 1001;
            r0.sendMessageDelayed(r1, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            return;
        }
    }

    static {
    }

    public pvs() {
        this.Jd = new AtomicBoolean(false);
        this.NB = new RunnableC0259pvs();
        this.sUS = new Jd(this);
        this.yiw = new vG(this);
        this.so = new icD(null);
        this.Mxy = 0;
        this.Wyp = new CopyOnWriteArrayList();
        this.qh = null;
        this.kj = null;
        this.IP = new LinkedList();
        vG();
    }

    private void Jd() {
        com.bytedance.sdk.openadsdk.icD.pvs.pvs.pvs();
    }

    static /* synthetic */ void icD(pvs r0) {
        r0.Jd();
    }

    static /* synthetic */ RunnableC0259pvs pvs(pvs r0) {
        return r0.NB;
    }

    private void pvs(Runnable r4) {
        if (this.qh.isAlive() == true) goto L5;
        vG();
    L5:
        this.kj.postDelayed(r4, 1000);
    }

    private void vG() {
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("lifecycle", 10, "\u200bcom.bytedance.sdk.openadsdk.utils.pvs", "com.bytedance.sdk.openadsdk.utils.pvs#vG");
        this.qh = r0;
        f.h(r0, "\u200bcom.bytedance.sdk.openadsdk.utils.pvs").start();
        this.kj = new Handler(this.qh.getLooper());
    }

    public Activity icD() {
        if (this.IP.isEmpty() == false) goto L5;
        return null;
    L5:
        return this.IP.getFirst();
    }

    public boolean icD(com.bytedance.sdk.component.adexpress.pvs r2) {
        WeakReference r0 = new WeakReference(r2);
        return this.Wyp.remove(r0);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
        this.IP.addFirst(r1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r4) {
        if (this.Wyp == null) goto L17;
        if (this.Wyp.size() <= 0) goto L17;
        Iterator<WeakReference<com.bytedance.sdk.component.adexpress.pvs>> r0 = this.Wyp.iterator();
    L8:
        if (r0.hasNext() == false) goto L17;
        WeakReference<com.bytedance.sdk.component.adexpress.pvs> r1 = r0.next();
        if (r1 == null) goto L8;
        if (r1.get() == null) goto L8;
        r1.get().pvs(r4);     // Catch: Throwable -> L15
    L17:
        if (this.Ju != null) goto L19;
    L21:
        this.IP.remove(r4);
        return;
    L19:
        if (this.Ju.get() != r4) goto L21;
        this.Ju = null;
        goto L21
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r1) {
        int r2 = this.Mxy - 1;
        this.Mxy = r2;
        if (r2 >= 0) goto L6;
        this.Mxy = 0;
    L6:
        if (ApmHelper.isIsInit() == false) goto L9;
        pvs(this.yiw);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
        pvs(this.sUS);
        if (pvs == true) goto L5;
        icD = System.currentTimeMillis();
        pvs = true;
    L5:
        this.Ju = new WeakReference(r3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r2) {
        this.Mxy++;
        this.kj.removeCallbacks(this.so);
        if (this.Jd.get() == false) goto L5;
        pvs(this.so);
    L5:
        this.Jd.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r8) {
        if (this.Mxy > 0) goto L6;
        this.Jd.set(true);
    L6:
        if (pvs() == false) goto L8;
        pvs = false;
        com.bytedance.sdk.openadsdk.core.Ju.icD.set(false);
        vG = System.currentTimeMillis();
        pvs(this.so);
    L8:
        pvs(new NB(this, icD, vG, pvs()));
    }

    public void pvs(com.bytedance.sdk.component.adexpress.pvs r2) {
        WeakReference<com.bytedance.sdk.component.adexpress.pvs> r0 = new WeakReference(r2);
        this.Wyp.add(r0);
    }

    public boolean pvs() {
        return this.Jd.get();
    }

    public boolean pvs(boolean r2) {
        if (this.Ju != null) goto L5;
        return r2;
    L5:
        Activity r0 = this.Ju.get();
        if (r0 != null) goto L8;
        return r2;
    L8:
        Window r1 = r0.getWindow();
        if (r1 != null) goto L12;
        return r2;
    L12:
        return r1.getDecorView().hasWindowFocus();
    }
}
