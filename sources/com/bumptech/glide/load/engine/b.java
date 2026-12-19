package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b implements e, com.bumptech.glide.load.data.d.a<Object> {
    private final List<com.bumptech.glide.load.c> a;
    private final f<?> b;
    private final e.a c;
    private int d;
    private com.bumptech.glide.load.c f;
    private List<com.bumptech.glide.load.model.n<File, ?>> g;
    private int h;
    private volatile com.bumptech.glide.load.model.n.a<?> i;
    private File j;

    b(f<?> r2, e.a r3) {
        this(r2.c(), r2, r3);
    }

    b(List<com.bumptech.glide.load.c> r2, f<?> r3, e.a r4) {
        this.d = -1;
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    private boolean b() {
        if (this.h >= this.g.size()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean a() {
        com.bumptech.glide.util.pool.b.a("DataCacheGenerator.startNext");
    L31:
        boolean r1 = false;
        if (this.g != null) goto L6;
    L20:
        int r0 = this.d + 1;     // Catch: Throwable -> L28
        this.d = r0;     // Catch: Throwable -> L28
        if (r0 >= this.a.size()) goto L22;
        com.bumptech.glide.load.c r2 = this.a.get(this.d);     // Catch: Throwable -> L28
        c r3 = new c(r2, this.b.p());     // Catch: Throwable -> L28
        File r4 = this.b.d().b(r3);     // Catch: Throwable -> L28
        this.j = r4;     // Catch: Throwable -> L28
        if (r4 == null) goto L31;
        this.f = r2;     // Catch: Throwable -> L28
        this.g = this.b.j(r4);     // Catch: Throwable -> L28
        this.h = 0;     // Catch: Throwable -> L28
        goto L31
    L22:
        com.bumptech.glide.util.pool.b.e();
        return false;
    L6:
        if (b() == false) goto L20;
        this.i = null;     // Catch: Throwable -> L28
    L9:
        if (r1 == true) goto L18;
        if (b() == false) goto L18;
        List<com.bumptech.glide.load.model.n<File, ?>> r5 = this.g;     // Catch: Throwable -> L28
        int r6 = this.h;     // Catch: Throwable -> L28
        this.h = r6 + 1;     // Catch: Throwable -> L28
        this.i = r5.get(r6).a(this.j, this.b.t(), this.b.f(), this.b.k());     // Catch: Throwable -> L28
        if (this.i == null) goto L9;
        if (this.b.u(this.i.c.a()) == false) goto L9;
        this.i.c.c(this.b.l(), this);     // Catch: Throwable -> L28
        r1 = true;
    L18:
        com.bumptech.glide.util.pool.b.e();
        return r1;
    L28:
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
        this.c.d(this.f, r7, this.i.c, DataSource.DATA_DISK_CACHE, this.f);
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void onLoadFailed(@NonNull Exception r5) {
        this.c.b(this.f, r5, this.i.c, DataSource.DATA_DISK_CACHE);
    }
}
