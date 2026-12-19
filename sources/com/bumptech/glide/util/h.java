package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h<T, Y> {
    private final Map<T, a<Y>> a;
    private final long b;
    private long c;
    private long d;

    static final class a<Y> {
        final Y a;
        final int b;

        a(Y r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public h(long r5) {
        this.a = new LinkedHashMap(100, 0.75f, true);
        this.b = r5;
        this.c = r5;
    }

    private void g() {
        o(this.c);
    }

    public void a() {
        o(0);
    }

    public synchronized boolean f(@NonNull T r2) {
        monitor-enter(this);
        boolean r3 = this.a.containsKey(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized Y h(@NonNull T r2) {
        monitor-enter(this);
        a<Y> r3 = this.a.get(r2);     // Catch: Throwable -> L10
        if (r3 == null) goto L7;
        Y r4 = r3.a;     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r4;
    L7:
        r4 = null;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized long i() {
        monitor-enter(this);
        long r0 = this.d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long j() {
        monitor-enter(this);
        long r0 = this.c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    protected int k(@Nullable Y r1) {
        return 1;
    }

    protected void l(@NonNull T r1, @Nullable Y r2) {
    }

    @Nullable
    public synchronized Y m(@NonNull T r8, @Nullable Y r9) {
        monitor-enter(this);
        int r0 = k(r9);     // Catch: Throwable -> L24
        long r1 = r0;
        Y r5 = null;
        if (r1 < this.c) goto L8;
        l(r8, r9);     // Catch: Throwable -> L24
        monitor-exit(this);
        return null;
    L8:
        if (r9 == null) goto L10;
        this.d += r1;     // Catch: Throwable -> L24
    L10:
        Map<T, a<Y>> r2 = this.a;     // Catch: Throwable -> L24
        if (r9 != null) goto L13;
        a<Y> r3 = null;
    L14:
        a<Y> r4 = r2.put(r8, r3);     // Catch: Throwable -> L24
        if (r4 == null) goto L19;
        this.d -= (long) r4.b;     // Catch: Throwable -> L24
        if (r4.a.equals(r9) == true) goto L19;
        l(r8, r4.a);     // Catch: Throwable -> L24
    L19:
        g();     // Catch: Throwable -> L24
        if (r4 == null) goto L22;
        r5 = r4.a;     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);
        return r5;
    L13:
        r3 = new a(r9, r0);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized Y n(@NonNull T r5) {
        monitor-enter(this);
        a<Y> r6 = this.a.remove(r5);     // Catch: Throwable -> L11
        if (r6 == null) goto L6;
        this.d -= (long) r6.b;     // Catch: Throwable -> L11
        Y r7 = r6.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r7;
    L6:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    protected synchronized void o(long r8) {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.d <= r8) goto L7;
        Iterator<Map.Entry<T, a<Y>>> r0 = this.a.entrySet().iterator();     // Catch: Throwable -> L9
        Map.Entry<T, a<Y>> r1 = r0.next();     // Catch: Throwable -> L9
        a<Y> r2 = r1.getValue();     // Catch: Throwable -> L9
        this.d -= (long) r2.b;     // Catch: Throwable -> L9
        T r3 = r1.getKey();     // Catch: Throwable -> L9
        r0.remove();     // Catch: Throwable -> L9
        l(r3, r2.a);     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }
}
