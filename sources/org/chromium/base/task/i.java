package org.chromium.base.task;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
class i implements Executor {
    final ArrayDeque<Runnable> a;
    Runnable b;

    class a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ i b;

        a(i r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();     // Catch: Throwable -> L5
            this.b.a();
            return;
        L5:
            th = move-exception;
            this.b.a();
            throw th;
        }
    }

    i() {
        this.a = new ArrayDeque();
    }

    protected synchronized void a() {
        monitor-enter(this);
        Runnable r0 = this.a.poll();     // Catch: Throwable -> L8
        this.b = r0;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        AsyncTask.a.execute(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable r3) {
        monitor-enter(this);
        this.a.offer(new a(this, r3));     // Catch: Throwable -> L8
        if (this.b != null) goto L6;
        a();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
