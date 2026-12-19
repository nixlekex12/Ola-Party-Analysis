package com.yy.appbase.datacenter;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final Map<Class<? extends c>, d<? extends c>> b = null;

    @NotNull
    private static final ConcurrentHashMap<Class<? extends c>, c> c = null;
    private static boolean d;

    static {
        a = new a();
        b = new LinkedHashMap();
        c = new ConcurrentHashMap();
    }

    private a() {
    }

    public final void a() {
        d = true;
        Iterator<Map.Entry<Class<? extends c>, c>> r0 = c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().a();
        goto L4
    }

    @NotNull
    public final <T extends c> T b(@NotNull Class<T> r5) {
        Intrinsics.checkNotNullParameter(r5, "cls");
        ConcurrentHashMap<Class<? extends c>, c> r0 = c;
        if (r0.containsKey(r5) == false) goto L6;
        c r6 = r0.get(r5);
        Intrinsics.f(r6, "null cannot be cast to non-null type T of com.yy.appbase.datacenter.DataCenter.getRepository");
        return (T) r6;
    L6:
        Map<Class<? extends c>, d<? extends c>> r1 = b;
        monitor-enter(r1);
        d<? extends c> r2 = r1.get(r5);     // Catch: Throwable -> L22
        if ((r2 instanceof d) == false) goto L11;
        d<? extends c> r3 = r2;     // Catch: Throwable -> L22
    L12:
        if (r3 == null) goto L21;
        Unit r4 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(r1);
        T r7 = (T) r3.a();
        if (d == false) goto L18;
        r7.a();
    L18:
        r0.put((Class<? extends c>) r5, r7);
        return r7;
    L21:
        throw new IllegalStateException("must register first with class " + r5);     // Catch: Throwable -> L22
    L11:
        r3 = null;
    L22:
        th = move-exception;
        throw th;
    }

    public final void c() {
        Iterator<Map.Entry<Class<? extends c>, c>> r0 = c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().onAppDestroy();
        goto L4
    }

    public final void d(long r3) {
        Iterator<Map.Entry<Class<? extends c>, c>> r0 = c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().c(r3);
        goto L4
    }

    public final void e(long r3) {
        Iterator<Map.Entry<Class<? extends c>, c>> r0 = c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().e(r3);
        goto L4
    }

    public final void f(boolean r3) {
        Iterator<Map.Entry<Class<? extends c>, c>> r0 = c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().b(r3);
        goto L4
    }

    public final void g(boolean r3) {
        Iterator<Map.Entry<Class<? extends c>, c>> r0 = c.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().d(r3);
        goto L4
    }

    public final <T extends c> void h(@NotNull Class<T> r3, @NotNull d<T> r4) {
        Intrinsics.checkNotNullParameter(r3, "cls");
        Intrinsics.checkNotNullParameter(r4, "creator");
        Map<Class<? extends c>, d<? extends c>> r0 = b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0.containsKey(r3) == true) goto L7;
        r0.put(r3, r4);     // Catch: Throwable -> L10
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
    }
}
