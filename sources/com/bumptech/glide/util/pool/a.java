package com.bumptech.glide.util.pool;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final g<Object> a = null;

    /* JADX INFO: renamed from: com.bumptech.glide.util.pool.a$a, reason: collision with other inner class name */
    class C0179a implements g<Object> {
        C0179a() {
        }

        @Override // com.bumptech.glide.util.pool.a.g
        public void a(@NonNull Object r1) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // com.bumptech.glide.util.pool.a.d
        @NonNull
        public /* bridge */ /* synthetic */ Object a() {
            return b();
        }

        @NonNull
        public List<T> b() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // com.bumptech.glide.util.pool.a.g
        public /* bridge */ /* synthetic */ void a(@NonNull Object r1) {
            b((List) r1);
        }

        public void b(@NonNull List<T> r1) {
            r1.clear();
        }
    }

    public interface d<T> {
        T a();
    }

    private static final class e<T> implements androidx.core.util.e<T> {
        private final d<T> a;
        private final g<T> b;
        private final androidx.core.util.e<T> c;

        e(@NonNull androidx.core.util.e<T> r1, @NonNull d<T> r2, @NonNull g<T> r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // androidx.core.util.e
        public T a() {
            T r0 = this.c.a();
            if (r0 != null) goto L6;
            r0 = this.a.a();
            m.u("FactoryPools", 2);
        L6:
            if ((r0 instanceof f) == false) goto L8;
            ((f) r0).f().b(false);
        L8:
            return r0;
        }

        @Override // androidx.core.util.e
        public boolean b(@NonNull T r3) {
            if ((r3 instanceof f) == false) goto L5;
            ((f) r3).f().b(true);
        L5:
            this.b.a(r3);
            return this.c.b(r3);
        }
    }

    public interface f {
        @NonNull
        com.bumptech.glide.util.pool.c f();
    }

    public interface g<T> {
        void a(@NonNull T r1);
    }

    static {
        a = new C0179a();
    }

    @NonNull
    private static <T extends f> androidx.core.util.e<T> a(@NonNull androidx.core.util.e<T> r1, @NonNull d<T> r2) {
        return b(r1, r2, c());
    }

    @NonNull
    private static <T> androidx.core.util.e<T> b(@NonNull androidx.core.util.e<T> r1, @NonNull d<T> r2, @NonNull g<T> r3) {
        return new e(r1, r2, r3);
    }

    @NonNull
    private static <T> g<T> c() {
        return (g<T>) a;
    }

    @NonNull
    public static <T extends f> androidx.core.util.e<T> d(int r1, @NonNull d<T> r2) {
        return a(new androidx.core.util.g(r1), r2);
    }

    @NonNull
    public static <T> androidx.core.util.e<List<T>> e() {
        return f(20);
    }

    @NonNull
    public static <T> androidx.core.util.e<List<T>> f(int r2) {
        return b(new androidx.core.util.g(r2), new b(), new c());
    }
}
