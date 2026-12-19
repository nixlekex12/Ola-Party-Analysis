package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class a {

    @Nullable
    private androidx.sqlite.db.k a;

    @NonNull
    private final Handler b;

    @Nullable
    Runnable c;

    @NonNull
    final Object d;
    final long e;

    @NonNull
    final Executor f;

    @GuardedBy
    int g;

    @GuardedBy
    long h;

    @Nullable
    @GuardedBy
    androidx.sqlite.db.j i;
    private boolean j;
    private final Runnable k;

    @NonNull
    final Runnable l;

    /* JADX INFO: renamed from: androidx.room.a$a, reason: collision with other inner class name */
    class RunnableC0084a implements Runnable {
        final /* synthetic */ a a;

        RunnableC0084a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.a;
            r0.f.execute(r0.l);
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a.d;
            monitor-enter(r0);
            long r1 = SystemClock.uptimeMillis();     // Catch: Throwable -> L27
            a r3 = this.a;     // Catch: Throwable -> L27
            if ((r1 - r3.h) >= r3.e) goto L9;
            monitor-exit(r0);     // Catch: Throwable -> L27
            return;
        L9:
            if (r3.g == 0) goto L12;
            monitor-exit(r0);     // Catch: Throwable -> L27
            return;
        L12:
            Runnable r2 = r3.c;     // Catch: Throwable -> L27
            if (r2 == null) goto L26;
            r2.run();     // Catch: Throwable -> L27
            androidx.sqlite.db.j r4 = this.a.i;     // Catch: Throwable -> L27
            if (r4 != null) goto L17;
        L23:
            monitor-exit(r0);     // Catch: Throwable -> L27
            return;
        L17:
            if (r4.isOpen() == false) goto L23;
            this.a.i.close();     // Catch: IOException -> L20 Throwable -> L27
        L22:
            this.a.i = null;     // Catch: Throwable -> L27
            goto L23
        L20:
            e = move-exception;
            androidx.room.util.e.a(e);     // Catch: Throwable -> L27
            goto L22
        L26:
            throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");     // Catch: Throwable -> L27
        L27:
            th = move-exception;
            throw th;
        }
    }

    a(long r4, @NonNull TimeUnit r6, @NonNull Executor r7) {
        this.b = new Handler(Looper.getMainLooper());
        this.c = null;
        this.d = new Object();
        this.g = 0;
        this.h = SystemClock.uptimeMillis();
        this.j = false;
        this.k = new RunnableC0084a(this);
        this.l = new b(this);
        this.e = r6.toMillis(r4);
        this.f = r7;
    }

    public void a() throws IOException {
        Object r0 = this.d;
        monitor-enter(r0);
        this.j = true;     // Catch: Throwable -> L11
        androidx.sqlite.db.j r1 = this.i;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        r1.close();     // Catch: Throwable -> L11
    L8:
        this.i = null;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void b() {
        Object r0 = this.d;
        monitor-enter(r0);
        int r1 = this.g;     // Catch: Throwable -> L17
        if (r1 <= 0) goto L16;
        int r2 = r1 - 1;     // Catch: Throwable -> L17
        this.g = r2;     // Catch: Throwable -> L17
        if (r2 == 0) goto L9;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L9:
        if (this.i != null) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L12:
        this.b.postDelayed(this.k, this.e);     // Catch: Throwable -> L17
        goto L13
    L16:
        throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Nullable
    public <V> V c(@NonNull androidx.arch.core.util.a<androidx.sqlite.db.j, V> r2) {
        V r3 = r2.apply(e());     // Catch: Throwable -> L5
        b();
        return r3;
    L5:
        th = move-exception;
        b();
        throw th;
    }

    @Nullable
    public androidx.sqlite.db.j d() {
        Object r0 = this.d;
        monitor-enter(r0);
        androidx.sqlite.db.j r1 = this.i;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public androidx.sqlite.db.j e() {
        Object r0 = this.d;
        monitor-enter(r0);
        this.b.removeCallbacks(this.k);     // Catch: Throwable -> L22
        this.g++;     // Catch: Throwable -> L22
        if (this.j == true) goto L21;
        androidx.sqlite.db.j r1 = this.i;     // Catch: Throwable -> L22
        if (r1 != null) goto L9;
    L13:
        androidx.sqlite.db.k r2 = this.a;     // Catch: Throwable -> L22
        if (r2 == null) goto L19;
        androidx.sqlite.db.j r3 = r2.z();     // Catch: Throwable -> L22
        this.i = r3;     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return r3;
    L19:
        throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");     // Catch: Throwable -> L22
    L9:
        if (r1.isOpen() == false) goto L13;
        androidx.sqlite.db.j r4 = this.i;     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return r4;
    L21:
        throw new IllegalStateException("Attempting to open already closed database.");     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    public void f(@NonNull androidx.sqlite.db.k r2) {
        if (this.a == null) goto L6;
        Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
        return;
    L6:
        this.a = r2;
    }

    public boolean g() {
        return !this.j;
    }

    public void h(Runnable r1) {
        this.c = r1;
    }
}
