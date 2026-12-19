package com.yy.hiyo.mixmodule.log;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e7;
import com.yy.appbase.unifyconfig.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hago.xlog.g;
import com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LogOptimizer {
    private final long a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final e<e7> d;

    public LogOptimizer() {
        this.a = 1048576;
        LazyThreadSafetyMode r0 = LazyThreadSafetyMode.NONE;
        this.b = k.a(r0, LogOptimizer$defaultLogCacheMaxLimit$2.INSTANCE);
        this.c = k.a(r0, LogOptimizer$defaultUploadFileMaxLimit$2.INSTANCE);
        this.d = new a(this);
    }

    public static /* synthetic */ void a(LogOptimizer r0, int r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void b(long r0) {
        j(r0);
    }

    public static /* synthetic */ void c(LogOptimizer r0, e7 r1) {
        d(r0, r1);
    }

    private static final void d(LogOptimizer r2, e7 r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.a().a() == false) goto L11;
        if (r3.a().b() == r2.e()) goto L11;
        r2.h(r3.a().b());
    L11:
        if (r3.a().a() == true) goto L13;
        return;
    L13:
        if (r3.a().c() == r2.f()) goto L17;
        r2.k(r3.a().c());
        return;
    }

    private final int e() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final int f() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final void h(final int r2) {
        u.q(new b(this, r2));
    }

    private static final void i(LogOptimizer r12, int r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        long r0 = w1.Z();
        long r2 = 300;
        long r4 = r12.a;
        if (r0 >= (r2 * r4)) goto L7;
        int r14 = 30;
    L5:
        long r15 = r14;
    L6:
        final long r16 = r15 * r4;
        u.W(new c(r16));
        return;
    L7:
        long r3 = r2 * r4;
        long r6 = Segment.SHARE_MINIMUM;
        boolean r17 = true;
        if (r0 < (r6 * r4)) goto L10;
    L12:
        boolean r5 = false;
    L13:
        if (r5 == false) goto L15;
        r14 = 50;
        goto L5
    L15:
        long r7 = r6 * r4;
        if (r0 < (((long) 2048) * r4)) goto L18;
    L20:
        r17 = false;
    L21:
        if (r17 == false) goto L23;
        r14 = 100;
        goto L5
    L23:
        if (r13 <= 0) goto L25;
        r15 = r13;
        goto L6
    L25:
        r14 = 150;
        goto L5
    L18:
        if (r7 > r0) goto L20;
    L10:
        if (r3 > r0) goto L12;
        r5 = true;
        goto L13
    }

    private static final void j(long r0) {
        g.x(r0);
    }

    private final void k(int r2) {
        FeedbackProxyManager.c.a().g(r2);
    }

    public final void g() {
        UnifyConfig.INSTANCE.registerListener(BssCode.LOG_OPTIMIZATION_CONFIG, this.d);
    }
}
