package com.bumptech.glide.provider;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.util.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final q<?, ?, ?> c = null;
    private final androidx.collection.a<j, q<?, ?, ?>> a;
    private final AtomicReference<j> b;

    static {
        c = new q(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.emptyList(), new com.bumptech.glide.load.resource.transcode.g(), null)), null);
    }

    public c() {
        this.a = new androidx.collection.a();
        this.b = new AtomicReference();
    }

    private j b(Class<?> r3, Class<?> r4, Class<?> r5) {
        j r0 = this.b.getAndSet(null);
        if (r0 != null) goto L5;
        r0 = new j();
    L5:
        r0.a(r3, r4, r5);
        return r0;
    }

    @Nullable
    public <Data, TResource, Transcode> q<Data, TResource, Transcode> a(Class<Data> r1, Class<TResource> r2, Class<Transcode> r3) {
        j r4 = b(r1, r2, r3);
        androidx.collection.a<j, q<?, ?, ?>> r5 = this.a;
        monitor-enter(r5);
        q<Data, TResource, Transcode> r6 = (q) this.a.get(r4);     // Catch: Throwable -> L8
        monitor-exit(r5);     // Catch: Throwable -> L8
        this.b.set(r4);
        return r6;
    L8:
        th = move-exception;
        throw th;
    }

    public boolean c(@Nullable q<?, ?, ?> r2) {
        return c.equals(r2);
    }

    public void d(Class<?> r4, Class<?> r5, Class<?> r6, @Nullable q<?, ?, ?> r7) {
        androidx.collection.a<j, q<?, ?, ?>> r0 = this.a;
        monitor-enter(r0);
        androidx.collection.a<j, q<?, ?, ?>> r1 = this.a;     // Catch: Throwable -> L11
        j r2 = new j(r4, r5, r6);     // Catch: Throwable -> L11
        if (r7 != null) goto L8;
        r7 = c;     // Catch: Throwable -> L11
    L8:
        r1.put(r2, r7);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
