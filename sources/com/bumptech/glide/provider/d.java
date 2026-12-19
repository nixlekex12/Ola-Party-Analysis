package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final AtomicReference<j> a;
    private final androidx.collection.a<j, List<Class<?>>> b;

    public d() {
        this.a = new AtomicReference();
        this.b = new androidx.collection.a();
    }

    @Nullable
    public List<Class<?>> a(@NonNull Class<?> r3, @NonNull Class<?> r4, @NonNull Class<?> r5) {
        j r0 = this.a.getAndSet(null);
        if (r0 != null) goto L5;
        r0 = new j(r3, r4, r5);
    L6:
        androidx.collection.a<j, List<Class<?>>> r6 = this.b;
        monitor-enter(r6);
        List<Class<?>> r7 = this.b.get(r0);     // Catch: Throwable -> L12
        monitor-exit(r6);     // Catch: Throwable -> L12
        this.a.set(r0);
        return r7;
    L12:
        th = move-exception;
        throw th;
    L5:
        r0.a(r3, r4, r5);
        goto L6
    }

    public void b(@NonNull Class<?> r4, @NonNull Class<?> r5, @NonNull Class<?> r6, @NonNull List<Class<?>> r7) {
        androidx.collection.a<j, List<Class<?>>> r0 = this.b;
        monitor-enter(r0);
        this.b.put(new j(r4, r5, r6), r7);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
