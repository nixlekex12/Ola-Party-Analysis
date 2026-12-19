package com.yy.base.imageloader;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class l {
    private static final int i = 0;
    private static final int j = 0;
    private static final int k = 0;
    private boolean a;
    private boolean b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private int g;
    private com.bumptech.glide.load.engine.cache.j h;

    public static class a {
        private l a;

        a() {
            this.a = new l();
        }

        public a a(int r2) {
            if (r2 <= 0) goto L4;
            l.a(this.a, r2);
        L4:
            return this;
        }

        public a b(boolean r2) {
            l.b(this.a, r2);
            return this;
        }

        public a c(int r2) {
            if (r2 <= 0) goto L4;
            l.c(this.a, r2);
        L4:
            return this;
        }

        public a d(int r2) {
            if (r2 <= 0) goto L4;
            l.d(this.a, r2);
        L4:
            return this;
        }

        public l e() {
            return this.a;
        }

        public a f(boolean r2) {
            l.e(this.a, r2);
            return this;
        }

        public a g(@NotNull com.bumptech.glide.load.engine.cache.j r2) {
            l.f(this.a, r2);
            return this;
        }

        public a h(boolean r2) {
            l.g(this.a, r2);
            return this;
        }

        public a i(int r2) {
            if (r2 <= 0) goto L4;
            l.h(this.a, r2);
        L4:
            return this;
        }
    }

    static {
        i = 4194304;
        j = 20971520;
        k = 20971520;
    }

    l() {
        this.b = true;
        this.g = 5;
    }

    static /* bridge */ /* synthetic */ void a(l r0, int r1) {
        r0.e = r1;
    }

    static /* bridge */ /* synthetic */ void b(l r0, boolean r1) {
        r0.f = r1;
    }

    static /* bridge */ /* synthetic */ void c(l r0, int r1) {
        r0.g = r1;
    }

    static /* bridge */ /* synthetic */ void d(l r0, int r1) {
        r0.c = r1;
    }

    static /* bridge */ /* synthetic */ void e(l r0, boolean r1) {
        r0.a = r1;
    }

    static /* bridge */ /* synthetic */ void f(l r0, com.bumptech.glide.load.engine.cache.j r1) {
        r0.h = r1;
    }

    static /* bridge */ /* synthetic */ void g(l r0, boolean r1) {
        r0.b = r1;
    }

    static /* bridge */ /* synthetic */ void h(l r0, int r1) {
        r0.d = r1;
    }

    public int i() {
        if (this.d > 0) goto L7;
        return i;
    L7:
        return this.e;
    }

    public int j() {
        return this.g;
    }

    public int k() {
        int r0 = this.c;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return j;
    }

    public com.bumptech.glide.load.engine.cache.j l() {
        return this.h;
    }

    public int m() {
        int r0 = this.d;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return k;
    }

    public boolean n() {
        return this.f;
    }

    public boolean o() {
        return this.a;
    }

    public boolean p() {
        return this.b;
    }
}
