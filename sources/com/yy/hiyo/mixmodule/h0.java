package com.yy.hiyo.mixmodule;

import com.yy.base.utils.r0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements com.yy.framework.core.t {
    private boolean a;

    public h0() {
    }

    public static /* synthetic */ void a() {
        j();
    }

    public static /* synthetic */ void b() {
        f();
    }

    public static /* synthetic */ void c() {
        h();
    }

    public static /* synthetic */ void d(h0 r0) {
        l(r0);
    }

    private static final void f() {
        r0.a(com.yy.base.g.b);
    }

    private static final void h() {
        com.yy.appbase.permission.checker.v.j();
    }

    private static final void j() {
        com.yy.base.utils.network.g.N(com.yy.base.g.b);
    }

    private final void k() {
        boolean r0 = com.yy.base.g.t;
        if (this.a == true) goto L6;
        if (r0 == false) goto L6;
        com.yy.base.taskexecutor.u.q(new f0(this));
    L6:
        this.a = r0;
    }

    private static final void l(h0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m();
    }

    private final void m() {
        r0.c();
        r0.a(com.yy.base.g.b);
    }

    public final void e() {
        com.yy.base.taskexecutor.u.r(new g0(), 1000);
    }

    public final void g() {
        com.yy.base.taskexecutor.u.r(new e0(), 1000);
    }

    public final void i() {
        com.yy.base.taskexecutor.u.r(new d0(), 1000);
    }

    public final void n() {
        this.a = com.yy.base.g.t;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != com.yy.framework.core.e.e) goto L8;
        k();
        return;
    }
}
