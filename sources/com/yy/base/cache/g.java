package com.yy.base.cache;

import androidx.annotation.NonNull;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static final ConcurrentHashMap<Class<?>, e<?>> a = null;

    public static class a<T> {

        @NonNull
        public Class<T> a;

        @NonNull
        public e.c<T> b;
        public long c;
        public int d;

        public a() {
            this.c = 300000;
            this.d = 64;
        }

        public a<T> a(@NonNull e.c<T> r1) {
            this.b = r1;
            return this;
        }

        public a<T> b(@NonNull Class<T> r1) {
            this.a = r1;
            return this;
        }

        public a<T> c(long r1) {
            this.c = r1;
            return this;
        }

        public a<T> d(int r1) {
            this.d = r1;
            return this;
        }
    }

    static {
        a = new ConcurrentHashMap();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public static <T> e<T> a(@NonNull a<T> r4) {
        ConcurrentHashMap<Class<?>, e<?>> r0 = a;
        e r1 = r0.get(r4.a);
        if (r1 != null) goto L19;
        Class<T> r2 = r4.a;
        monitor-enter(r2);
        r1 = r0.get(r4.a);     // Catch: Throwable -> L15
        if (r1 == null) goto L9;
    L13:
        monitor-exit(r2);     // Catch: Throwable -> L15
    L20:
        return r1;
    L9:
        if (com.yy.base.event.kvo.e.class.isAssignableFrom(r4.a) == false) goto L11;
        r1 = new com.yy.base.cache.kvo.a(r4);     // Catch: Throwable -> L15
    L12:
        r0.put((Class<?>) r4.a, (e<?>) r1);     // Catch: Throwable -> L15
        goto L13
    L11:
        r1 = new e(r4);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L19:
        if (com.yy.base.g.f == false) goto L20;
        throw new RuntimeException("class " + r4.a + " already exist in JCache , don't build it again");
    }

    @NonNull
    public static <T> e<T> b(@NonNull Class<T> r1, @NonNull e.c<T> r2) {
        return a(new a().a(r2).b(r1));
    }
}
