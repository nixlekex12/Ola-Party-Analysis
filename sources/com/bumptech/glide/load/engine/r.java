package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class r<Z> implements t<Z>, com.bumptech.glide.util.pool.a.f {
    private static final androidx.core.util.e<r<?>> f = null;
    private final com.bumptech.glide.util.pool.c a;
    private t<Z> b;
    private boolean c;
    private boolean d;

    class a implements com.bumptech.glide.util.pool.a.d<r<?>> {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.a.d
        public /* bridge */ /* synthetic */ r<?> a() {
            return b();
        }

        public r<?> b() {
            return new r();
        }
    }

    static {
        f = com.bumptech.glide.util.pool.a.d(20, new a());
    }

    r() {
        this.a = com.bumptech.glide.util.pool.c.a();
    }

    private void c(t<Z> r2) {
        this.d = false;
        this.c = true;
        this.b = r2;
    }

    @NonNull
    static <Z> r<Z> d(t<Z> r1) {
        r<Z> r0 = (r) com.bumptech.glide.util.l.d(f.a());
        r0.c(r1);
        return r0;
    }

    private void e() {
        this.b = null;
        f.b(this);
    }

    @Override // com.bumptech.glide.load.engine.t
    public synchronized void a() {
        monitor-enter(this);
        this.a.c();     // Catch: Throwable -> L8
        this.d = true;     // Catch: Throwable -> L8
        if (this.c == true) goto L6;
        this.b.a();     // Catch: Throwable -> L8
        e();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<Z> b() {
        return this.b.b();
    }

    @Override // com.bumptech.glide.util.pool.a.f
    @NonNull
    public com.bumptech.glide.util.pool.c f() {
        return this.a;
    }

    synchronized void g() {
        monitor-enter(this);
        this.a.c();     // Catch: Throwable -> L12
        if (this.c == false) goto L11;
        this.c = false;     // Catch: Throwable -> L12
        if (this.d == false) goto L8;
        a();     // Catch: Throwable -> L12
    L8:
        monitor-exit(this);
        return;
    L11:
        throw new IllegalStateException("Already unlocked");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Z get() {
        return this.b.get();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.b.getSize();
    }
}
