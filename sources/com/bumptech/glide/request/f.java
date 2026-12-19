package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class f<R> implements d<R>, h<R> {
    private static final a l = null;
    private final int a;
    private final int b;
    private final boolean c;
    private final a d;

    @Nullable
    @GuardedBy
    private R f;

    @Nullable
    @GuardedBy
    private e g;

    @GuardedBy
    private boolean h;

    @GuardedBy
    private boolean i;

    @GuardedBy
    private boolean j;

    @Nullable
    @GuardedBy
    private GlideException k;

    @VisibleForTesting
    static class a {
        a() {
        }

        void a(Object r1) {
            r1.notifyAll();
        }

        void b(Object r1, long r2) throws InterruptedException {
            r1.wait(r2);
        }
    }

    static {
        l = new a();
    }

    public f(int r3, int r4) {
        this(r3, r4, true, l);
    }

    f(int r1, int r2, boolean r3, a r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    private synchronized R l(Long r6) throws ExecutionException, InterruptedException, TimeoutException {
        monitor-enter(this);
    L51:
        th = move-exception;
        throw th;
    L4:
        if (this.c == false) goto L9;
        if (isDone() == true) goto L9;
        m.a();     // Catch: Throwable -> L51
    L9:
        if (this.h == true) goto L50;
        if (this.j == true) goto L48;
        if (this.i == false) goto L18;
        R r7 = this.f;     // Catch: Throwable -> L51
        monitor-exit(this);
        return r7;
    L18:
        if (r6 != null) goto L21;
        this.d.b(this, 0);     // Catch: Throwable -> L51
    L29:
        if (Thread.interrupted() == true) goto L46;
        if (this.j == true) goto L44;
        if (this.h == true) goto L42;
        if (this.i == false) goto L40;
        R r8 = this.f;     // Catch: Throwable -> L51
        monitor-exit(this);
        return r8;
    L40:
        throw new TimeoutException();     // Catch: Throwable -> L51
    L42:
        throw new CancellationException();     // Catch: Throwable -> L51
    L44:
        throw new ExecutionException(this.k);     // Catch: Throwable -> L51
    L46:
        throw new InterruptedException();     // Catch: Throwable -> L51
    L21:
        if (r6.longValue() <= 0) goto L29;
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L51
        long r2 = r6.longValue() + r0;     // Catch: Throwable -> L51
    L24:
        if (isDone() == true) goto L29;
        if (r0 >= r2) goto L29;
        this.d.b(this, r2 - r0);     // Catch: Throwable -> L51
        r0 = System.currentTimeMillis();     // Catch: Throwable -> L51
        goto L24
    L48:
        throw new ExecutionException(this.k);     // Catch: Throwable -> L51
    L50:
        throw new CancellationException();     // Catch: Throwable -> L51
    }

    @Override // com.bumptech.glide.request.target.k
    @Nullable
    public synchronized e a() {
        monitor-enter(this);
        e r0 = this.g;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.k
    public void b(@NonNull com.bumptech.glide.request.target.j r1) {
    }

    @Override // com.bumptech.glide.request.h
    public /* synthetic */ boolean c(Object r1, Object r2, com.bumptech.glide.request.target.k r3, DataSource r4, boolean r5, s r6) {
        return g.b(this, r1, r2, r3, r4, r5, r6);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (isDone() == true) goto L6;
        this.h = true;     // Catch: Throwable -> L15
        this.d.a(this);     // Catch: Throwable -> L15
        e r1 = null;
        if (r3 == false) goto L11;
        e r4 = this.g;     // Catch: Throwable -> L15
        this.g = null;     // Catch: Throwable -> L15
        r1 = r4;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r1 == null) goto L14;
        r1.clear();
    L14:
        return true;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L15
        return false;
    }

    @Override // com.bumptech.glide.request.target.k
    public void d(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public synchronized void e(@NonNull R r1, @Nullable com.bumptech.glide.request.transition.f<? super R> r2) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.bumptech.glide.request.h
    public synchronized boolean f(@Nullable GlideException r1, Object r2, com.bumptech.glide.request.target.k<R> r3, boolean r4) {
        monitor-enter(this);
        this.j = true;     // Catch: Throwable -> L8
        this.k = r1;     // Catch: Throwable -> L8
        this.d.a(this);     // Catch: Throwable -> L8
        monitor-exit(this);
        return false;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.k
    public void g(@Nullable Drawable r1) {
    }

    @Override // java.util.concurrent.Future
    public R get() throws InterruptedException, ExecutionException {
        return l(null);
    L5:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // java.util.concurrent.Future
    public R get(long r1, @NonNull TimeUnit r3) throws InterruptedException, ExecutionException, TimeoutException {
        return l(Long.valueOf(r3.toMillis(r1)));
    }

    @Override // com.bumptech.glide.request.target.k
    public synchronized void h(@Nullable e r1) {
        monitor-enter(this);
        this.g = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.k
    public synchronized void i(@Nullable Drawable r1) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        monitor-enter(this);
        boolean r0 = this.h;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.h == false) goto L6;
    L11:
        boolean r0 = true;
    L12:
        monitor-exit(this);
        return r0;
    L6:
        if (this.i == true) goto L11;
        if (this.j == true) goto L11;
        r0 = false;
        goto L12
    }

    @Override // com.bumptech.glide.request.h
    public synchronized boolean j(R r1, Object r2, com.bumptech.glide.request.target.k<R> r3, DataSource r4, boolean r5) {
        monitor-enter(this);
        this.i = true;     // Catch: Throwable -> L8
        this.f = r1;     // Catch: Throwable -> L8
        this.d.a(this);     // Catch: Throwable -> L8
        monitor-exit(this);
        return false;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.target.k
    public void k(@NonNull com.bumptech.glide.request.target.j r3) {
        r3.f(this.a, this.b);
    }

    @Override // com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStop() {
    }

    public String toString() {
        String r0 = super.toString() + "[status=";
        monitor-enter(this);
        e r2 = null;
        if (this.h == false) goto L8;
        String r1 = "CANCELLED";
    L14:
        monitor-exit(this);     // Catch: Throwable -> L20
        if (r2 == null) goto L19;
        return r0 + r1 + ", request=[" + r2 + "]]";
    L19:
        return r0 + r1 + "]";
    L8:
        if (this.j == false) goto L11;
        r1 = "FAILURE";
        goto L14
    L11:
        if (this.i == false) goto L13;
        r1 = "SUCCESS";
        goto L14
    L13:
        r1 = "PENDING";
        r2 = this.g;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }
}
