package com.joyy.hagorpc.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class c {

    @NotNull
    private final ConcurrentHashMap<com.joyy.hagorpc.p, CopyOnWriteArrayList<com.joyy.hagorpc.n>> a;

    public c() {
        this.a = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(d0 r0, c r1, kotlinx.atomicfu.c r2, int r3) {
        e(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(d0 r0, c r1, kotlinx.atomicfu.c r2, int r3) {
        f(r0, r1, r2, r3);
    }

    private final void d(final d0 r10) {
        if ((!r10.d().isEmpty()) == false) goto L8;
        if ((!r10.c().isEmpty()) == false) goto L8;
        final int r0 = 2;
    L14:
        final kotlinx.atomicfu.c r2 = kotlinx.atomicfu.b.c(0);
        if (r0 != 0) goto L18;
        g(this, r2, r0, r10);
        return;
    L18:
        com.joyy.hagorpc.birdge.b.a.a(h(), "inner notify action: " + r10 + ", wait recycle flag: " + r0);
        if ((!r10.d().isEmpty()) == false) goto L22;
        l.a.a(new o("innerNotify", new a(r10, this, r2, r0)), 0, 1, null);
    L22:
        if ((!r10.c().isEmpty()) == false) goto L25;
        l.a.a(new l0("innerNotify", new b(r10, this, r2, r0)), 0, 1, null);
        return;
    L25:
        return;
    L8:
        if ((!r10.d().isEmpty()) == false) goto L10;
    L13:
        r0 = 1;
        goto L14
    L10:
        if ((!r10.c().isEmpty()) == true) goto L13;
        r0 = 0;
        goto L14
    }

    private static final void e(d0 r4, c r5, kotlinx.atomicfu.c r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "$action");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$count");
        Iterator<T> r0 = r4.d().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.joyy.hagorpc.n) r0.next()).b(r4.b(), r4.a());
        goto L4
    L6:
        g(r5, r6, r7, r4);
    }

    private static final void f(d0 r4, c r5, kotlinx.atomicfu.c r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "$action");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$count");
        Iterator<T> r0 = r4.c().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.joyy.hagorpc.n) r0.next()).b(r4.b(), r4.a());
        goto L4
    L6:
        g(r5, r6, r7, r4);
    }

    private static final void g(c r3, kotlinx.atomicfu.c r4, int r5, d0 r6) {
        com.joyy.hagorpc.birdge.b r0 = com.joyy.hagorpc.birdge.b.a;
        r0.a(r3.h(), "notifyAction try recycle");
        if (r4.f() != r5) goto L6;
        r0.a(r3.h(), "notifyAction recycle finally");
        r6.e();
        return;
    }

    @NotNull
    public abstract List<d0> c(@NotNull com.joyy.hagorpc.z r1, @NotNull Map<com.joyy.hagorpc.p, ? extends List<? extends com.joyy.hagorpc.n>> r2);

    @NotNull
    public abstract String h();

    public void i(@NotNull com.joyy.hagorpc.z r2) {
        Intrinsics.checkNotNullParameter(r2, "bundle");
        Iterator<T> r3 = c(r2, this.a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        d((d0) r3.next());
        goto L4
    }

    public void j(@NotNull List<com.joyy.hagorpc.z> r4) {
        Intrinsics.checkNotNullParameter(r4, "bundleList");
        if (r4.isEmpty() == false) goto L6;
        com.joyy.hagorpc.birdge.b.a.a(h(), "notify ignore, bundle list is empty");
        return;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r0.addAll(c((com.joyy.hagorpc.z) r5.next(), this.a));
        goto L8
    L10:
        Iterator r6 = r0.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        d((d0) r6.next());
        goto L12
    }

    public void k(@NotNull com.joyy.hagorpc.p r3, @NotNull com.joyy.hagorpc.n r4) {
        Intrinsics.checkNotNullParameter(r3, "id");
        Intrinsics.checkNotNullParameter(r4, "notify");
        CopyOnWriteArrayList<com.joyy.hagorpc.n> r0 = this.a.get(r3);
        if (r0 != null) goto L6;
        r0 = new CopyOnWriteArrayList();
        this.a.put(r3, r0);
    L6:
        if (r0.contains(r4) == true) goto L9;
        r0.add(r4);
        return;
    }

    public void l(@NotNull com.joyy.hagorpc.p r2, @NotNull com.joyy.hagorpc.n r3) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "notify");
        CopyOnWriteArrayList<com.joyy.hagorpc.n> r4 = this.a.get(r2);
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }
}
