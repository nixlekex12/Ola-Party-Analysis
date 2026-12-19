package androidx.room;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class w0 implements Executor {
    private final Executor a;
    private final ArrayDeque<Runnable> b;
    private Runnable c;

    class a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ w0 b;

        a(w0 r1, Runnable r2) {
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

    w0(@NonNull Executor r2) {
        this.b = new ArrayDeque();
        this.a = r2;
    }

    synchronized void a() {
        monitor-enter(this);
        Runnable r0 = this.b.poll();     // Catch: Throwable -> L8
        this.c = r0;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        this.a.execute(r0);     // Catch: Throwable -> L8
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
        this.b.offer(new a(this, r3));     // Catch: Throwable -> L8
        if (this.c != null) goto L6;
        a();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
