package com.yy.appbase.http.dns;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.u;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class GSLBDnsExecutor implements com.yy.gslbsdk.thread.b.e {
    private static int MAX_CONCURRENCY_TASKS;
    private AtomicInteger mCurrentActiveTasks;
    private ArrayList<GSLBDnsRunnable> mRunnablesToPost;

    private class GSLBDnsRunnable implements Runnable {
        private Runnable mRunnable;
        final /* synthetic */ GSLBDnsExecutor this$0;

        public GSLBDnsRunnable(GSLBDnsExecutor r1, Runnable r2) {
            this.this$0 = r1;
            this.mRunnable = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable r1 = this.mRunnable;     // Catch: Throwable -> L19
            if (r1 == null) goto L6;
            r1.run();     // Catch: Throwable -> L19
        L6:
            GSLBDnsExecutor.access$000(this.this$0, this);     // Catch: Throwable -> L19
            if (g.f == true) goto L9;
            return;
        L9:
            if (this.mRunnable == null) goto L26;
            GSLBDnsExecutor r2 = this.this$0;     // Catch: Throwable -> L19
            monitor-enter(r2);     // Catch: Throwable -> L19
            m.l("GSLBDnsExecutor", "onTaskFinished:" + this.mRunnable + "  RunnablesToPost" + GSLBDnsExecutor.access$100(this.this$0).size(), new Object[0]);     // Catch: Throwable -> L15
            monitor-exit(r2);     // Catch: Throwable -> L15
        L27:
            return;
        L15:
            th = move-exception;
            throw th;     // Catch: Throwable -> L19
        L26:
            return;
        L19:
            th = move-exception;
            GSLBDnsExecutor.access$000(this.this$0, this);
            m.l("GSLBDnsExecutor", "onTaskFinished:" + this.mRunnable + " error:" + th, new Object[0]);
            throw th;
        }
    }

    static {
        if (u.f() < 4) goto L5;
        int r0 = 12;
    L6:
        MAX_CONCURRENCY_TASKS = r0;
        return;
    L5:
        r0 = 8;
        goto L6
    }

    public GSLBDnsExecutor() {
        this.mCurrentActiveTasks = new AtomicInteger(0);
        this.mRunnablesToPost = new ArrayList(0);
    }

    static /* synthetic */ void access$000(GSLBDnsExecutor r0, GSLBDnsRunnable r1) {
        r0.onTaskFinished(r1);
    }

    static /* synthetic */ ArrayList access$100(GSLBDnsExecutor r0) {
        return r0.mRunnablesToPost;
    }

    private void executeNext() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.mRunnablesToPost.size() > 0) goto L6;
    L10:
        GSLBDnsRunnable r0 = null;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r0 == null) goto L20;
        com.yy.base.taskexecutor.u.q(r0);
        return;
    L20:
        return;
    L6:
        if (this.mCurrentActiveTasks.get() >= MAX_CONCURRENCY_TASKS) goto L10;
        r0 = this.mRunnablesToPost.get(0);     // Catch: Throwable -> L15
        this.mRunnablesToPost.remove(0);     // Catch: Throwable -> L15
        if (r0 == null) goto L11;
        this.mCurrentActiveTasks.incrementAndGet();     // Catch: Throwable -> L15
        goto L11
    }

    private void onTaskFinished(GSLBDnsRunnable r1) {
        this.mCurrentActiveTasks.decrementAndGet();
        executeNext();
    }

    @Override // com.yy.gslbsdk.thread.b.e
    public boolean addTask(Runnable r3) {
        monitor-enter(this);
        this.mRunnablesToPost.add(new GSLBDnsRunnable(this, r3));     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        executeNext();
        return true;
    L7:
        th = move-exception;
        throw th;
    }

    public int getActiveCount() {
        return this.mCurrentActiveTasks.get();
    }

    public int getPoolSize() {
        return 20;
    }

    public boolean isShutdown() {
        return false;
    }

    public boolean isTerminated() {
        return false;
    }

    public void shutdownNow(long r1) {
        monitor-enter(this);
        this.mRunnablesToPost.clear();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
