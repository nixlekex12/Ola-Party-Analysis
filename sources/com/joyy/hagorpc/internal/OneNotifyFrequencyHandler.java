package com.joyy.hagorpc.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class OneNotifyFrequencyHandler implements i {

    @NotNull
    private final k a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final int d;

    @NotNull
    private final i e;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private Runnable g;

    @NotNull
    private kotlinx.atomicfu.d h;

    @NotNull
    private kotlinx.atomicfu.d i;

    @NotNull
    private final com.joyy.hagorpc.d j;
    private final long k;

    public OneNotifyFrequencyHandler(@NotNull k r4, @NotNull String r5, int r6, @NotNull i r7, long r8) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "serviceName");
        Intrinsics.checkNotNullParameter(r7, "finalHandler");
        this.a = r4;
        this.f = kotlin.k.b(OneNotifyFrequencyHandler$mWaitNotifyList$2.INSTANCE);
        this.h = kotlinx.atomicfu.b.e(0);
        this.i = kotlinx.atomicfu.b.e(0);
        String r0 = "RPCNotifyFrequencyHandler_" + r5 + '_' + r6;
        this.b = r0;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.k = r8;
        this.j = r4.j().c(r8);
        com.joyy.hagorpc.birdge.b.a.c(r0, "init frequency duration: " + r8);
    }

    public static /* synthetic */ void c(OneNotifyFrequencyHandler r0, com.joyy.hagorpc.h r1, com.joyy.hagorpc.z r2) {
        f(r0, r1, r2);
    }

    private final CopyOnWriteArrayList<com.joyy.hagorpc.z> d() {
        return (CopyOnWriteArrayList) this.f.getValue();
    }

    private static final void f(OneNotifyFrequencyHandler r13, com.joyy.hagorpc.h r14, com.joyy.hagorpc.z r15) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        Intrinsics.checkNotNullParameter(r14, "$frequencyDelegate");
        Intrinsics.checkNotNullParameter(r15, "$bundle");
        List<com.joyy.hagorpc.z> r0 = kotlin.collections.r.U0(r13.d());
        r13.d().clear();
        List<com.joyy.hagorpc.z> r1 = r14.f(r0);
        com.joyy.hagorpc.birdge.b.a.a(r13.b, "actual notify action run, notify the waited list: " + r1.size());
        if (r1.size() <= 1) goto L14;
        int r2 = r14.a(r13.c, r13.d);
        if (r2 >= 0) goto L11;
        Iterator<com.joyy.hagorpc.z> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L18;
        r13.e.a(r3.next());
    L18:
        long r11 = com.hago.kmmbase.o.a.a();
        r14.e(r15.c().a.a, r13.g(r0), r13.h.b(), r11, r13.i.b());
        r13.h.d(r11);
        r13.i.d(0);
        return;
    L11:
        if (r1.size() <= r2) goto L13;
        r1 = r1.subList(r1.size() - r2, r1.size());
    L13:
        r13.e.b(r1);
        goto L18
    L14:
        Iterator<com.joyy.hagorpc.z> r4 = r1.iterator();
    L16:
        if (r4.hasNext() == false) goto L18;
        r13.e.a(r4.next());
        goto L16
    }

    private final List<Integer> g(List<com.joyy.hagorpc.z> r3) {
        ArrayList r0 = new ArrayList(r3.size());
        Iterator<com.joyy.hagorpc.z> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(Integer.valueOf(r4.next().a().b));
        goto L4
    L6:
        return r0;
    }

    @Override // com.joyy.hagorpc.internal.i
    public void a(@NotNull final com.joyy.hagorpc.z r8) {
        Intrinsics.checkNotNullParameter(r8, "bundle");
        final com.joyy.hagorpc.h r0 = this.a.j();
        if (r0.g(this.c, this.d) == false) goto L12;
        Iterator<com.joyy.hagorpc.z> r1 = d().iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        com.joyy.hagorpc.z r2 = r1.next();
        if (r2.c().b != r8.c().b) goto L6;
        if (Intrinsics.c(r2.c().a.a, r8.c().a.a) == false) goto L6;
        d().remove(r2);
        com.joyy.hagorpc.birdge.b.a.c(this.b, "remove duplicate item: " + r2.c().b + ", seqid: " + r8.c().a.b);
    L12:
        d().add(r8);
        com.joyy.hagorpc.birdge.b.a.a(this.b, "cache size: " + d().size() + ", uri: " + r8.c().b);
        this.i.a(0, com.hago.kmmbase.o.a.a());
        Runnable r3 = this.g;
        if (r3 != null) goto L15;
        r3 = new q(this, r0, r8);
        this.g = r3;
    L15:
        this.j.execute(r3);
    }

    @Override // com.joyy.hagorpc.internal.i
    public void b(@NotNull List<com.joyy.hagorpc.z> r2) {
        Intrinsics.checkNotNullParameter(r2, "bundleList");
    }

    public final boolean e() {
        if (d().size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void h(long r5) {
        if (this.k == r5) goto L6;
        this.j.a(r5);
        com.joyy.hagorpc.birdge.b.a.c(this.b, "updateTime: " + r5);
        return;
    }
}
