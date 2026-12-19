package com.yy.hiyo.channel.service.request.join;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {
    private Function1<? super Boolean, Unit> a;

    @NotNull
    private final Runnable b;

    @NotNull
    private final t c;

    public k() {
        this.b = new i(this);
        this.c = new j(this);
    }

    public static /* synthetic */ void a(k r0, y r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void b(k r0) {
        g(r0);
    }

    private static final void c(k r0, y r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d(true);
    }

    private final void d(boolean r4) {
        m.l("WsConnectListenerTask", "onConnected " + r4, new Object[0]);
        Function1<? super Boolean, Unit> r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("callback");
        r0 = null;
    L5:
        r0.invoke(Boolean.valueOf(r4));
        e();
    }

    private final void e() {
        u.Z(this.b);
        z.i().t(com.yy.appbase.notify.a.v, this.c);
    }

    private static final void g(k r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.w("WsConnectListenerTask", "time out", new Object[0]);
        r4.d(false);
    }

    public final void f(@NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        u.X(this.b, 15000);
        this.a = r4;
        z.i().p(com.yy.appbase.notify.a.v, this.c);
    }
}
