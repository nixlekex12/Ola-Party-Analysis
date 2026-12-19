package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements b<T> {
        private volatile T a;
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
        }

        @Override // com.bumptech.glide.util.f.b
        public T get() {
            if (this.a != null) goto L14;
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L6:
            if (this.a != null) goto L8;
            this.a = (T) l.d(this.b.get());     // Catch: Throwable -> L10
        L8:
            monitor-exit(this);     // Catch: Throwable -> L10
        L14:
            return this.a;
        }
    }

    public interface b<T> {
        T get();
    }

    public static <T> b<T> a(b<T> r1) {
        return new a(r1);
    }
}
