package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final e.a<?> b = null;
    private final Map<Class<?>, e.a<?>> a;

    class a implements e.a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public e<Object> b(@NonNull Object r2) {
            return new b(r2);
        }
    }

    private static final class b implements e<Object> {
        private final Object a;

        b(@NonNull Object r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.data.e
        @NonNull
        public Object a() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.data.e
        public void b() {
        }
    }

    static {
        b = new a();
    }

    public f() {
        this.a = new HashMap();
    }

    @NonNull
    public synchronized <T> e<T> a(@NonNull T r6) {
        monitor-enter(this);
        com.bumptech.glide.util.l.d(r6);     // Catch: Throwable -> L16
        e.a<?> r0 = this.a.get(r6.getClass());     // Catch: Throwable -> L16
        if (r0 != null) goto L11;
        Iterator<e.a<?>> r1 = this.a.values().iterator();     // Catch: Throwable -> L16
    L7:
        if (r1.hasNext() == false) goto L11;
        e.a<?> r2 = r1.next();     // Catch: Throwable -> L16
        if (r2.a().isAssignableFrom(r6.getClass()) == false) goto L7;
        r0 = r2;
    L11:
        if (r0 != null) goto L13;
        r0 = b;     // Catch: Throwable -> L16
    L13:
        e<T> r7 = (e<T>) r0.b(r6);
        monitor-exit(this);
        return r7;
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized void b(@NonNull e.a<?> r3) {
        monitor-enter(this);
        this.a.put(r3.a(), r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
