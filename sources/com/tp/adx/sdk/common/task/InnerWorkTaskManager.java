package com.tp.adx.sdk.common.task;

import com.tp.adx.sdk.util.InnerLog;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class InnerWorkTaskManager {
    public static InnerWorkTaskManager c;
    public ExecutorService a;
    public ExecutorService b;

    public class a extends InnerWorker {
        public final /* synthetic */ long b;
        public final /* synthetic */ Runnable c;

        public a(InnerWorkTaskManager r1, long r2, Runnable r4) {
            this.b = r2;
            this.c = r4;
        }

        @Override // com.tp.adx.sdk.common.task.InnerWorker
        public void work() {
            Thread.sleep(this.b);     // Catch: InterruptedException -> L4
        L6:
            InnerLog.d("t", "thread-" + getID());
            this.c.run();
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
            goto L6
        }
    }

    public InnerWorkTaskManager() {
        this.a = null;
        this.b = null;
        this.a = com.yy.base.taskexecutor.hook.a.b("\u200bcom.tp.adx.sdk.common.task.InnerWorkTaskManager", "com.tp.adx.sdk.common.task.InnerWorkTaskManager#<init>");
    }

    public static InnerWorkTaskManager getInstance() {
        if (c != null) goto L6;
        c = new InnerWorkTaskManager();
    L6:
        return c;
    }

    public static void setInstance(InnerWorkTaskManager r0) {
        c = r0;
    }

    public void release() {
        this.a.shutdown();
    }

    public void run(InnerWorker r2) {
        run(r2, 2);
    }

    public void run(InnerWorker r3, int r4) {
        if (r4 != 2) goto L5;
        ExecutorService r5 = this.a;
    L12:
        r5.execute(r3);
        return;
    L5:
        if (r4 == 5) goto L8;
        return;
    L8:
        if (this.b != null) goto L10;
        this.b = com.yy.base.taskexecutor.hook.a.d(2, "\u200bcom.tp.adx.sdk.common.task.InnerWorkTaskManager", "com.tp.adx.sdk.common.task.InnerWorkTaskManager#run");
    L10:
        r5 = this.b;
        goto L12
    }

    public void run_proxy(Runnable r3) {
        run_proxyDelayed(r3, 0);
    }

    public void run_proxyDelayed(Runnable r4, long r5) {
        if (r4 == null) goto L5;
        a r0 = new a(this, r5, r4);
        r0.a = new Long(System.currentTimeMillis() / 1000).intValue();
        run(r0);
        return;
    }
}
