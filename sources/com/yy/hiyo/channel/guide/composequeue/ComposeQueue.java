package com.yy.hiyo.channel.guide.composequeue;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.u;
import com.yy.hiyo.channel.base.service.v;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ComposeQueue implements u {

    @NotNull
    private final AtomicInteger a;

    @NotNull
    private final PriorityQueue<c> b;
    private boolean c;

    @Nullable
    private d d;
    private long e;

    @NotNull
    private final PriorityQueue<? extends v> f;

    public ComposeQueue() {
        this.a = new AtomicInteger();
        final ComposeQueue$queue$1 r1 = ComposeQueue$queue$1.INSTANCE;
        PriorityQueue<c> r0 = new PriorityQueue(8, new a(r1));
        this.b = r0;
        this.f = r0;
    }

    public static /* synthetic */ int c(Function2 r0, Object r1, Object r2) {
        return k(r0, r1, r2);
    }

    public static final /* synthetic */ boolean d(ComposeQueue r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(ComposeQueue r0) {
        r0.j();
    }

    public static final /* synthetic */ void f(ComposeQueue r0) {
        r0.l();
    }

    public static final /* synthetic */ void g(ComposeQueue r0, boolean r1) {
        r0.c = r1;
    }

    private final void j() {
        final c r0 = this.b.poll();
        if (r0 == null) goto L6;
        m.l("ComposeQueue", "next start " + r0, new Object[0]);
        this.c = true;
        r0.b(new ComposeQueue$next$1$1(r0, this));
        n(r0);
        return;
    }

    private static final int k(Function2 r1, Object r2, Object r3) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        return ((Number) r1.invoke(r2, r3)).intValue();
    }

    private final void l() {
        com.yy.base.taskexecutor.u.Z(this.d);
    }

    private final void n(final v r4) {
        com.yy.base.taskexecutor.u.Z(this.d);
        d r0 = new d(r4, new ComposeQueue$watchTimeOut$1(this, r4));
        this.d = r0;
        com.yy.base.taskexecutor.u.X(r0, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    @Override // com.yy.hiyo.channel.base.service.u
    public boolean a(@NotNull Function1<? super v, Boolean> r6) {
        Intrinsics.checkNotNullParameter(r6, "predicate");
        Iterator<T> r0 = this.b.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r3 = r0.next();
        if (r2 >= 0) goto L9;
        r.v();
    L9:
        if (r6.invoke(((c) r3).d()).booleanValue() == true) goto L13;
        r2 = r2 + 1;
    L13:
        if (r2 == (-1)) goto L18;
        return true;
    L18:
        return false;
    L12:
        r2 = -1;
        goto L13
    }

    @Override // com.yy.hiyo.channel.base.service.u
    public void b(@NotNull v r9) {
        Intrinsics.checkNotNullParameter(r9, "task");
        m.l("ComposeQueue", "push isExecuting " + this.c + ", " + r9, new Object[0]);
        this.b.add(new c(this.a.incrementAndGet(), r9, 0, 4, null));
        if (this.c == true) goto L6;
        j();
        return;
    }

    public void h() {
        m.l("ComposeQueue", "clear " + this.b.size(), new Object[0]);
        this.b.clear();
        l();
        this.d = null;
        this.c = false;
    }

    public final long i() {
        return this.e;
    }

    public final void m(long r1) {
        this.e = r1;
    }
}
