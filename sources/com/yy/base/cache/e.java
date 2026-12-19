package com.yy.base.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public class e<T> {
    private final com.yy.base.cache.lru.a<h, i<T>> a;
    private final com.yy.base.cache.lru.a<h, i<WeakReference<T>>> b;
    private final String c;
    private final long d;
    private final String e;
    private final ReentrantReadWriteLock f;
    private final c<T> g;
    private final int h;
    private final int i;
    private long j;
    private final Runnable k;
    private final Runnable l;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.g(this.a);
            com.yy.base.thread.c.f(4, e.e(this.a), 90000);
        }
    }

    class b implements Runnable {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.h(this.a);
            com.yy.base.thread.c.f(4, e.f(this.a), 270000);
        }
    }

    public static abstract class c<T> {
        public c() {
        }

        public boolean a(h r1, T r2) {
            return true;
        }

        public abstract T b(@NonNull h r1);

        public void c(@NonNull h r1, @NonNull i<T> r2) {
        }
    }

    private static class d {
        int a;

        private d() {
        }

        /* synthetic */ d(f r1) {
            this();
        }
    }

    public e(@NonNull g.a<T> r4) {
        this.f = new ReentrantReadWriteLock();
        this.j = System.currentTimeMillis();
        this.k = new a(this);
        this.l = new b(this);
        String r0 = r4.a.getName();
        this.c = r0;
        this.e = "JCache_" + r0;
        this.g = r4.b;
        this.d = r4.c;
        int r5 = r4.d;
        this.h = r5;
        int r1 = r5 * 8;
        this.i = r1;
        this.a = new com.yy.base.cache.lru.a(r5, 0.75f);
        this.b = new com.yy.base.cache.lru.a(r1, 0.6f);
        u();
    }

    public static /* synthetic */ void a(e r0, h r1, i r2) {
        r0.o(r1, r2);
    }

    public static /* synthetic */ void b(e r0, h r1, i r2) {
        r0.p(r1, r2);
    }

    public static /* synthetic */ boolean c(e r0, d r1, h r2, i r3) {
        return r0.r(r1, r2, r3);
    }

    public static /* synthetic */ boolean d(e r0, d r1, h r2, i r3) {
        return r0.q(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ Runnable e(e r0) {
        return r0.k;
    }

    static /* bridge */ /* synthetic */ Runnable f(e r0) {
        return r0.l;
    }

    static /* bridge */ /* synthetic */ void g(e r0) {
        r0.v();
    }

    static /* bridge */ /* synthetic */ void h(e r0) {
        r0.w();
    }

    @Nullable
    private i<T> l(@NonNull h r3, boolean r4) {
        i<WeakReference<T>> r0 = this.b.i(r3);
        if (r0 == null) goto L9;
        T r1 = r0.b.get();
        if (r1 == null) goto L7;
        i<T> r5 = new i(r3, r1);
    L12:
        if (r5 != null) goto L14;
        return null;
    L14:
        t(r3, r5);
        return r5;
    L7:
        if (r4 == false) goto L11;
        r5 = new i(r3, this.g.b(r3));
    L11:
        r5 = null;
        goto L12
    L9:
        if (r4 == false) goto L11;
        r5 = new i(r3, this.g.b(r3));
        goto L12
    }

    private /* synthetic */ void o(h r2, i r3) {
        this.g.c(r2, r3);
    }

    private /* synthetic */ void p(h r2, i r3) {
        this.g.c(r2, r3);
    }

    private /* synthetic */ boolean q(d r7, h r8, i r9) {
        if (j(r8, r9.b) == true) goto L5;
        return false;
    L5:
        this.a.i(r8);
        i<WeakReference<T>> r0 = new i(r8, new WeakReference(r9.b));
        r0.c = r9.c;
        int r10 = this.b.n();
        int r2 = this.b.g();
        if ((r10 + 1) <= r2) goto L8;
        int r11 = (int) (r2 * 1.5f);
        m.l(this.e, "trimHard weak resize: " + r11, new Object[0]);
        this.b.k(r11, 0.6f);
    L8:
        this.b.h(r8, r0);
        r7.a++;
        return true;
    }

    private /* synthetic */ boolean r(d r1, h r2, i r3) {
        if (((WeakReference) r3.b).get() != null) goto L6;
        this.b.i(r2);
        r1.a++;
        return true;
    L6:
        return false;
    }

    private void t(@NonNull h r5, @NonNull i<T> r6) {
        int r0 = this.a.n();
        int r1 = this.a.g();
        if ((r0 + 1) <= r1) goto L5;
        int r2 = (int) (r1 * 1.5f);
        m.l(this.e, "putToHard newHardMaxSize: " + r2, new Object[0]);
        this.a.k(r2, 0.75f);
    L5:
        this.a.h(r5, r6);
    }

    private void u() {
        com.yy.base.thread.c.f(4, this.k, 90000);
        com.yy.base.thread.c.f(4, this.l, 270000);
    }

    private void v() {
        this.f.writeLock().lock();
        int r3 = this.a.g();     // Catch: Throwable -> L16
        if (r3 > this.h) goto L7;
    L5:
        this.f.writeLock().unlock();
        return;
    L7:
        int r4 = this.a.n();     // Catch: Throwable -> L16
        int r5 = this.a.f();     // Catch: Throwable -> L16
        int r6 = (int) (r5 * 0.75f);     // Catch: Throwable -> L16
        int r8 = Math.min(r4 - r6, 1000);     // Catch: Throwable -> L16
        m.l(this.e, "trimHard maxTrimCount: " + r8 + ", trimThresholdSize: " + r6 + ", curSize: " + r4 + ", maxSize: " + r3, new Object[0]);     // Catch: Throwable -> L16
        if (r8 <= 0) goto L5;
        long r9 = System.currentTimeMillis();     // Catch: Throwable -> L16
        final d r7 = new d(null);     // Catch: Throwable -> L16
        int r10 = this.a.o(r8, new com.yy.base.cache.d(this, r7));     // Catch: Throwable -> L16
        int r11 = this.a.n();     // Catch: Throwable -> L16
        if (r11 > r6) goto L13;
        int r12 = Math.max(r5, this.h);     // Catch: Throwable -> L16
        m.l(this.e, "trimHard resize: " + r12, new Object[0]);     // Catch: Throwable -> L16
        this.a.k(r12, 0.75f);     // Catch: Throwable -> L16
    L13:
        m.l(this.e, "trimHard traverseTrimCount: " + r10 + ", realTrimCount: " + r7.a + ", trimThresholdSize: " + r6 + ", curSize: " + r11 + ", maxSize: " + this.a.g() + ", cost: " + (System.currentTimeMillis() - r9), new Object[0]);     // Catch: Throwable -> L16
        this.f.writeLock().unlock();
        return;
    L16:
        th = move-exception;
        this.f.writeLock().unlock();
        throw th;
    }

    private void w() {
        this.f.writeLock().lock();
        int r3 = this.b.g();     // Catch: Throwable -> L20
        if (r3 > this.i) goto L7;
    L5:
        this.f.writeLock().unlock();
        return;
    L7:
        int r4 = this.b.n();     // Catch: Throwable -> L20
        int r5 = this.b.f();     // Catch: Throwable -> L20
        int r6 = (int) (r5 * 0.75f);     // Catch: Throwable -> L20
        int r7 = Math.min(r4 - r6, AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L20
        m.l(this.e, "trimWeak maxTrimCount: " + r7 + ", trimThresholdSize: " + r6 + ", curSize: " + r4 + ", maxSize: " + r3, new Object[0]);     // Catch: Throwable -> L20
        long r8 = System.currentTimeMillis();     // Catch: Throwable -> L20
        if (r7 <= 0) goto L10;
    L14:
        this.j = r8;     // Catch: Throwable -> L20
        final d r9 = new d(null);     // Catch: Throwable -> L20
        int r10 = this.b.o(r7, new com.yy.base.cache.c(this, r9));     // Catch: Throwable -> L20
        int r11 = this.b.n();     // Catch: Throwable -> L20
        if (r11 > r6) goto L17;
        int r12 = Math.max(r5, this.i);     // Catch: Throwable -> L20
        m.l(this.e, "trimWeak resize: " + r12, new Object[0]);     // Catch: Throwable -> L20
        this.b.k(r12, 0.6f);     // Catch: Throwable -> L20
    L17:
        m.l(this.e, "trimWeak traverseTrimCount: " + r10 + ", realTrimCount: " + r9.a + ", trimThresholdSize: " + r6 + ", curSize: " + r11 + ", maxSize: " + this.b.g() + ", cost: " + (System.currentTimeMillis() - this.j), new Object[0]);     // Catch: Throwable -> L20
        this.f.writeLock().unlock();
        return;
    L10:
        if ((r8 - this.j) < 360000) goto L5;
        if (r4 <= 0) goto L5;
        r7 = r3 - r5;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        this.f.writeLock().unlock();
        throw th;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof e) == true) goto L7;
        return false;
    L7:
        return this.c.equals(((e) r2).c);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    @Nullable
    public i<T> i(@NonNull h r2, boolean r3) {
        this.f.readLock().lock();     // Catch: Throwable -> L15
        i<T> r0 = this.a.c(r2);     // Catch: Throwable -> L15
        if (r0 == null) goto L6;
        this.f.readLock().unlock();
        return r0;
    L6:
        this.f.readLock().unlock();
        this.f.writeLock().lock();     // Catch: Throwable -> L12
        i<T> r1 = this.a.c(r2);     // Catch: Throwable -> L12
        if (r1 != null) goto L10;
        r1 = l(r2, r3);     // Catch: Throwable -> L12
    L10:
        this.f.writeLock().unlock();
        return r1;
    L12:
        th = move-exception;
        this.f.writeLock().unlock();
        throw th;
    L15:
        th = move-exception;
        this.f.readLock().unlock();
        throw th;
    }

    protected boolean j(h r2, T r3) {
        return this.g.a(r2, r3);
    }

    public void k() {
        this.f.writeLock().lock();
        this.a.a();
        this.b.a();
        this.f.writeLock().unlock();
    }

    @NonNull
    public T m(@NonNull h r2) {
        return n(r2, true);
    }

    @Nullable
    public T n(@NonNull final h r8, boolean r9) {
        final i<T> r10 = i(r8, r9);
        if (r10 != null) goto L5;
        return null;
    L5:
        if (this.d == (-1)) goto L13;
        long r0 = System.currentTimeMillis();
        if ((r0 - r10.c) < this.d) goto L13;
        r10.c = r0;
        if (ThreadHookHelper.q(ThreadHookHelper.IThreadHookSwitcher.BoolKey.JCACHE_LOW) == false) goto L11;
        u.y(new com.yy.base.cache.a(this, r8, r10));
        goto L13
    L11:
        u.q(new com.yy.base.cache.b(this, r8, r10));
    L13:
        return r10.b;
    }

    @Nullable
    public T s(@NonNull h r3, @NonNull T r4) {
        this.f.readLock().lock();
        i<T> r0 = this.a.c(r3);
        if (r0 == null) goto L7;
        this.f.readLock().unlock();
    L6:
        return r0.b;
    L7:
        this.f.readLock().unlock();
        this.f.writeLock().lock();
        r0 = this.a.c(r3);
        if (r0 == null) goto L10;
        this.f.writeLock().unlock();
        goto L6
    L10:
        i<WeakReference<T>> r1 = this.b.i(r3);
        if (r1 != null) goto L15;
        i<T> r2 = new i(r3, r4);
    L13:
        t(r3, r2);
        this.f.writeLock().unlock();
        return null;
    L15:
        T r5 = r1.b.get();
        if (r5 != null) goto L18;
        r2 = new i(r3, r4);
        goto L13
    L18:
        t(r3, new i(r3, r5));
        this.f.writeLock().unlock();
        return r5;
    }
}
