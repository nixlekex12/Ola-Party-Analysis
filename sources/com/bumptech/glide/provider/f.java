package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private final List<a<?>> a;

    private static final class a<T> {
        private final Class<T> a;
        final h<T> b;

        a(@NonNull Class<T> r1, @NonNull h<T> r2) {
            this.a = r1;
            this.b = r2;
        }

        boolean a(@NonNull Class<?> r2) {
            return this.a.isAssignableFrom(r2);
        }
    }

    public f() {
        this.a = new ArrayList();
    }

    public synchronized <Z> void a(@NonNull Class<Z> r3, @NonNull h<Z> r4) {
        monitor-enter(this);
        this.a.add(new a(r3, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized <Z> h<Z> b(@NonNull Class<Z> r5) {
        monitor-enter(this);
        int r0 = 0;
        int r1 = this.a.size();     // Catch: Throwable -> L15
    L5:
        if (r0 >= r1) goto L13;
        a<?> r2 = this.a.get(r0);     // Catch: Throwable -> L15
        if (r2.a(r5) == true) goto L8;
        r0 = r0 + 1;
        goto L5
    L8:
        h<Z> r6 = (h<Z>) r2.b;
        monitor-exit(this);
        return r6;
    L13:
        monitor-exit(this);
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    public synchronized <Z> void c(@NonNull Class<Z> r4, @NonNull h<Z> r5) {
        monitor-enter(this);
        this.a.add(0, new a(r4, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
