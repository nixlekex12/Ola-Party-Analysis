package com.hiyo.grace.common;

import com.hago.kmmbase.l;
import com.hiyo.grace.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GraceMessageCenter {

    @NotNull
    public static final GraceMessageCenter a = null;

    @NotNull
    private static final com.hago.kmmbase.k b = null;

    @NotNull
    private static final ConcurrentHashMap<Integer, e> c = null;

    @NotNull
    private static final ConcurrentHashMap<Integer, CopyOnWriteArrayList<h>> d = null;

    static {
        a = new GraceMessageCenter();
        b = new com.hago.kmmbase.k();
        c = new ConcurrentHashMap();
        d = new ConcurrentHashMap();
    }

    private GraceMessageCenter() {
    }

    public static /* synthetic */ void a(int r0) {
        h(r0);
    }

    public static /* synthetic */ void b(e r0) {
        i(r0);
    }

    public static final /* synthetic */ ConcurrentHashMap c() {
        return d;
    }

    private final void d(e r3) {
        CopyOnWriteArrayList<h> r0 = d.get(Integer.valueOf(r3.b()));
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ((h) r1.next()).a(r3);
        goto L6
    L10:
        return;
    }

    private static final void h(int r1) {
        e r2 = c.remove(Integer.valueOf(r1));
        if (r2 == null) goto L6;
        a.d(r2);
        return;
    }

    private static final void i(e r1) {
        Intrinsics.checkNotNullParameter(r1, "$graceMessage");
        a.d(r1);
    }

    public final void e(final int r3, @NotNull final h r4) {
        Intrinsics.checkNotNullParameter(r4, "observer");
        l.b(b, null, new GraceMessageCenter$registerObserver$1(r3, r4), 1, null);
    }

    public final void f(int r5) {
        ArrayList r0 = new ArrayList();
        Iterator<Map.Entry<Integer, e>> r1 = c.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<Integer, e> r2 = r1.next();
        if (r2.getValue().b() != r5) goto L4;
        r0.add(r2.getKey());
        goto L4
    L8:
        Iterator r6 = r0.iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        int r3 = ((Number) r6.next()).intValue();
        c.remove(Integer.valueOf(r3));
        goto L10
    }

    public final void g(@NotNull c0 r4, @NotNull final e r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "executor");
        Intrinsics.checkNotNullParameter(r5, "graceMessage");
        if (r6 <= 0) goto L5;
        final int r0 = r5.hashCode();
        Integer r1 = Integer.valueOf(r0);
        c.put(r1, r5);
        r4.execute(r6, new f(r0));
        return;
    L5:
        r4.execute(0, new g(r5));
    }
}
