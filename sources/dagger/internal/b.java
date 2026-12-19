package dagger.internal;

/* JADX INFO: loaded from: classes10.dex */
public final class b<T> implements javax.inject.a<T>, dagger.a<T> {
    private static final Object c = null;
    private volatile javax.inject.a<T> a;
    private volatile Object b;

    static {
        c = new Object();
    }

    private b(javax.inject.a<T> r2) {
        this.b = c;
        this.a = r2;
    }

    public static <T> dagger.a<T> a(javax.inject.a<T> r1) {
        if ((r1 instanceof dagger.a) == false) goto L7;
        return (dagger.a) r1;
    L7:
        return new b((javax.inject.a) d.a(r1));
    }

    public static <T> javax.inject.a<T> b(javax.inject.a<T> r1) {
        d.a(r1);
        if ((r1 instanceof b) == false) goto L6;
        return r1;
    L6:
        return new b(r1);
    }

    @Override // javax.inject.a
    public T get() {
        T r0 = (T) this.b;
        Object r1 = c;
        if (r0 != r1) goto L19;
        monitor-enter(this);
        r0 = (T) this.b;
        if (r0 != r1) goto L14;
        r0 = this.a.get();     // Catch: Throwable -> L16
        Object r2 = this.b;     // Catch: Throwable -> L16
        if (r2 == r1) goto L13;
        if (r2 == r0) goto L13;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r2 + " & " + r0 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L16
    L13:
        this.b = r0;     // Catch: Throwable -> L16
        this.a = null;     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L19:
        return r0;
    }
}
