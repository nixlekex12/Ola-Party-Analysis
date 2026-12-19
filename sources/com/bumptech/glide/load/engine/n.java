package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class n<Z> implements t<Z> {
    private final boolean a;
    private final boolean b;
    private final t<Z> c;
    private final a d;
    private final com.bumptech.glide.load.c f;
    private int g;
    private boolean h;

    interface a {
        void c(com.bumptech.glide.load.c r1, n<?> r2);
    }

    n(t<Z> r1, boolean r2, boolean r3, com.bumptech.glide.load.c r4, a r5) {
        this.c = (t) com.bumptech.glide.util.l.d(r1);
        this.a = r2;
        this.b = r3;
        this.f = r4;
        this.d = (a) com.bumptech.glide.util.l.d(r5);
    }

    @Override // com.bumptech.glide.load.engine.t
    public synchronized void a() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.g > 0) goto L15;
        if (this.h == true) goto L13;
        this.h = true;     // Catch: Throwable -> L16
        if (this.b == false) goto L10;
        this.c.a();     // Catch: Throwable -> L16
    L10:
        monitor-exit(this);
        return;
    L13:
        throw new IllegalStateException("Cannot recycle a resource that has already been recycled");     // Catch: Throwable -> L16
    L15:
        throw new IllegalStateException("Cannot recycle a resource while it is still acquired");     // Catch: Throwable -> L16
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Class<Z> b() {
        return this.c.b();
    }

    synchronized void c() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.h == true) goto L9;
        this.g++;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L9:
        throw new IllegalStateException("Cannot acquire a recycled resource");     // Catch: Throwable -> L10
    }

    t<Z> d() {
        return this.c;
    }

    boolean e() {
        return this.a;
    }

    void f() {
        monitor-enter(this);
        int r0 = this.g;     // Catch: Throwable -> L15
        if (r0 <= 0) goto L14;
        boolean r1 = true;
        int r2 = r0 - 1;     // Catch: Throwable -> L15
        this.g = r2;     // Catch: Throwable -> L15
        if (r2 == 0) goto L9;
        r1 = false;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r1 == false) goto L19;
        this.d.c(this.f, this);
        return;
    L19:
        return;
    L14:
        throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.t
    @NonNull
    public Z get() {
        return this.c.get();
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.c.getSize();
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r0 = "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.f + ", acquired=" + this.g + ", isRecycled=" + this.h + ", resource=" + this.c + '}';     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
