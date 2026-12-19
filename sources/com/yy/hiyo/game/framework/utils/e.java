package com.yy.hiyo.game.framework.utils;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static synchronized <T> void a(CopyOnWriteArrayList<WeakReference<T>> r2, T r3) {
        monitor-enter(e.class);
        if (r2 == null) goto L13;
        if (r3 == null) goto L13;
    L10:
        th = move-exception;
        throw th;
    L7:
        if (b(r2, r3) == true) goto L13;
        r2.add(new WeakReference(r3));     // Catch: Throwable -> L10
    L13:
        monitor-exit(e.class);
    }

    public static synchronized <T> boolean b(List<WeakReference<T>> r2, T r3) {
        monitor-enter(e.class);
        Iterator<WeakReference<T>> r4 = r2.iterator();     // Catch: Throwable -> L14
    L6:
        if (r4.hasNext() == false) goto L13;
        T r1 = r4.next().get();     // Catch: Throwable -> L14
        if (r1 == null) goto L6;
        if (r1 != r3) goto L6;
        boolean r5 = true;
    L11:
        monitor-exit(e.class);
        return r5;
    L13:
        r5 = false;
    L14:
        th = move-exception;
        throw th;
    }

    public static synchronized <T> void c(CopyOnWriteArrayList<WeakReference<T>> r5, T r6) {
        monitor-enter(e.class);
        WeakReference<T> r1 = null;
        Iterator<WeakReference<T>> r2 = r5.iterator();     // Catch: Throwable -> L16
    L7:
        if (r2.hasNext() == false) goto L12;
        WeakReference<T> r3 = r2.next();     // Catch: Throwable -> L16
        T r4 = r3.get();     // Catch: Throwable -> L16
        if (r4 == null) goto L7;
        if (r4 != r6) goto L7;
        r1 = r3;
        goto L7
    L12:
        if (r1 == null) goto L14;
        r5.remove(r1);     // Catch: Throwable -> L16
    L14:
        monitor-exit(e.class);
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
