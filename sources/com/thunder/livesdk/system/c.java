package com.thunder.livesdk.system;

import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final HashSet<WeakReference<a>> a = null;
    private static AtomicInteger b;
    private static int c;

    static {
        a = new HashSet();
        b = new AtomicInteger(0);
        c = 0;
    }

    public static void a(boolean r3) {
        int r0 = c;
        if (r3 == false) goto L5;
        int r4 = 1;
    L6:
        c = r4 + r0;
        b.a("count:" + c);
        HashSet<WeakReference<a>> r5 = a;
        monitor-enter(r5);
        int r2 = c;     // Catch: Throwable -> L35
        if (r2 != 1) goto L21;
        if (r0 != 0) goto L21;
        b.a("onForeground");     // Catch: Throwable -> L35
        if (r5.isEmpty() == false) goto L14;
        b.incrementAndGet();     // Catch: Throwable -> L35
    L14:
        Iterator<WeakReference<a>> r1 = r5.iterator();     // Catch: Throwable -> L35
    L16:
        if (r1.hasNext() == false) goto L33;
        WeakReference<a> r6 = r1.next();     // Catch: Throwable -> L35
        if (r6.get() != null) goto L19;
        b.a("onForeground null ref");     // Catch: Throwable -> L35
        goto L16
    L19:
        r6.get().a();     // Catch: Throwable -> L35
    L33:
        monitor-exit(r5);     // Catch: Throwable -> L35
        return;
    L21:
        if (r2 != 0) goto L33;
        if (r0 != 1) goto L33;
        b.a("onBackground");     // Catch: Throwable -> L35
        if (r5.isEmpty() == false) goto L26;
        b.decrementAndGet();     // Catch: Throwable -> L35
    L26:
        Iterator<WeakReference<a>> r7 = r5.iterator();     // Catch: Throwable -> L35
    L28:
        if (r7.hasNext() == false) goto L33;
        WeakReference<a> r8 = r7.next();     // Catch: Throwable -> L35
        if (r8.get() != null) goto L31;
        b.a("onBackground null ref");     // Catch: Throwable -> L35
        goto L28
    L31:
        r8.get().b();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;
    L5:
        r4 = -1;
        goto L6
    }

    public static void b(a r2) {
        HashSet<WeakReference<a>> r0 = a;
        monitor-enter(r0);
        r0.add(new WeakReference(r2));     // Catch: Throwable -> L9
        if (b.get() <= 0) goto L7;
        r2.a();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static void c(a r5) {
        HashSet<WeakReference<a>> r0 = a;
        monitor-enter(r0);
        WeakReference<a> r1 = null;
        Iterator<WeakReference<a>> r2 = r0.iterator();     // Catch: Throwable -> L15
    L7:
        if (r2.hasNext() == false) goto L11;
        WeakReference<a> r3 = r2.next();     // Catch: Throwable -> L15
        if (r5 != r3.get()) goto L7;
        r1 = r3;
        goto L7
    L11:
        if (r1 == null) goto L13;
        a.remove(r1);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
