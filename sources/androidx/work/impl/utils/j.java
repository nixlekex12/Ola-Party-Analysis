package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class j implements Executor {
    private final ArrayDeque<a> a;
    private final Executor b;
    private final Object c;
    private volatile Runnable d;

    static class a implements Runnable {
        final j a;
        final Runnable b;

        a(@NonNull j r1, @NonNull Runnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.run();     // Catch: Throwable -> L5
            this.a.b();
            return;
        L5:
            th = move-exception;
            this.a.b();
            throw th;
        }
    }

    public j(@NonNull Executor r1) {
        this.b = r1;
        this.a = new ArrayDeque();
        this.c = new Object();
    }

    public boolean a() {
        Object r0 = this.c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.a.isEmpty() == true) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    void b() {
        Object r0 = this.c;
        monitor-enter(r0);
        a r1 = this.a.poll();     // Catch: Throwable -> L9
        this.d = r1;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        this.b.execute(this.d);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        this.a.add(new a(this, r4));     // Catch: Throwable -> L9
        if (this.d != null) goto L7;
        b();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
