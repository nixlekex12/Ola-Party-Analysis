package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private final List<String> a;
    private final Map<String, List<a<?, ?>>> b;

    private static class a<T, R> {
        private final Class<T> a;
        final Class<R> b;
        final g<T, R> c;

        public a(@NonNull Class<T> r1, @NonNull Class<R> r2, g<T, R> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean a(@NonNull Class<?> r2, @NonNull Class<?> r3) {
            if (this.a.isAssignableFrom(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (r3.isAssignableFrom(this.b) == false) goto L7;
            return true;
        }
    }

    public e() {
        this.a = new ArrayList();
        this.b = new HashMap();
    }

    @NonNull
    private synchronized List<a<?, ?>> c(@NonNull String r3) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a.contains(r3) == true) goto L6;
        this.a.add(r3);     // Catch: Throwable -> L11
    L6:
        List<a<?, ?>> r0 = this.b.get(r3);     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new ArrayList();     // Catch: Throwable -> L11
        this.b.put(r3, r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return r0;
    }

    public synchronized <T, R> void a(@NonNull String r2, @NonNull g<T, R> r3, @NonNull Class<T> r4, @NonNull Class<R> r5) {
        monitor-enter(this);
        c(r2).add(new a(r4, r5, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    public synchronized <T, R> List<g<T, R>> b(@NonNull Class<T> r6, @NonNull Class<R> r7) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L18
        Iterator<String> r1 = this.a.iterator();     // Catch: Throwable -> L18
    L5:
        if (r1.hasNext() == false) goto L16;
        String r2 = r1.next();     // Catch: Throwable -> L18
        List<a<?, ?>> r3 = this.b.get(r2);     // Catch: Throwable -> L18
        if (r3 == null) goto L5;
        Iterator<a<?, ?>> r4 = r3.iterator();     // Catch: Throwable -> L18
    L11:
        if (r4.hasNext() == false) goto L5;
        a<?, ?> r5 = r4.next();     // Catch: Throwable -> L18
        if (r5.a(r6, r7) == false) goto L11;
        r0.add(r5.c);     // Catch: Throwable -> L18
        goto L11
    L16:
        monitor-exit(this);
        return r0;
    L18:
        th = move-exception;
        throw th;
    }

    @NonNull
    public synchronized <T, R> List<Class<R>> d(@NonNull Class<T> r6, @NonNull Class<R> r7) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L20
        Iterator<String> r1 = this.a.iterator();     // Catch: Throwable -> L20
    L5:
        if (r1.hasNext() == false) goto L18;
        String r2 = r1.next();     // Catch: Throwable -> L20
        List<a<?, ?>> r3 = this.b.get(r2);     // Catch: Throwable -> L20
        if (r3 == null) goto L5;
        Iterator<a<?, ?>> r4 = r3.iterator();     // Catch: Throwable -> L20
    L11:
        if (r4.hasNext() == false) goto L5;
        a<?, ?> r5 = r4.next();     // Catch: Throwable -> L20
        if (r5.a(r6, r7) == false) goto L11;
        if (r0.contains(r5.b) == true) goto L11;
        r0.add(r5.b);     // Catch: Throwable -> L20
        goto L11
    L18:
        monitor-exit(this);
        return r0;
    L20:
        th = move-exception;
        throw th;
    }

    public synchronized <T, R> void e(@NonNull String r3, @NonNull g<T, R> r4, @NonNull Class<T> r5, @NonNull Class<R> r6) {
        monitor-enter(this);
        c(r3).add(0, new a(r5, r6, r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void f(@NonNull List<String> r5) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(this.a);     // Catch: Throwable -> L16
        this.a.clear();     // Catch: Throwable -> L16
        Iterator<String> r1 = r5.iterator();     // Catch: Throwable -> L16
    L5:
        if (r1.hasNext() == false) goto L7;
        String r2 = r1.next();     // Catch: Throwable -> L16
        this.a.add(r2);     // Catch: Throwable -> L16
        goto L5
    L7:
        Iterator r3 = r0.iterator();     // Catch: Throwable -> L16
    L8:
        if (r3.hasNext() == false) goto L14;
        String r4 = (String) r3.next();     // Catch: Throwable -> L16
        if (r5.contains(r4) == true) goto L8;
        this.a.add(r4);     // Catch: Throwable -> L16
        goto L8
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
