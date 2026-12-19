package com.opensource.svgaplayer.load;

/* JADX INFO: loaded from: classes4.dex */
public class e implements com.opensource.svgaplayer.cache.f<f> {
    private final boolean a;
    private final boolean b;
    private final f c;
    private final a d;
    private final com.opensource.svgaplayer.cache.a e;
    private int f;
    private boolean g;

    interface a {
        void b(com.opensource.svgaplayer.cache.a r1, e r2);
    }

    e(f r1, boolean r2, boolean r3, com.opensource.svgaplayer.cache.a r4, a r5) {
        this.c = (f) com.opensource.svgaplayer.utils.b.a(r1);
        this.a = r2;
        this.b = r3;
        this.e = r4;
        this.d = (a) com.opensource.svgaplayer.utils.b.a(r5);
    }

    @Override // com.opensource.svgaplayer.cache.f
    public synchronized void a() {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (this.f <= 0) goto L13;
        if (com.opensource.svgaplayer.d.l() == true) goto L11;
        com.opensource.svgaplayer.utils.log.d.b("SVGAResource", "Cannot recycle a resource while it is still acquired");     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L11:
        throw new IllegalStateException("Cannot recycle a resource while it is still acquired");     // Catch: Throwable -> L29
    L13:
        if (this.g == true) goto L15;
        this.g = true;     // Catch: Throwable -> L29
        if (this.b == true) goto L24;
    L27:
        monitor-exit(this);
        return;
    L24:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L26;
        com.opensource.svgaplayer.utils.log.d.e("SVGAResource", "recycle: " + this);     // Catch: Throwable -> L29
    L26:
        this.c.a();     // Catch: Throwable -> L29
        goto L27
    L15:
        if (com.opensource.svgaplayer.d.l() == true) goto L20;
        com.opensource.svgaplayer.utils.log.d.b("SVGAResource", "Cannot recycle a resource that has already been recycled");     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L20:
        throw new IllegalStateException("Cannot recycle a resource that has already been recycled");     // Catch: Throwable -> L29
    }

    synchronized void b() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.g == true) goto L6;
        this.f++;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L6:
        if (com.opensource.svgaplayer.d.l() == true) goto L11;
        com.opensource.svgaplayer.utils.log.d.b("SVGAResource", "Cannot acquire a recycled resource");     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L11:
        throw new IllegalStateException("Cannot acquire a recycled resource");     // Catch: Throwable -> L15
    }

    f c() {
        return this.c;
    }

    boolean d() {
        return this.a;
    }

    void e() {
        monitor-enter(this);
        int r0 = this.f;     // Catch: Throwable -> L20
        if (r0 <= 0) goto L6;
        boolean r1 = true;
        int r2 = r0 - 1;     // Catch: Throwable -> L20
        this.f = r2;     // Catch: Throwable -> L20
        if (r2 == 0) goto L16;
        r1 = false;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L20
        if (r1 == false) goto L24;
        this.d.b(this.e, this);
        return;
    L24:
        return;
    L6:
        if (com.opensource.svgaplayer.d.l() == true) goto L11;
        com.opensource.svgaplayer.utils.log.d.b("SVGAResource", "Cannot release a recycled or not yet acquired resource");     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return;
    L11:
        throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.opensource.svgaplayer.cache.f
    public int getSize() {
        return this.c.getSize();
    }

    public synchronized String toString() {
        monitor-enter(this);
        String r0 = "SVGAResource{key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", isMemoryCacheable=" + this.a + ", listener=" + this.d + ", resource=" + this.c + '}';     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
