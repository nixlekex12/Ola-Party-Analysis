package com.yy.gslbsdk.thread;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.yy.gslbsdk.cache.DataCacheMgr;
import com.yy.gslbsdk.db.HostTB;
import com.yy.gslbsdk.protocol.f;
import com.yy.gslbsdk.util.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final enum AsynTaskMgr extends Enum<AsynTaskMgr> {
    private static final /* synthetic */ AsynTaskMgr[] $VALUES = null;
    public static final AsynTaskMgr INSTANCE = null;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private final AtomicBoolean mMonitorStarted;

    class a implements Runnable {
        final /* synthetic */ AsynTaskMgr a;

        a(AsynTaskMgr r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AsynTaskMgr.access$200(this.a).compareAndSet(false, true) == false) goto L6;
            com.yy.gslbsdk.flow.a.j().e();
            com.yy.gslbsdk.flow.a.j().f();
            com.yy.gslbsdk.flow.b.i().f();
            com.yy.gslbsdk.flow.b.i().e();
            return;
        }
    }

    private static class b extends Handler {
        public b(Looper r1) {
            super(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            super.handleMessage(r3);
            int r0 = r3.what;
            if (r0 != 1) goto L6;
            AsynTaskMgr.access$000(AsynTaskMgr.INSTANCE, r3.getData());
            return;
        L6:
            if (r0 != 2) goto L10;
            AsynTaskMgr.access$100(AsynTaskMgr.INSTANCE, r3.getData());
            return;
        }
    }

    static {
        AsynTaskMgr r0 = new AsynTaskMgr("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new AsynTaskMgr[]{r0};
    }

    private AsynTaskMgr(String r1, int r2) {
        super(r1, r2);
        this.mMonitorStarted = new AtomicBoolean(false);
    }

    static /* synthetic */ void access$000(AsynTaskMgr r0, Bundle r1) {
        r0.doUpdateHost(r1);
    }

    static /* synthetic */ void access$100(AsynTaskMgr r0, Bundle r1) {
        r0.doParseLocalDns(r1);
    }

    static /* synthetic */ AtomicBoolean access$200(AsynTaskMgr r0) {
        return r0.mMonitorStarted;
    }

    private void doParseLocalDns(Bundle r9) {
        String r10 = r9.getString("host");
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.length() == 0) goto L17;
        long r0 = System.currentTimeMillis();
        com.yy.gslbsdk.protocol.b r2 = f.a(r10);
        if (r2 == null) goto L13;
        com.yy.gslbsdk.device.b r4 = DataCacheMgr.INSTANCE.getCachedNetStatusInfo();
        r2.x(r4.c());
        com.yy.gslbsdk.protocol.b r5 = new com.yy.gslbsdk.protocol.b();
        if (com.yy.gslbsdk.control.a.l().k(com.yy.gslbsdk.util.c.a, r4, r10, r5) != 0) goto L12;
        r2.F(r5.p());
    L12:
        com.yy.gslbsdk.control.a.l().t(r2);
    L14:
        e.a("AsynTaskMgr", "parse local dns, timespent = " + (System.currentTimeMillis() - r0) + ", host = " + r10);
        return;
    L13:
        e.b("AsynTaskMgr", "local parse error");
        goto L14
    }

    private void doUpdateHost(Bundle r8) {
        if (r8 == null) goto L40;
        ArrayList<String> r0 = r8.getStringArrayList("hostList");
        boolean r9 = r8.getBoolean("isPre");
        if (r0 != null) goto L6;
        return;
    L6:
        if (com.yy.gslbsdk.util.c.a == null) goto L42;
        long r1 = System.currentTimeMillis();
        com.yy.gslbsdk.db.a r3 = com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a);
        Iterator<String> r2 = r0.iterator();
    L9:
        if (r2.hasNext() == false) goto L17;
        String r4 = r2.next();
        List<HostTB> r5 = r3.t(r4);
        if (r5.isEmpty() == true) goto L12;
        HostTB r6 = r5.get(0);
        r6.setInsertTime(r1);
        if (r6.getIsPre() != 0) goto L16;
        r6.setIsPre(r9 ? 1 : 0);
    L16:
        r3.B(r6);
        goto L9
    L12:
        HostTB r7 = new HostTB();
        r7.setHost(r4);
        r7.setInsertTime(r1);
        r7.setIsPre(r9 ? 1 : 0);
        r3.b(r7);
        goto L9
    L17:
        List<HostTB> r10 = r3.q();
        int r11 = r10.size();
        if (r11 <= com.yy.gslbsdk.util.c.j) goto L28;
        int r12 = r11 - 1;
    L20:
        if (r12 <= 0) goto L28;
        if (r10.get(r12).getIsPre() == 1) goto L27;
        e.a("AsynTaskMgr", "remove host " + r10.get(r12).getHost());
        r3.l(r10.get(r12));
        r11 = r11 + (-1);
        if (r11 <= com.yy.gslbsdk.util.c.j) goto L28;
    L27:
        r12 = r12 - 1;
    L28:
        r10.clear();
        return;
    L42:
        return;
    }

    public static AsynTaskMgr valueOf(String r1) {
        return (AsynTaskMgr) Enum.valueOf(AsynTaskMgr.class, r1);
    }

    public static AsynTaskMgr[] values() {
        return (AsynTaskMgr[]) $VALUES.clone();
    }

    public boolean isHandlerRunning() {
        return this.mHandlerThread.isAlive();
    }

    public boolean isMonitorRunning() {
        return this.mMonitorStarted.get();
    }

    public void parseLocalDns(String r4) {
        Message r0 = Message.obtain();
        r0.what = 2;
        Bundle r1 = new Bundle();
        r1.putString("host", r4);
        r0.setData(r1);
        this.mHandler.sendMessage(r0);
    }

    public void post(Runnable r2) {
        this.mHandler.post(r2);
    }

    public void postDelayed(Runnable r2, long r3) {
        this.mHandler.removeCallbacks(r2);
        this.mHandler.postDelayed(r2, r3);
    }

    public synchronized void start() {
        monitor-enter(this);
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("gslb_asyn_task", "\u200bcom.yy.gslbsdk.thread.AsynTaskMgr", "com.yy.gslbsdk.thread.AsynTaskMgr#start");     // Catch: Throwable -> L6
        this.mHandlerThread = r0;     // Catch: Throwable -> L6
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.yy.gslbsdk.thread.AsynTaskMgr").start();     // Catch: Throwable -> L6
        this.mHandler = new b(this.mHandlerThread.getLooper());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void startMonitors() {
        this.mHandler.postDelayed(new a(this), com.yy.gslbsdk.util.c.P);
    }

    public synchronized void stop() {
        monitor-enter(this);
        this.mHandlerThread.quit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void stopMonitors() {
        if (this.mMonitorStarted.compareAndSet(true, false) == false) goto L6;
        com.yy.gslbsdk.flow.a.j().A();
        com.yy.gslbsdk.flow.b.i().l();
        return;
    }

    public void updateHost(ArrayList<String> r4, boolean r5) {
        Message r0 = Message.obtain();
        r0.what = 1;
        Bundle r1 = new Bundle();
        r1.putStringArrayList("hostList", r4);
        r1.putBoolean("isPre", r5);
        r0.setData(r1);
        this.mHandler.sendMessage(r0);
    }
}
