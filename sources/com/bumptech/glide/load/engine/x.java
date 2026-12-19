package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class x implements e, e.a {
    private final f<?> a;
    private final e.a b;
    private volatile int c;
    private volatile b d;
    private volatile Object f;
    private volatile com.bumptech.glide.load.model.n.a<?> g;
    private volatile c h;

    class a implements com.bumptech.glide.load.data.d.a<Object> {
        final /* synthetic */ com.bumptech.glide.load.model.n.a a;
        final /* synthetic */ x b;

        a(x r1, com.bumptech.glide.load.model.n.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void d(@Nullable Object r3) {
            if (this.b.g(this.a) == false) goto L6;
            this.b.h(this.a, r3);
            return;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void onLoadFailed(@NonNull Exception r3) {
            if (this.b.g(this.a) == false) goto L6;
            this.b.i(this.a, r3);
            return;
        }
    }

    x(f<?> r1, e.a r2) {
        this.a = r1;
        this.b = r2;
    }

    private boolean e(Object r11) throws IOException {
        com.bumptech.glide.util.g.b();
        boolean r1 = true;
        com.bumptech.glide.load.data.e<T> r12 = this.a.o(r11);     // Catch: Throwable -> L14
        Object r3 = r12.a();     // Catch: Throwable -> L14
        d r5 = new d(this.a.q(r3), r3, this.a.k());     // Catch: Throwable -> L14
        c r4 = new c(this.g.a, this.a.p());     // Catch: Throwable -> L14
        com.bumptech.glide.load.engine.cache.a r6 = this.a.d();     // Catch: Throwable -> L14
        r6.a(r4, r5);     // Catch: Throwable -> L14
        com.bumptech.glide.util.m.u("SourceGenerator", 2);     // Catch: Throwable -> L14
        if (r6.b(r4) == null) goto L9;
        this.h = r4;     // Catch: Throwable -> L14
        this.d = new b(Collections.singletonList(this.g.a), this.a, this);     // Catch: Throwable -> L14
        this.g.c.b();
        return true;
    L9:
        com.bumptech.glide.util.m.u("SourceGenerator", 3);     // Catch: Throwable -> L14
        this.b.d(this.g.a, r12.a(), this.g.c, this.g.c.getDataSource(), this.g.a);     // Catch: Throwable -> L12
        return false;
    L12:
        th = th;
    L16:
        if (r1 == true) goto L18;
        this.g.c.b();
    L18:
        throw th;
    L14:
        th = th;
        r1 = false;
        goto L16
    }

    private boolean f() {
        if (this.c >= this.a.g().size()) goto L5;
        return true;
    L5:
        return false;
    }

    private void j(com.bumptech.glide.load.model.n.a<?> r4) {
        this.g.c.c(this.a.l(), new a(this, r4));
    }

    @Override // com.bumptech.glide.load.engine.e
    public boolean a() {
        if (this.f == null) goto L10;
        Object r0 = this.f;
        this.f = null;
        if (e(r0) == true) goto L10;
        return true;
    L8:
        com.bumptech.glide.util.m.u("SourceGenerator", 3);
    L10:
        if (this.d != null) goto L12;
    L14:
        this.d = null;
        this.g = null;
        boolean r1 = false;
    L15:
        if (r1 == true) goto L25;
        if (f() == false) goto L25;
        List<com.bumptech.glide.load.model.n.a<?>> r2 = this.a.g();
        int r3 = this.c;
        this.c = r3 + 1;
        this.g = r2.get(r3);
        if (this.g == null) goto L15;
        if (this.a.e().c(this.g.c.getDataSource()) == true) goto L24;
        if (this.a.u(this.g.c.a()) == false) goto L15;
    L24:
        j(this.g);
        r1 = true;
    L25:
        return r1;
    L12:
        if (this.d.a() == false) goto L14;
        return true;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void b(com.bumptech.glide.load.c r2, Exception r3, com.bumptech.glide.load.data.d<?> r4, DataSource r5) {
        this.b.b(r2, r3, r4, this.g.c.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.e
    public void cancel() {
        com.bumptech.glide.load.model.n.a<?> r0 = this.g;
        if (r0 == null) goto L6;
        r0.c.cancel();
        return;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d(com.bumptech.glide.load.c r7, Object r8, com.bumptech.glide.load.data.d<?> r9, DataSource r10, com.bumptech.glide.load.c r11) {
        this.b.d(r7, r8, r9, this.g.c.getDataSource(), r7);
    }

    boolean g(com.bumptech.glide.load.model.n.a<?> r2) {
        com.bumptech.glide.load.model.n.a<?> r0 = this.g;
        if (r0 == null) goto L6;
        if (r0 != r2) goto L6;
        return true;
    L6:
        return false;
    }

    void h(com.bumptech.glide.load.model.n.a<?> r7, Object r8) {
        h r0 = this.a.e();
        if (r8 != null) goto L5;
    L7:
        e.a r1 = this.b;
        com.bumptech.glide.load.c r2 = r7.a;
        com.bumptech.glide.load.data.d<?> r3 = r7.c;
        r1.d(r2, r8, r3, r3.getDataSource(), this.h);
        return;
    L5:
        if (r0.c(r7.c.getDataSource()) == false) goto L7;
        this.f = r8;
        this.b.c();
    }

    void i(com.bumptech.glide.load.model.n.a<?> r4, @NonNull Exception r5) {
        e.a r0 = this.b;
        c r1 = this.h;
        com.bumptech.glide.load.data.d<?> r6 = r4.c;
        r0.b(r1, r5, r6, r6.getDataSource());
    }
}
