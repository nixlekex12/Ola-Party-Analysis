package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public class e<R> implements f<R> {
    static final e<?> a = null;
    private static final g<?> b = null;

    public static class a<R> implements g<R> {
        public a() {
        }

        @Override // com.bumptech.glide.request.transition.g
        public f<R> a(DataSource r1, boolean r2) {
            return e.a;
        }
    }

    static {
        a = new e();
        b = new a();
    }

    public e() {
    }

    public static <R> f<R> b() {
        return a;
    }

    public static <R> g<R> c() {
        return (g<R>) b;
    }

    @Override // com.bumptech.glide.request.transition.f
    public boolean a(Object r1, f.a r2) {
        return false;
    }
}
