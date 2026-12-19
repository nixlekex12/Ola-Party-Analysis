package com.bytedance.sdk.component.so.vG;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.threadpool.d;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends ThreadPoolExecutor {
    private int Jd;
    private int NB;
    private int icD;
    private final String pvs;
    private int sUS;
    private LinkedHashMap<String, com.bytedance.sdk.component.so.vG.pvs.pvs> so;
    private int vG;
    private boolean yiw;

    public static class pvs {
        private int Jd;
        private int Mxy;
        private long NB;
        private boolean Wyp;
        private int icD;
        private ThreadFactory kj;
        private String pvs;
        private BlockingQueue<Runnable> qh;
        private boolean sUS;
        private int so;
        private int vG;
        private TimeUnit yiw;

        public pvs() {
            this.pvs = "cache";
            this.icD = 4;
            this.vG = 100;
            this.NB = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            this.yiw = TimeUnit.MILLISECONDS;
            this.so = -1;
            this.Mxy = 20;
            this.qh = new PriorityBlockingQueue();
            this.kj = null;
        }

        static /* synthetic */ BlockingQueue Jd(pvs r0) {
            return r0.qh;
        }

        static /* synthetic */ int Mxy(pvs r0) {
            return r0.Mxy;
        }

        static /* synthetic */ ThreadFactory NB(pvs r0) {
            return r0.kj;
        }

        static /* synthetic */ boolean Wyp(pvs r0) {
            return r0.Wyp;
        }

        static /* synthetic */ long icD(pvs r2) {
            return r2.NB;
        }

        static /* synthetic */ int kj(pvs r0) {
            return r0.so;
        }

        static /* synthetic */ int pvs(pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ boolean qh(pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ String sUS(pvs r0) {
            return r0.pvs;
        }

        static /* synthetic */ int so(pvs r0) {
            return r0.Jd;
        }

        static /* synthetic */ TimeUnit vG(pvs r0) {
            return r0.yiw;
        }

        static /* synthetic */ int yiw(pvs r0) {
            return r0.vG;
        }

        public pvs Jd(int r1) {
            this.Mxy = r1;
            return this;
        }

        public pvs NB(int r1) {
            this.so = r1;
            return this;
        }

        public pvs icD(int r1) {
            this.vG = r1;
            return this;
        }

        public pvs icD(boolean r1) {
            this.Wyp = r1;
            return this;
        }

        public pvs pvs(int r1) {
            this.icD = r1;
            return this;
        }

        public pvs pvs(long r1) {
            this.NB = r1;
            return this;
        }

        public pvs pvs(String r1) {
            this.pvs = r1;
            return this;
        }

        public pvs pvs(boolean r1) {
            this.sUS = r1;
            return this;
        }

        public sUS pvs() {
            if (this.kj != null) goto L6;
            this.kj = new Jd(this.pvs);
        L6:
            if (this.icD >= 0) goto L9;
            this.icD = 8;
        L9:
            if (this.icD != 0) goto L12;
            this.qh = new SynchronousQueue();
        L12:
            if (this.qh != null) goto L15;
            this.qh = new LinkedBlockingQueue();
        L15:
            if (this.vG <= 100) goto L17;
            this.vG = 100;
        L17:
            int r0 = this.vG;
            int r2 = this.icD;
            if (r0 >= r2) goto L21;
            this.vG = r2;
        L21:
            if (this.Mxy >= 0) goto L24;
            this.Mxy = 20;
        L24:
            if (this.Mxy <= 100) goto L27;
            this.Mxy = 100;
        L27:
            return new sUS(this, null);
        }

        public pvs vG(int r1) {
            this.Jd = r1;
            return this;
        }
    }

    private sUS(pvs r9) {
        super(pvs.pvs(r9), Integer.MAX_VALUE, pvs.icD(r9), pvs.vG(r9), pvs.Jd(r9), d.d(pvs.NB(r9), "\u200bcom.bytedance.sdk.component.so.vG.sUS"));
        this.yiw = false;
        pvs.sUS(r9);
        pvs.pvs(r9);
        pvs.yiw(r9);
        pvs.icD(r9);
        pvs.so(r9);
        pvs.Mxy(r9);
        pvs.Wyp(r9);
        pvs.Jd(r9);
        this.pvs = pvs.sUS(r9);
        this.Jd = pvs.pvs(r9);
        this.NB = pvs.yiw(r9);
        this.sUS = pvs.so(r9);
        allowCoreThreadTimeOut(pvs.qh(r9));
        this.icD = pvs.kj(r9);
        this.vG = pvs.Mxy(r9);
        this.yiw = pvs.Wyp(r9);
        if (yiw() == false) goto L6;
        final int r5 = this.vG + 4;
        final float r3 = 0.75f;
        final boolean r4 = true;
        this.so = new AnonymousClass1(this, r5, r3, r4, r5);
        return;
    }

    /* synthetic */ sUS(pvs r1, AnonymousClass1 r2) {
        this(r1);
    }

    private void Jd() {
    L13:
        e = move-exception;
        e.getMessage();
        return;
    L3:
        if (this.Jd != 0) goto L6;
        return;
    L6:
        if (getCorePoolSize() >= this.NB) goto L18;
        int r0 = getQueue().size();     // Catch: Exception -> L13
        if (getActiveCount() >= this.Jd) goto L10;
        return;
    L10:
        if (r0 < this.sUS) goto L20;
        setCorePoolSize(this.NB);     // Catch: Exception -> L13
        return;
    L20:
        return;
    }

    private void NB() {
    L11:
        e = move-exception;
        e.getMessage();
        return;
    L3:
        if (this.Jd != 0) goto L6;
        return;
    L6:
        if (getCorePoolSize() > this.Jd) goto L8;
        return;
    L8:
        if (getQueue().size() != 0) goto L17;
        setCorePoolSize(this.Jd);     // Catch: Exception -> L11
        return;
    }

    private void pvs(icD r4) {
        LinkedHashMap<String, com.bytedance.sdk.component.so.vG.pvs.pvs> r0 = this.so;
        if (r0 == null) goto L19;
        com.bytedance.sdk.component.so.vG.pvs.pvs r1 = r0.get(r4.icD());
        if (r1 != null) goto L15;
        monitor-enter(r0);
        r1 = r0.get(r4.icD());     // Catch: Throwable -> L12
        if (r1 != null) goto L10;
        r1 = new com.bytedance.sdk.component.so.vG.pvs.pvs();     // Catch: Throwable -> L12
        r0.put(r4.icD(), r1);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L15:
        r1.pvs(r4);
        return;
    }

    private void sUS() {
        if (getCompletedTaskCount() <= this.icD) goto L9;
        NB r0 = vG.pvs();
        if (r0 == null) goto L7;
        r0.pvs(this);
    L7:
        this.icD = -1;
        return;
    }

    private boolean yiw() {
        if (this.icD <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r5, Throwable r6) {
        boolean r0 = r5 instanceof icD;
        if (r0 == false) goto L13;
        ((icD) r5).vG(SystemClock.elapsedRealtime());
    L11:
        e = move-exception;
        Ju.pvs("PAGThreadPoolExecutor", e.getMessage());
        goto L13
    L6:
        if (yiw() == false) goto L13;
        if (this.so == null) goto L13;
        pvs((icD) r5);     // Catch: Exception -> L11
        sUS();     // Catch: Exception -> L11
    L13:
        super.afterExecute(r5, r6);
        if (r0 == false) goto L16;
        icD r7 = (icD) r5;
        r7.icD();
        r7.pvs();
        r7.vG();
        r7.Jd();
        r7.NB();
    L16:
        NB();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread r4, Runnable r5) {
        if ((r5 instanceof icD) == false) goto L5;
        ((icD) r5).icD(SystemClock.elapsedRealtime());
    L5:
        super.beforeExecute(r4, r5);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable r4) {
        if ((r4 instanceof icD) == true) goto L6;
        final String r1 = "unknown";
        r4 = new AnonymousClass3(this, r1, r4);
    L6:
        if ("cache".equals(this.pvs) == true) goto L14;
        String r0 = Thread.currentThread().getName();
        if (TextUtils.isEmpty(r0) == true) goto L14;
        if (r0.startsWith(Jd.pvs(this.pvs)) == false) goto L14;
        com.bytedance.sdk.component.so.vG.pvs r2 = vG.icD();
        if (r2 == null) goto L14;
        r2.pvs(this, (icD) r4);
    L14:
        ((icD) r4).pvs(SystemClock.elapsedRealtime());
        super.execute(r4);
        Jd();
    }

    public String icD() {
        return this.pvs;
    }

    public LinkedHashMap<String, com.bytedance.sdk.component.so.vG.pvs.pvs> pvs() {
        return this.so;
    }

    public void pvs(pvs r3) {
    L9:
        th = move-exception;
        Ju.pvs("PAGThreadPoolExecutor", th.getMessage());
    L11:
        pvs.sUS(r3);
        pvs.pvs(r3);
        pvs.yiw(r3);
        pvs.icD(r3);
        pvs.so(r3);
        pvs.Mxy(r3);
        pvs.Wyp(r3);
        pvs.Jd(r3);
        return;
    L3:
        if (pvs.pvs(r3) >= 0) goto L5;
    L7:
        this.NB = pvs.yiw(r3);     // Catch: Throwable -> L9
        this.sUS = pvs.so(r3);     // Catch: Throwable -> L9
        allowCoreThreadTimeOut(pvs.qh(r3));     // Catch: Throwable -> L9
        this.icD = pvs.kj(r3);     // Catch: Throwable -> L9
        this.vG = pvs.Mxy(r3);     // Catch: Throwable -> L9
        this.yiw = pvs.Wyp(r3);     // Catch: Throwable -> L9
        goto L11
    L5:
        if (this.Jd == pvs.pvs(r3)) goto L7;
        int r0 = pvs.pvs(r3);     // Catch: Throwable -> L9
        this.Jd = r0;     // Catch: Throwable -> L9
        setCorePoolSize(r0);     // Catch: Throwable -> L9
        goto L7
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.pvs) == false) goto L5;
        return;
    L5:
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("aidl".equals(this.pvs) == false) goto L7;
        return Collections.emptyList();
    L7:
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r4) {
        r4.getClass();
        final RunnableFuture r0 = newTaskFor(r4, null);
        final int r1 = 6;
        if ((r4 instanceof icD) == false) goto L5;
        icD r5 = (icD) r4;
        r1 = r5.pvs();
        final String r6 = r5.icD();
    L6:
        if (r1 != 0) goto L8;
    L9:
        new RuntimeException();
    L10:
        execute(new AnonymousClass2(this, r1, r6, r0));
        return r0;
    L8:
        if (TextUtils.isEmpty(r6) == false) goto L10;
    L5:
        r6 = "";
        goto L6
    }

    public boolean vG() {
        return this.yiw;
    }
}
