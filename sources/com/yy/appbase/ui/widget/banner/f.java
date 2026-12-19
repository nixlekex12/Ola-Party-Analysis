package com.yy.appbase.ui.widget.banner;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    private final Handler.Callback a;
    private final b b;
    private Lock c;

    @VisibleForTesting
    final a d;

    static class a {

        @Nullable
        a a;

        @Nullable
        a b;

        @NonNull
        final Runnable c;

        @NonNull
        final c d;

        @NonNull
        Lock e;

        public a(@NonNull Lock r2, @NonNull Runnable r3) {
            this.c = r3;
            this.e = r2;
            this.d = new c(new WeakReference(r3), new WeakReference(this));
        }

        public void a(@NonNull a r2) {
            this.e.lock();
            a r0 = this.a;     // Catch: Throwable -> L9
            if (r0 == null) goto L6;
            r0.b = r2;     // Catch: Throwable -> L9
        L6:
            r2.a = r0;     // Catch: Throwable -> L9
            this.a = r2;     // Catch: Throwable -> L9
            r2.b = this;     // Catch: Throwable -> L9
            this.e.unlock();
            return;
        L9:
            th = move-exception;
            this.e.unlock();
            throw th;
        }

        public c b() {
            this.e.lock();
            a r0 = this.b;     // Catch: Throwable -> L12
            if (r0 == null) goto L6;
            r0.a = this.a;     // Catch: Throwable -> L12
        L6:
            a r1 = this.a;     // Catch: Throwable -> L12
            if (r1 == null) goto L9;
            r1.b = r0;     // Catch: Throwable -> L12
        L9:
            this.b = null;     // Catch: Throwable -> L12
            this.a = null;     // Catch: Throwable -> L12
            this.e.unlock();
            return this.d;
        L12:
            th = move-exception;
            this.e.unlock();
            throw th;
        }

        @Nullable
        public c c(Runnable r3) {
            this.e.lock();
            a r0 = this.a;     // Catch: Throwable -> L14
        L4:
            if (r0 == null) goto L12;
            if (r0.c == r3) goto L7;
            r0 = r0.a;     // Catch: Throwable -> L14
            goto L4
        L7:
            c r4 = r0.b();     // Catch: Throwable -> L14
            this.e.unlock();
            return r4;
        L12:
            this.e.unlock();
            return null;
        L14:
            th = move-exception;
            this.e.unlock();
            throw th;
        }
    }

    private static class b extends Handler {
        private final WeakReference<Handler.Callback> a;

        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message r2) {
            WeakReference<Handler.Callback> r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            Handler.Callback r1 = r0.get();
            if (r1 != null) goto L8;
            return;
        L8:
            r1.handleMessage(r2);
        }
    }

    static class c implements Runnable {
        private final WeakReference<Runnable> a;
        private final WeakReference<a> b;

        c(WeakReference<Runnable> r1, WeakReference<a> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable r0 = this.a.get();
            a r1 = this.b.get();
            if (r1 == null) goto L5;
            r1.b();
        L5:
            if (r0 == null) goto L8;
            r0.run();
            return;
        }
    }

    public f() {
        ReentrantLock r0 = new ReentrantLock();
        this.c = r0;
        this.d = new a(r0, null);
        this.a = null;
        this.b = new b();
    }

    private c c(@NonNull Runnable r3) {
        if (r3 == null) goto L6;
        a r0 = new a(this.c, r3);
        this.d.a(r0);
        return r0.d;
    L6:
        throw new NullPointerException("Runnable can't be null");
    }

    public final boolean a(Runnable r2, long r3) {
        return this.b.postDelayed(c(r2), r3);
    }

    public final void b(Runnable r2) {
        c r3 = this.d.c(r2);
        if (r3 == null) goto L6;
        this.b.removeCallbacks(r3);
        return;
    }
}
