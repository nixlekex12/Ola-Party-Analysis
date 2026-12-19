package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class u implements e, com.bumptech.glide.load.data.d.a<Object> {
    private final e.a a;
    private final f<?> b;
    private int c;
    private int d;
    private com.bumptech.glide.load.c f;
    private List<com.bumptech.glide.load.model.n<File, ?>> g;
    private int h;
    private volatile com.bumptech.glide.load.model.n.a<?> i;
    private File j;
    private v k;

    u(f<?> r2, e.a r3) {
        this.d = -1;
        this.b = r2;
        this.a = r3;
    }

    private boolean b() {
        if (this.h >= this.g.size()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean a() {
        com.bumptech.glide.util.pool.b.a("ResourceCacheGenerator.startNext");
        List<com.bumptech.glide.load.c> r0 = this.b.c();     // Catch: Throwable -> L44
        boolean r2 = false;
        if (r0.isEmpty() == false) goto L8;
        com.bumptech.glide.util.pool.b.e();
        return false;
    L8:
        List<Class<?>> r1 = this.b.m();     // Catch: Throwable -> L44
        if (r1.isEmpty() == false) goto L17;
        if (File.class.equals(this.b.r()) == false) goto L15;
        com.bumptech.glide.util.pool.b.e();
        return false;
    L15:
        throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());     // Catch: Throwable -> L44
    L17:
        if (this.g != null) goto L19;
    L33:
        int r3 = this.d + 1;     // Catch: Throwable -> L44
        this.d = r3;     // Catch: Throwable -> L44
        if (r3 < r1.size()) goto L40;
        int r4 = this.c + 1;     // Catch: Throwable -> L44
        this.c = r4;     // Catch: Throwable -> L44
        if (r4 >= r0.size()) goto L37;
        this.d = 0;     // Catch: Throwable -> L44
        goto L40
    L37:
        com.bumptech.glide.util.pool.b.e();
        return false;
    L40:
        com.bumptech.glide.load.c r5 = r0.get(this.c);     // Catch: Throwable -> L44
        Class<?> r11 = r1.get(this.d);     // Catch: Throwable -> L44
        this.k = new v(this.b.b(), r5, this.b.p(), this.b.t(), this.b.f(), this.b.s(r11), r11, this.b.k());     // Catch: Throwable -> L44
        File r6 = this.b.d().b(this.k);     // Catch: Throwable -> L44
        this.j = r6;     // Catch: Throwable -> L44
        if (r6 == null) goto L17;
        this.f = r5;     // Catch: Throwable -> L44
        this.g = this.b.j(r6);     // Catch: Throwable -> L44
        this.h = 0;     // Catch: Throwable -> L44
        goto L17
    L19:
        if (b() == false) goto L33;
        this.i = null;     // Catch: Throwable -> L44
    L22:
        if (r2 == true) goto L31;
        if (b() == false) goto L31;
        List<com.bumptech.glide.load.model.n<File, ?>> r7 = this.g;     // Catch: Throwable -> L44
        int r8 = this.h;     // Catch: Throwable -> L44
        this.h = r8 + 1;     // Catch: Throwable -> L44
        this.i = r7.get(r8).a(this.j, this.b.t(), this.b.f(), this.b.k());     // Catch: Throwable -> L44
        if (this.i == null) goto L22;
        if (this.b.u(this.i.c.a()) == false) goto L22;
        this.i.c.c(this.b.l(), this);     // Catch: Throwable -> L44
        r2 = true;
    L31:
        com.bumptech.glide.util.pool.b.e();
        return r2;
    L44:
        th = move-exception;
        com.bumptech.glide.util.pool.b.e();
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        com.bumptech.glide.load.model.n.a<?> r0 = this.i;
        if (r0 == null) goto L6;
        r0.c.cancel();
        return;
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void d(Object r7) {
        this.a.d(this.f, r7, this.i.c, DataSource.RESOURCE_DISK_CACHE, this.k);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void onLoadFailed(@NonNull Exception r5) {
        this.a.b(this.k, r5, this.i.c, DataSource.RESOURCE_DISK_CACHE);
    }
}
