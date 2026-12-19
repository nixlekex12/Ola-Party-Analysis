package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.q;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private final Map<Class<?>, j<?, ?>> a;
    private final f.a b;
    private com.bumptech.glide.load.engine.i c;
    private com.bumptech.glide.load.engine.bitmap_recycle.d d;
    private com.bumptech.glide.load.engine.bitmap_recycle.b e;
    private com.bumptech.glide.load.engine.cache.i f;
    private com.bumptech.glide.load.engine.executor.a g;
    private com.bumptech.glide.load.engine.executor.a h;
    private com.bumptech.glide.load.engine.cache.a.InterfaceC0158a i;
    private com.bumptech.glide.load.engine.cache.j j;
    private com.bumptech.glide.manager.d k;
    private int l;
    private com.bumptech.glide.c.a m;

    @Nullable
    private q.b n;
    private com.bumptech.glide.load.engine.executor.a o;
    private boolean p;

    @Nullable
    private List<com.bumptech.glide.request.h<Object>> q;

    class a implements com.bumptech.glide.c.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.c.a
        @NonNull
        public com.bumptech.glide.request.i build() {
            return new com.bumptech.glide.request.i();
        }
    }

    public static final class b {
        public b() {
        }
    }

    public static final class c {
        private c() {
        }
    }

    public d() {
        this.a = new androidx.collection.a();
        this.b = new f.a();
        this.l = 4;
        this.m = new a(this);
    }

    @NonNull
    com.bumptech.glide.c a(@NonNull Context r18, List<com.bumptech.glide.module.b> r19, com.bumptech.glide.module.a r20) {
        if (this.g != null) goto L6;
        this.g = com.bumptech.glide.load.engine.executor.a.g();
    L6:
        if (this.h != null) goto L9;
        this.h = com.bumptech.glide.load.engine.executor.a.e();
    L9:
        if (this.o != null) goto L12;
        this.o = com.bumptech.glide.load.engine.executor.a.c();
    L12:
        if (this.j != null) goto L15;
        this.j = new com.bumptech.glide.load.engine.cache.j.a(r18).a();
    L15:
        if (this.k != null) goto L18;
        this.k = new com.bumptech.glide.manager.f();
    L18:
        if (this.d != null) goto L24;
        int r1 = this.j.b();
        if (r1 <= 0) goto L22;
        this.d = new com.bumptech.glide.load.engine.bitmap_recycle.j(r1);
        goto L24
    L22:
        this.d = new com.bumptech.glide.load.engine.bitmap_recycle.e();
    L24:
        if (this.e != null) goto L27;
        this.e = new com.bumptech.glide.load.engine.bitmap_recycle.i(this.j.a());
    L27:
        if (this.f != null) goto L30;
        this.f = new com.bumptech.glide.load.engine.cache.h(this.j.d());
    L30:
        if (this.i != null) goto L33;
        this.i = new com.bumptech.glide.load.engine.cache.f(r18);
    L33:
        if (this.c != null) goto L35;
        this.c = new com.bumptech.glide.load.engine.i(this.f, this.i, this.h, this.g, com.bumptech.glide.load.engine.executor.a.h(), this.o, this.p);
    L35:
        List<com.bumptech.glide.request.h<Object>> r2 = this.q;
        if (r2 != null) goto L38;
        List<com.bumptech.glide.request.h<Object>> r3 = Collections.emptyList();
    L39:
        this.q = r3;
        f r15 = this.b.b();
        return new com.bumptech.glide.c(r18, this.c, this.f, this.d, this.e, new q(this.n, r15), this.k, this.l, this.m, this.a, this.q, r19, r20, r15);
    L38:
        r3 = Collections.unmodifiableList(r2);
        goto L39
    }

    @NonNull
    public d b(@Nullable com.bumptech.glide.load.engine.bitmap_recycle.b r1) {
        this.e = r1;
        return this;
    }

    @NonNull
    public d c(@Nullable com.bumptech.glide.load.engine.bitmap_recycle.d r1) {
        this.d = r1;
        return this;
    }

    @NonNull
    public d d(@Nullable com.bumptech.glide.load.engine.cache.a.InterfaceC0158a r1) {
        this.i = r1;
        return this;
    }

    @NonNull
    public d e(@Nullable com.bumptech.glide.load.engine.cache.i r1) {
        this.f = r1;
        return this;
    }

    @NonNull
    public d f(@Nullable com.bumptech.glide.load.engine.cache.j r1) {
        this.j = r1;
        return this;
    }

    void g(@Nullable q.b r1) {
        this.n = r1;
    }

    @NonNull
    public d h(@Nullable com.bumptech.glide.load.engine.executor.a r1) {
        this.g = r1;
        return this;
    }
}
