package com.yy.hiyo.channel.plugins.base;

import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.b;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class RoomProxyPresenter extends ProxyPresenter {

    public static final class a implements b {
        final /* synthetic */ RoomProxyPresenter a;

        a(RoomProxyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void A() {
            b.a.m(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void B() {
            b.a.z(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void C(int r1) {
            b.a.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void c() {
            b.a.v(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void d() {
            b.a.o(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void e() {
            b.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void f() {
            b.a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void g() {
            b.a.p(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void h() {
            b.a.s(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void i() {
            b.a.t(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void j() {
            b.a.w(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void k() {
            b.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void l() {
            b.a.n(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void m() {
            b.a.u(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void n() {
            b.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void o() {
            b.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void p() {
            b.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void q() {
            b.a.x(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void r() {
            b.a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void s() {
            b.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void t() {
            b.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void u() {
            b.a.y(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void v() {
            b.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void w() {
            b.a.q(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void x(boolean r1) {
            b.a.c(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void y(@NotNull ActivityAction r1) {
            b.a.g(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void z() {
            b.a.A(this);
        }
    }

    public RoomProxyPresenter() {
    }

    private final void tf() {
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Qh(new a(this));
    }

    @Override // com.yy.hiyo.channel.component.base.ProxyPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        tf();
    }

    @Override // com.yy.hiyo.channel.component.base.ProxyPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((c) r1);
    }
}
