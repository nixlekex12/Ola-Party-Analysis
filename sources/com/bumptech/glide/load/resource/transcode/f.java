package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private final List<a<?, ?>> a;

    private static final class a<Z, R> {
        final Class<Z> a;
        final Class<R> b;
        final e<Z, R> c;

        a(@NonNull Class<Z> r1, @NonNull Class<R> r2, @NonNull e<Z, R> r3) {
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

    public f() {
        this.a = new ArrayList();
    }

    @NonNull
    public synchronized <Z, R> e<Z, R> a(@NonNull Class<Z> r4, @NonNull Class<R> r5) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (r5.isAssignableFrom(r4) == false) goto L8;
        e<Z, R> r6 = g.b();     // Catch: Throwable -> L18
        monitor-exit(this);
        return r6;
    L8:
        Iterator<a<?, ?>> r0 = this.a.iterator();     // Catch: Throwable -> L18
    L10:
        if (r0.hasNext() == false) goto L17;
        a<?, ?> r1 = r0.next();     // Catch: Throwable -> L18
        if (r1.a(r4, r5) == false) goto L10;
        e<Z, R> r7 = (e<Z, R>) r1.c;
        monitor-exit(this);
        return r7;
    L17:
        throw new IllegalArgumentException("No transcoder registered to transcode from " + r4 + " to " + r5);     // Catch: Throwable -> L18
    }

    @NonNull
    public synchronized <Z, R> List<Class<R>> b(@NonNull Class<Z> r5, @NonNull Class<R> r6) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L19
        if (r6.isAssignableFrom(r5) == false) goto L8;
        r0.add(r6);     // Catch: Throwable -> L19
        monitor-exit(this);
        return r0;
    L8:
        Iterator<a<?, ?>> r1 = this.a.iterator();     // Catch: Throwable -> L19
    L10:
        if (r1.hasNext() == false) goto L17;
        a<?, ?> r2 = r1.next();     // Catch: Throwable -> L19
        if (r2.a(r5, r6) == false) goto L10;
        if (r0.contains(r2.b) == true) goto L10;
        r0.add(r2.b);     // Catch: Throwable -> L19
        goto L10
    L17:
        monitor-exit(this);
        return r0;
    L19:
        th = move-exception;
        throw th;
    }

    public synchronized <Z, R> void c(@NonNull Class<Z> r3, @NonNull Class<R> r4, @NonNull e<Z, R> r5) {
        monitor-enter(this);
        this.a.add(new a(r3, r4, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
