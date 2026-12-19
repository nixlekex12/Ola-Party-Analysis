package com.yy.hiyo.channel.component.bottombar.virtual;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.d0;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class VirtualInputEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private p h;
    private boolean i;

    @NotNull
    private final a j;

    public static final class a implements d0 {
        final /* synthetic */ VirtualInputEntrancePresenter a;

        a(VirtualInputEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void A() {
            d0.a.m(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void B() {
            d0.a.z(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void C(int r1) {
            d0.a.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void c() {
            d0.a.v(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void d() {
            d0.a.o(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void e() {
            d0.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void f() {
            d0.a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void g() {
            d0.a.p(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void h() {
            d0.a.s(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void i() {
            d0.a.t(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void j() {
            d0.a.w(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void k() {
            d0.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void l() {
            this.a.jf();
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void m() {
            d0.a.u(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void n() {
            d0.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void o() {
            d0.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void p() {
            d0.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void q() {
            d0.a.x(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void r() {
            d0.a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void s() {
            d0.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void t() {
            d0.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void u() {
            d0.a.y(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void v() {
            d0.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void w() {
            d0.a.q(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void x(boolean r1) {
            d0.a.c(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void y(@NotNull ActivityAction r1) {
            d0.a.g(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void z() {
            d0.a.A(this);
        }
    }

    public VirtualInputEntrancePresenter() {
        this.j = new a(this);
    }

    public final void jf() {
        ((BaseVirtualBottomPresenter) getPresenter(BaseVirtualBottomPresenter.class)).Yf();
    }

    public final void kf(boolean r2) {
        this.i = r2;
        p r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == null) goto L12;
        if (r2 == false) goto L9;
        int r3 = 0;
    L10:
        r0.setVisibility(r3);
        return;
    L9:
        r3 = 8;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        p r0 = new p(r1);
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        p r5 = this.h;
        if (r5 == null) goto L8;
        r5.setOnViewClickListener(this.j);
    L8:
        p r6 = this.h;
        if (r6 == null) goto L11;
        r6.t3();
    L11:
        p r7 = this.h;
        if (r7 != null) goto L15;
        return;
    L15:
        if (this.i == false) goto L17;
        int r2 = 0;
    L18:
        r7.setVisibility(r2);
        return;
    L17:
        r2 = 8;
        goto L18
    }
}
