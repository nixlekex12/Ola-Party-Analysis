package com.yy.appbase.component;

import android.os.SystemClock;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private long a;
    private final long b;
    private long c;
    private boolean d;
    private c e;

    /* JADX INFO: renamed from: com.yy.appbase.component.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0740a {
    }

    private class b implements Runnable {
        final /* synthetic */ a a;

        private b(a r1) {
            this.a = r1;
        }

        /* synthetic */ b(a r1, C0740a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = a.a(this.a) - SystemClock.elapsedRealtime();
            if (a.b(this.a) == false) goto L6;
            a.c(this.a).onCancel();
            return;
        L6:
            if (r0 > 0) goto L8;
            a.c(this.a).onFinish();
            return;
        L8:
            a.c(this.a).onTick(r0);
        }
    }

    public interface c {
        void onCancel();

        void onFinish();

        void onTick(long r1);
    }

    public a(long r3, long r5, c r7) {
        this.a = r3;
        this.c = SystemClock.elapsedRealtime() + this.a;
        this.b = r5;
        this.e = r7;
    }

    static /* synthetic */ long a(a r2) {
        return r2.c;
    }

    static /* synthetic */ boolean b(a r0) {
        return r0.d;
    }

    static /* synthetic */ c c(a r0) {
        return r0.e;
    }

    public final synchronized void d() {
        monitor-enter(this);
        this.d = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void e() {
        monitor-enter(this);
        this.d = false;     // Catch: Throwable -> L7
        u.V(this.b, new b(this, null));     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
