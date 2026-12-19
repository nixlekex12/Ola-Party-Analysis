package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class f<Transcode> {
    private final List<com.bumptech.glide.load.model.n.a<?>> a;
    private final List<com.bumptech.glide.load.c> b;
    private com.bumptech.glide.e c;
    private Object d;
    private int e;
    private int f;
    private Class<?> g;
    private DecodeJob.f h;
    private com.bumptech.glide.load.f i;
    private Map<Class<?>, com.bumptech.glide.load.i<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private com.bumptech.glide.load.c n;
    private Priority o;
    private h p;
    private boolean q;
    private boolean r;

    f() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    com.bumptech.glide.load.engine.bitmap_recycle.b b() {
        return this.c.b();
    }

    List<com.bumptech.glide.load.c> c() {
        if (this.m == true) goto L18;
        this.m = true;
        this.b.clear();
        List<com.bumptech.glide.load.model.n.a<?>> r0 = g();
        int r1 = r0.size();
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L18;
        com.bumptech.glide.load.model.n.a<?> r4 = r0.get(r3);
        if (this.b.contains(r4.a) == true) goto L9;
        this.b.add(r4.a);
    L9:
        int r5 = 0;
    L11:
        if (r5 >= r4.b.size()) goto L16;
        if (this.b.contains(r4.b.get(r5)) == true) goto L15;
        this.b.add(r4.b.get(r5));
    L15:
        r5 = r5 + 1;
        goto L11
    L16:
        r3 = r3 + 1;
    L18:
        return this.b;
    }

    com.bumptech.glide.load.engine.cache.a d() {
        return this.h.a();
    }

    h e() {
        return this.p;
    }

    int f() {
        return this.f;
    }

    List<com.bumptech.glide.load.model.n.a<?>> g() {
        if (this.l == true) goto L11;
        this.l = true;
        this.a.clear();
        List r0 = this.c.i().i(this.d);
        int r1 = 0;
        int r2 = r0.size();
    L5:
        if (r1 >= r2) goto L11;
        com.bumptech.glide.load.model.n.a<?> r3 = ((com.bumptech.glide.load.model.n) r0.get(r1)).a(this.d, this.e, this.f, this.i);
        if (r3 == null) goto L9;
        this.a.add(r3);
    L9:
        r1 = r1 + 1;
    L11:
        return this.a;
    }

    <Data> q<Data, ?, Transcode> h(Class<Data> r4) {
        return this.c.i().h(r4, this.g, this.k);
    }

    Class<?> i() {
        return this.d.getClass();
    }

    List<com.bumptech.glide.load.model.n<File, ?>> j(File r2) throws Registry.NoModelLoaderAvailableException {
        return this.c.i().i(r2);
    }

    com.bumptech.glide.load.f k() {
        return this.i;
    }

    Priority l() {
        return this.o;
    }

    List<Class<?>> m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    <Z> com.bumptech.glide.load.h<Z> n(t<Z> r2) {
        return this.c.i().k(r2);
    }

    <T> com.bumptech.glide.load.data.e<T> o(T r2) {
        return this.c.i().l(r2);
    }

    com.bumptech.glide.load.c p() {
        return this.n;
    }

    <X> com.bumptech.glide.load.a<X> q(X r2) throws Registry.NoSourceEncoderAvailableException {
        return this.c.i().m(r2);
    }

    Class<?> r() {
        return this.k;
    }

    <Z> com.bumptech.glide.load.i<Z> s(Class<Z> r5) {
        com.bumptech.glide.load.i<Z> r0 = (com.bumptech.glide.load.i) this.j.get(r5);
        if (r0 != null) goto L10;
        Iterator<Map.Entry<Class<?>, com.bumptech.glide.load.i<?>>> r1 = this.j.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<Class<?>, com.bumptech.glide.load.i<?>> r2 = r1.next();
        if (r2.getKey().isAssignableFrom(r5) == false) goto L6;
        r0 = (com.bumptech.glide.load.i) r2.getValue();
    L10:
        if (r0 == null) goto L12;
        return r0;
    L12:
        if (this.j.isEmpty() == false) goto L19;
        if (this.q == false) goto L19;
        throw new IllegalArgumentException("Missing transformation for " + r5 + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    L19:
        return com.bumptech.glide.load.resource.b.c();
    }

    int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> r1) {
        if (h(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.e r1, Object r2, com.bumptech.glide.load.c r3, int r4, int r5, h r6, Class<?> r7, Class<R> r8, Priority r9, com.bumptech.glide.load.f r10, Map<Class<?>, com.bumptech.glide.load.i<?>> r11, boolean r12, boolean r13, DecodeJob.f r14) {
        this.c = r1;
        this.d = r2;
        this.n = r3;
        this.e = r4;
        this.f = r5;
        this.p = r6;
        this.g = r7;
        this.h = r14;
        this.k = r8;
        this.o = r9;
        this.i = r10;
        this.j = r11;
        this.q = r12;
        this.r = r13;
    }

    boolean w(t<?> r2) {
        return this.c.i().n(r2);
    }

    boolean x() {
        return this.r;
    }

    boolean y(com.bumptech.glide.load.c r6) {
        List<com.bumptech.glide.load.model.n.a<?>> r0 = g();
        int r1 = r0.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0.get(r3).a.equals(r6) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
