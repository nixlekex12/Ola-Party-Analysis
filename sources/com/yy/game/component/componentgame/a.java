package com.yy.game.component.componentgame;

import com.yy.framework.core.m;
import com.yy.game.component.handlers.roomhandlers.a0;
import com.yy.game.component.handlers.roomhandlers.a1;
import com.yy.game.component.handlers.roomhandlers.b;
import com.yy.game.component.handlers.roomhandlers.b0;
import com.yy.game.component.handlers.roomhandlers.b1;
import com.yy.game.component.handlers.roomhandlers.c0;
import com.yy.game.component.handlers.roomhandlers.c1;
import com.yy.game.component.handlers.roomhandlers.d;
import com.yy.game.component.handlers.roomhandlers.d0;
import com.yy.game.component.handlers.roomhandlers.d1;
import com.yy.game.component.handlers.roomhandlers.e;
import com.yy.game.component.handlers.roomhandlers.e0;
import com.yy.game.component.handlers.roomhandlers.e1;
import com.yy.game.component.handlers.roomhandlers.f;
import com.yy.game.component.handlers.roomhandlers.f0;
import com.yy.game.component.handlers.roomhandlers.f1;
import com.yy.game.component.handlers.roomhandlers.g;
import com.yy.game.component.handlers.roomhandlers.g0;
import com.yy.game.component.handlers.roomhandlers.g1;
import com.yy.game.component.handlers.roomhandlers.h;
import com.yy.game.component.handlers.roomhandlers.h0;
import com.yy.game.component.handlers.roomhandlers.h1;
import com.yy.game.component.handlers.roomhandlers.i;
import com.yy.game.component.handlers.roomhandlers.i0;
import com.yy.game.component.handlers.roomhandlers.i1;
import com.yy.game.component.handlers.roomhandlers.j;
import com.yy.game.component.handlers.roomhandlers.j0;
import com.yy.game.component.handlers.roomhandlers.j1;
import com.yy.game.component.handlers.roomhandlers.k;
import com.yy.game.component.handlers.roomhandlers.k0;
import com.yy.game.component.handlers.roomhandlers.k1;
import com.yy.game.component.handlers.roomhandlers.l;
import com.yy.game.component.handlers.roomhandlers.l0;
import com.yy.game.component.handlers.roomhandlers.l1;
import com.yy.game.component.handlers.roomhandlers.m0;
import com.yy.game.component.handlers.roomhandlers.n;
import com.yy.game.component.handlers.roomhandlers.n0;
import com.yy.game.component.handlers.roomhandlers.n1;
import com.yy.game.component.handlers.roomhandlers.o;
import com.yy.game.component.handlers.roomhandlers.o0;
import com.yy.game.component.handlers.roomhandlers.o1;
import com.yy.game.component.handlers.roomhandlers.p;
import com.yy.game.component.handlers.roomhandlers.p0;
import com.yy.game.component.handlers.roomhandlers.p1;
import com.yy.game.component.handlers.roomhandlers.q;
import com.yy.game.component.handlers.roomhandlers.q0;
import com.yy.game.component.handlers.roomhandlers.q1;
import com.yy.game.component.handlers.roomhandlers.r;
import com.yy.game.component.handlers.roomhandlers.r0;
import com.yy.game.component.handlers.roomhandlers.r1;
import com.yy.game.component.handlers.roomhandlers.s;
import com.yy.game.component.handlers.roomhandlers.s0;
import com.yy.game.component.handlers.roomhandlers.s1;
import com.yy.game.component.handlers.roomhandlers.t;
import com.yy.game.component.handlers.roomhandlers.t0;
import com.yy.game.component.handlers.roomhandlers.t1;
import com.yy.game.component.handlers.roomhandlers.u;
import com.yy.game.component.handlers.roomhandlers.u0;
import com.yy.game.component.handlers.roomhandlers.u1;
import com.yy.game.component.handlers.roomhandlers.v;
import com.yy.game.component.handlers.roomhandlers.v0;
import com.yy.game.component.handlers.roomhandlers.v1;
import com.yy.game.component.handlers.roomhandlers.w;
import com.yy.game.component.handlers.roomhandlers.w0;
import com.yy.game.component.handlers.roomhandlers.w1;
import com.yy.game.component.handlers.roomhandlers.x0;
import com.yy.game.component.handlers.roomhandlers.x1;
import com.yy.game.component.handlers.roomhandlers.y;
import com.yy.game.component.handlers.roomhandlers.y0;
import com.yy.game.component.handlers.roomhandlers.y1;
import com.yy.game.component.handlers.roomhandlers.z;
import com.yy.game.component.handlers.roomhandlers.z0;
import com.yy.game.component.handlers.roomhandlers.z1;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.msg.controller.c;
import com.yy.hiyo.game.service.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends c {

    @NotNull
    private final x d;

    public a(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "playerCallback");
        super(r2, r3);
        this.d = r4;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new i(this.d), new r(this.d), new com.yy.game.component.handlers.roomhandlers.x(this.d), new y(this.d), new a0(this.d), new g0(this.d), new h0(this.d), new i0(this.d), new j0(this.d), new k0(this.d), new o0(this.d), new p0(this.d), new r0(this.d), new v0(this.d), new w0(this.d), new c1(this.d), new e1(this.d), new i1(this.d), new j1(this.d), new k1(this.d), new l1(this.d), new q0(this.d), new m0(this.d), new l(this.d), new j(this.d), new k(this.d), new o(this.d), new n(this.d), new n0(this.d), new v(this.d), new p(this.d), new t(this.d), new com.yy.game.component.handlers.roomhandlers.m(this.d), new q(this.d), new z(this.d), new f1(this.d), new d1(this.d), new g1(this.d), new h1(this.d), new x0(this.d), new o1(this.d), new b(this.d), new t0(this.d), new s0(this.d), new u0(this.d), new e0(this.d), new f0(this.d), new n1(this.d), new s(this.d), new u(this.d), new d0(this.d), new c0(this.d), new b0(this.d), new p1(this.d), new w(this.d), new f(this.d), new g(this.d), new d(this.d), new h(this.d), new e(this.d), new com.yy.game.component.handlers.roomhandlers.c(this.d), new l0(this.d), new q1(this.d), new r1(this.d), new a1(this.d), new z0(this.d), new y0(this.d), new b1(this.d), new w1(this.d), new v1(this.d), new x1(this.d), new s1(this.d), new t1(this.d), new z1(this.d), new y1(this.d), new u1(this.d)};
    }
}
