package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class r {
    private static final c e = null;
    private static final n<Object, Object> f = null;
    private final List<b<?, ?>> a;
    private final c b;
    private final Set<b<?, ?>> c;
    private final androidx.core.util.e<List<Throwable>> d;

    private static class a implements n<Object, Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.model.n
        @Nullable
        public n.a<Object> a(@NonNull Object r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
            return null;
        }

        @Override // com.bumptech.glide.load.model.n
        public boolean b(@NonNull Object r1) {
            return false;
        }
    }

    private static class b<Model, Data> {
        private final Class<Model> a;
        final Class<Data> b;
        final o<? extends Model, ? extends Data> c;

        public b(@NonNull Class<Model> r1, @NonNull Class<Data> r2, @NonNull o<? extends Model, ? extends Data> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean a(@NonNull Class<?> r2) {
            return this.a.isAssignableFrom(r2);
        }

        public boolean b(@NonNull Class<?> r1, @NonNull Class<?> r2) {
            if (a(r1) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.b.isAssignableFrom(r2) == false) goto L7;
            return true;
        }
    }

    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> q<Model, Data> a(@NonNull List<n<Model, Data>> r2, @NonNull androidx.core.util.e<List<Throwable>> r3) {
            return new q(r2, r3);
        }
    }

    static {
        e = new c();
        f = new a();
    }

    public r(@NonNull androidx.core.util.e<List<Throwable>> r2) {
        this(r2, e);
    }

    @VisibleForTesting
    r(@NonNull androidx.core.util.e<List<Throwable>> r2, @NonNull c r3) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = r2;
        this.b = r3;
    }

    private <Model, Data> void a(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<? extends Model, ? extends Data> r4, boolean r5) {
        b<?, ?> r0 = new b(r2, r3, r4);
        List<b<?, ?>> r6 = this.a;
        if (r5 == false) goto L5;
        int r7 = r6.size();
    L6:
        r6.add(r7, r0);
        return;
    L5:
        r7 = 0;
        goto L6
    }

    @NonNull
    private <Model, Data> n<Model, Data> c(@NonNull b<?, ?> r1) {
        return (n) com.bumptech.glide.util.l.d(r1.c.d(this));
    }

    @NonNull
    private static <Model, Data> n<Model, Data> f() {
        return (n<Model, Data>) f;
    }

    @NonNull
    private <Model, Data> o<Model, Data> h(@NonNull b<?, ?> r1) {
        return (o<Model, Data>) r1.c;
    }

    synchronized <Model, Data> void b(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<? extends Model, ? extends Data> r4) {
        monitor-enter(this);
        a(r2, r3, r4, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public synchronized <Model, Data> n<Model, Data> d(@NonNull Class<Model> r8, @NonNull Class<Data> r9) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L28
        Iterator<b<?, ?>> r1 = this.a.iterator();     // Catch: Throwable -> L28
        boolean r4 = false;
    L5:
        if (r1.hasNext() == false) goto L13;
        b<?, ?> r5 = r1.next();     // Catch: Throwable -> L28
        if (this.c.contains(r5) == true) goto L8;
        if (r5.b(r8, r9) == false) goto L5;
        this.c.add(r5);     // Catch: Throwable -> L28
        r0.add(c(r5));     // Catch: Throwable -> L28
        this.c.remove(r5);     // Catch: Throwable -> L28
        goto L5
    L8:
        r4 = true;
        goto L5
    L13:
        if (r0.size() <= 1) goto L18;
        q<Model, Data> r10 = this.b.a(r0, this.d);     // Catch: Throwable -> L28
        monitor-exit(this);
        return r10;
    L18:
        if (r0.size() != 1) goto L22;
        n<Model, Data> r11 = (n) r0.get(0);     // Catch: Throwable -> L28
        monitor-exit(this);
        return r11;
    L22:
        if (r4 == false) goto L27;
        n<Model, Data> r12 = f();     // Catch: Throwable -> L28
        monitor-exit(this);
        return r12;
    L27:
        throw new Registry.NoModelLoaderAvailableException(r8, r9);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        this.c.clear();     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    }

    @NonNull
    synchronized <Model> List<n<Model, ?>> e(@NonNull Class<Model> r5) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L15
        Iterator<b<?, ?>> r1 = this.a.iterator();     // Catch: Throwable -> L15
    L5:
        if (r1.hasNext() == false) goto L13;
        b<?, ?> r2 = r1.next();     // Catch: Throwable -> L15
        if (this.c.contains(r2) == true) goto L5;
        if (r2.a(r5) == false) goto L5;
        this.c.add(r2);     // Catch: Throwable -> L15
        r0.add(c(r2));     // Catch: Throwable -> L15
        this.c.remove(r2);     // Catch: Throwable -> L15
        goto L5
    L13:
        monitor-exit(this);
        return r0;
    L15:
        th = move-exception;
        this.c.clear();     // Catch: Throwable -> L18
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @NonNull
    synchronized List<Class<?>> g(@NonNull Class<?> r5) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L14
        Iterator<b<?, ?>> r1 = this.a.iterator();     // Catch: Throwable -> L14
    L5:
        if (r1.hasNext() == false) goto L12;
        b<?, ?> r2 = r1.next();     // Catch: Throwable -> L14
        if (r0.contains(r2.b) == true) goto L5;
        if (r2.a(r5) == false) goto L5;
        r0.add(r2.b);     // Catch: Throwable -> L14
        goto L5
    L12:
        monitor-exit(this);
        return r0;
    L14:
        th = move-exception;
        throw th;
    }

    @NonNull
    synchronized <Model, Data> List<o<? extends Model, ? extends Data>> i(@NonNull Class<Model> r5, @NonNull Class<Data> r6) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L12
        Iterator<b<?, ?>> r1 = this.a.iterator();     // Catch: Throwable -> L12
    L5:
        if (r1.hasNext() == false) goto L10;
        b<?, ?> r2 = r1.next();     // Catch: Throwable -> L12
        if (r2.b(r5, r6) == false) goto L5;
        r1.remove();     // Catch: Throwable -> L12
        r0.add(h(r2));     // Catch: Throwable -> L12
        goto L5
    L10:
        monitor-exit(this);
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    @NonNull
    synchronized <Model, Data> List<o<? extends Model, ? extends Data>> j(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<? extends Model, ? extends Data> r4) {
        monitor-enter(this);
        List<o<? extends Model, ? extends Data>> r0 = i(r2, r3);     // Catch: Throwable -> L6
        b(r2, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
