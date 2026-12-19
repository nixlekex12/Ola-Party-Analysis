package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final List<C0174a<?>> a;

    /* JADX INFO: renamed from: com.bumptech.glide.provider.a$a, reason: collision with other inner class name */
    private static final class C0174a<T> {
        private final Class<T> a;
        final com.bumptech.glide.load.a<T> b;

        C0174a(@NonNull Class<T> r1, @NonNull com.bumptech.glide.load.a<T> r2) {
            this.a = r1;
            this.b = r2;
        }

        boolean a(@NonNull Class<?> r2) {
            return this.a.isAssignableFrom(r2);
        }
    }

    public a() {
        this.a = new ArrayList();
    }

    public synchronized <T> void a(@NonNull Class<T> r3, @NonNull com.bumptech.glide.load.a<T> r4) {
        monitor-enter(this);
        this.a.add(new C0174a(r3, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized <T> com.bumptech.glide.load.a<T> b(@NonNull Class<T> r4) {
        monitor-enter(this);
        Iterator<C0174a<?>> r0 = this.a.iterator();     // Catch: Throwable -> L14
    L5:
        if (r0.hasNext() == false) goto L12;
        C0174a<?> r1 = r0.next();     // Catch: Throwable -> L14
        if (r1.a(r4) == false) goto L5;
        com.bumptech.glide.load.a<T> r5 = (com.bumptech.glide.load.a<T>) r1.b;
        monitor-exit(this);
        return r5;
    L12:
        monitor-exit(this);
        return null;
    L14:
        th = move-exception;
        throw th;
    }
}
