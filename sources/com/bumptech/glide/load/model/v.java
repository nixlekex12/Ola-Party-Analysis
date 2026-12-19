package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {
    private static final v<?> a = null;

    public static class a<Model> implements o<Model, Model> {
        private static final a<?> a = null;

        static {
            a = new a();
        }

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) a;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Model, Model> d(r r1) {
            return v.c();
        }
    }

    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {
        private final Model a;

        b(Model r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Model> a() {
            return (Class<Model>) this.a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void c(@NonNull Priority r1, @NonNull com.bumptech.glide.load.data.d.a<? super Model> r2) {
            r2.d(this.a);
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    static {
        a = new v();
    }

    @Deprecated
    public v() {
    }

    public static <T> v<T> c() {
        return (v<T>) a;
    }

    @Override // com.bumptech.glide.load.model.n
    public n.a<Model> a(@NonNull Model r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return new n.a(new com.bumptech.glide.signature.d(r1), new b(r1));
    }

    @Override // com.bumptech.glide.load.model.n
    public boolean b(@NonNull Model r1) {
        return true;
    }
}
