package com.bytedance.sdk.component.so;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.yy.base.taskexecutor.threadpool.d;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class pvs extends ThreadPoolExecutor {
    private String pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.so.pvs$pvs, reason: collision with other inner class name */
    public static class C0219pvs {
        private TimeUnit Jd;
        private int Mxy;
        private int NB;
        private int icD;
        private String pvs;
        private BlockingQueue<Runnable> sUS;
        private RejectedExecutionHandler so;
        private long vG;
        private ThreadFactory yiw;

        public C0219pvs() {
            this.pvs = "io";
            this.icD = 1;
            this.vG = 30;
            this.Jd = TimeUnit.SECONDS;
            this.NB = Integer.MAX_VALUE;
            this.Mxy = 5;
        }

        public C0219pvs icD(int r1) {
            this.Mxy = r1;
            return this;
        }

        public C0219pvs pvs(int r1) {
            this.icD = r1;
            return this;
        }

        public C0219pvs pvs(long r1) {
            this.vG = r1;
            return this;
        }

        public C0219pvs pvs(String r1) {
            this.pvs = r1;
            return this;
        }

        public C0219pvs pvs(BlockingQueue<Runnable> r1) {
            this.sUS = r1;
            return this;
        }

        public C0219pvs pvs(RejectedExecutionHandler r1) {
            this.so = r1;
            return this;
        }

        public C0219pvs pvs(ThreadFactory r1) {
            this.yiw = r1;
            return this;
        }

        public C0219pvs pvs(TimeUnit r1) {
            this.Jd = r1;
            return this;
        }

        public pvs pvs() {
            if (this.yiw != null) goto L6;
            this.yiw = NB.pvs().createThreadFactory(this.Mxy, this.pvs);
        L6:
            if (this.so != null) goto L9;
            this.so = sUS.so();
        L9:
            if (this.sUS != null) goto L12;
            this.sUS = new LinkedBlockingQueue();
        L12:
            return new pvs(this.pvs, this.icD, this.NB, this.vG, this.Jd, this.sUS, this.yiw, this.so);
        }
    }

    public pvs(String r11, int r12, int r13, long r14, TimeUnit r16, BlockingQueue<Runnable> r17, ThreadFactory r18, RejectedExecutionHandler r19) {
        super(r12, r13, r14, r16, r17, d.d(r18, "\u200bcom.bytedance.sdk.component.so.pvs"), r19);
        this.pvs = r11;
    }

    private void pvs(Runnable r2) {
        super.execute(r2);     // Catch: Throwable -> L4 OutOfMemoryError -> L7
        return;
    L7:
        e = move-exception;
        pvs(r2, e);
        return;
    L4:
        th = move-exception;
        pvs(r2, th);
    }

    private void pvs(Runnable r1, OutOfMemoryError r2) {
        pvs(r1, r2);
    }

    private void pvs(Runnable r2, Throwable r3) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L11;
        r2.run();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        Ju.pvs("", "try exc failed", th);
        return;
    }

    private void pvs(BlockingQueue<Runnable> r2, int r3) {
        if (getCorePoolSize() == r3) goto L14;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.size() > 0) goto L16;
        setCorePoolSize(r3);     // Catch: Exception -> L9
        getCorePoolSize();     // Catch: Exception -> L9
        getMaximumPoolSize();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        e.getMessage();
        return;
    L16:
        return;
    }

    private void pvs(BlockingQueue<Runnable> r2, int r3, int r4) {
        if (getCorePoolSize() == r3) goto L14;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.size() < r4) goto L16;
        setCorePoolSize(r3);     // Catch: Exception -> L9
        getCorePoolSize();     // Catch: Exception -> L9
        getMaximumPoolSize();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        e.getMessage();
        return;
    L16:
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r4, Throwable r5) {
        super.afterExecute(r4, r5);
        if (sUS.yiw() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.pvs) == true) goto L31;
        BlockingQueue<Runnable> r6 = getQueue();
        if (r6 == null) goto L32;
        String r7 = this.pvs;
        r7.hashCode();
        byte r0 = -1;
        switch(r7.hashCode()) {
            case 3366: goto L20;
            case 107332: goto L16;
            case 2993840: goto L12;
            default: goto L23;
        };
    L23:
        switch(r0) {
            case 0: goto L28;
            case 1: goto L27;
            case 2: goto L25;
            default: goto L34;
        };
    L25:
        pvs(r6, 2);
        return;
    L27:
        pvs(r6, 4);
        return;
    L28:
        pvs(r6, 2);
        return;
    L34:
        return;
    L12:
        if (r7.equals("aidl") == false) goto L23;
        r0 = 2;
        goto L23
    L16:
        if (r7.equals("log") == false) goto L23;
        r0 = 1;
        goto L23
    L20:
        if (r7.equals("io") == false) goto L23;
        r0 = 0;
        goto L23
    L32:
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable r5) {
        if ((r5 instanceof so) == false) goto L5;
        pvs(new icD((so) r5, this));
    L7:
        if (sUS.yiw() == true) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(this.pvs) == true) goto L35;
        BlockingQueue<Runnable> r6 = getQueue();
        if (r6 == null) goto L36;
        String r0 = this.pvs;
        r0.hashCode();
        byte r1 = -1;
        switch(r0.hashCode()) {
            case 3366: goto L24;
            case 107332: goto L20;
            case 2993840: goto L16;
            default: goto L27;
        };
    L27:
        switch(r1) {
            case 0: goto L32;
            case 1: goto L31;
            case 2: goto L29;
            default: goto L38;
        };
    L29:
        pvs(r6, 5, 5);
        return;
    L31:
        pvs(r6, 8, 8);
        return;
    L32:
        pvs(r6, sUS.pvs + 2, getCorePoolSize() * 2);
        return;
    L38:
        return;
    L16:
        if (r0.equals("aidl") == false) goto L27;
        r1 = 2;
        goto L27
    L20:
        if (r0.equals("log") == false) goto L27;
        r1 = 1;
        goto L27
    L24:
        if (r0.equals("io") == false) goto L27;
        r1 = 0;
        goto L27
    L36:
        return;
    L35:
        return;
    L5:
        final String r2 = "unknown";
        pvs(new icD(new AnonymousClass1(this, r2, r5), this));
        goto L7
    }

    public String pvs() {
        return this.pvs;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.pvs) == false) goto L5;
        return;
    L5:
        if ("aidl".equals(this.pvs) == true) goto L10;
        super.shutdown();
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("io".equals(this.pvs) == true) goto L10;
        if ("aidl".equals(this.pvs) == true) goto L10;
        return super.shutdownNow();
    L10:
        return Collections.emptyList();
    }
}
