package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {
    private final r a;
    private final a b;

    private static class a {
        private final Map<Class<?>, C0167a<?>> a;

        /* JADX INFO: renamed from: com.bumptech.glide.load.model.p$a$a, reason: collision with other inner class name */
        private static class C0167a<Model> {
            final List<n<Model, ?>> a;

            public C0167a(List<n<Model, ?>> r1) {
                this.a = r1;
            }
        }

        a() {
            this.a = new HashMap();
        }

        public void a() {
            this.a.clear();
        }

        @Nullable
        public <Model> List<n<Model, ?>> b(Class<Model> r2) {
            C0167a<?> r3 = this.a.get(r2);
            if (r3 != null) goto L6;
            return null;
        L6:
            return (List<n<Model, ?>>) r3.a;
        }

        public <Model> void c(Class<Model> r3, List<n<Model, ?>> r4) {
            if (this.a.put(r3, new C0167a(r4)) != null) goto L6;
            return;
        L6:
            throw new IllegalStateException("Already cached loaders for model: " + r3);
        }
    }

    public p(@NonNull androidx.core.util.e<List<Throwable>> r2) {
        this(new r(r2));
    }

    private p(@NonNull r r2) {
        this.b = new a();
        this.a = r2;
    }

    @NonNull
    private static <A> Class<A> b(@NonNull A r0) {
        return (Class<A>) r0.getClass();
    }

    @NonNull
    private synchronized <A> List<n<A, ?>> e(@NonNull Class<A> r3) {
        monitor-enter(this);
        List<n<A, ?>> r0 = this.b.b(r3);     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = Collections.unmodifiableList(this.a.e(r3));     // Catch: Throwable -> L8
        this.b.c(r3, r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    private <Model, Data> void g(@NonNull List<o<? extends Model, ? extends Data>> r2) {
        Iterator<o<? extends Model, ? extends Data>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().c();
        goto L4
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<? extends Model, ? extends Data> r4) {
        monitor-enter(this);
        this.a.b(r2, r3, r4);     // Catch: Throwable -> L6
        this.b.a();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    public synchronized List<Class<?>> c(@NonNull Class<?> r2) {
        monitor-enter(this);
        List<Class<?>> r3 = this.a.g(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    public <A> List<n<A, ?>> d(@NonNull A r9) {
        List<n<A, ?>> r0 = e(b(r9));
        if (r0.isEmpty() == true) goto L18;
        int r1 = r0.size();
        List<n<A, ?>> r2 = Collections.emptyList();
        boolean r4 = true;
        int r5 = 0;
    L5:
        if (r5 >= r1) goto L13;
        n<A, ?> r6 = r0.get(r5);
        if (r6.b(r9) == false) goto L11;
        if (r4 == false) goto L10;
        r2 = new ArrayList(r1 - r5);
        r4 = false;
    L10:
        r2.add(r6);
    L11:
        r5 = r5 + 1;
        goto L5
    L13:
        if (r2.isEmpty() == true) goto L16;
        return r2;
    L16:
        throw new Registry.NoModelLoaderAvailableException(r9, r0);
    L18:
        throw new Registry.NoModelLoaderAvailableException(r9);
    }

    public synchronized <Model, Data> void f(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<? extends Model, ? extends Data> r4) {
        monitor-enter(this);
        g(this.a.j(r2, r3, r4));     // Catch: Throwable -> L6
        this.b.a();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
