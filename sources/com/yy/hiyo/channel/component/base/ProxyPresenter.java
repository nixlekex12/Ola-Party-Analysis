package com.yy.hiyo.channel.component.base;

import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.component.topbar.f;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class ProxyPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    public Function0<Unit> h;
    public com.yy.hiyo.channel.cbase.widget.d i;
    public AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> j;

    @NotNull
    private final Set<com.yy.base.callback.a<Integer>> k;

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a {
        final /* synthetic */ com.yy.base.callback.a<Boolean> a;

        a(com.yy.base.callback.a<Boolean> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onError(int r1, @Nullable String r2) {
            com.yy.base.callback.a<Boolean> r3 = this.a;
            if (r3 == null) goto L6;
            r3.onResponse(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onSuccess() {
            com.yy.base.callback.a<Boolean> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onResponse(Boolean.TRUE);
            return;
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a {
        final /* synthetic */ com.yy.base.callback.a<Boolean> a;
        final /* synthetic */ ProxyPresenter b;
        final /* synthetic */ com.yy.hiyo.channel.base.bean.plugins.c c;

        b(com.yy.base.callback.a<Boolean> r1, ProxyPresenter r2, com.yy.hiyo.channel.base.bean.plugins.c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onError(int r1, @Nullable String r2) {
            com.yy.base.callback.a<Boolean> r3 = this.a;
            if (r3 == null) goto L6;
            r3.onResponse(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.InterfaceC1217a
        public void onSuccess() {
            com.yy.base.callback.a<Boolean> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onResponse(Boolean.TRUE);
        L6:
            if (ProxyPresenter.lf(this.b, this.c.a) == false) goto L9;
            ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).F7().setExtra("SEND_UN_SUPPORT_BELOW_3_3", Boolean.TRUE);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.widget.d {
        private final /* synthetic */ com.yy.hiyo.channel.cbase.widget.d a;
        final /* synthetic */ ProxyPresenter b;

        c(ProxyPresenter r1) {
            this.b = r1;
            this.a = r1.rf();
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void Jb() {
            this.a.Jb();
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        @NotNull
        public LiveData<Integer> P2() {
            return this.a.P2();
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void Te(@NotNull com.yy.base.callback.a<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.b.rf().Te(r2);
            ProxyPresenter.kf(this.b).add(r2);
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void W1(@NotNull com.yy.base.callback.a<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            this.b.rf().W1(r2);
            ProxyPresenter.kf(this.b).remove(r2);
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void Z3() {
            this.a.Z3();
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void j5(boolean r2) {
            this.a.j5(r2);
        }

        @Override // com.yy.hiyo.channel.cbase.widget.d
        public void z7(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "bannerIds");
            this.a.z7(r2);
        }
    }

    public static final class d implements com.yy.hiyo.channel.component.bottombar.b {
        d() {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void A() {
            com.yy.hiyo.channel.component.bottombar.b.a.m(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void B() {
            com.yy.hiyo.channel.component.bottombar.b.a.z(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void C(int r1) {
            com.yy.hiyo.channel.component.bottombar.b.a.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void c() {
            com.yy.hiyo.channel.component.bottombar.b.a.v(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void d() {
            com.yy.hiyo.channel.component.bottombar.b.a.o(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void e() {
            com.yy.hiyo.channel.component.bottombar.b.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void f() {
            com.yy.hiyo.channel.component.bottombar.b.a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void g() {
            com.yy.hiyo.channel.component.bottombar.b.a.p(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void h() {
            com.yy.hiyo.channel.component.bottombar.b.a.s(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void i() {
            com.yy.hiyo.channel.component.bottombar.b.a.t(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void j() {
            com.yy.hiyo.channel.component.bottombar.b.a.w(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void k() {
            com.yy.hiyo.channel.component.bottombar.b.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void l() {
            com.yy.hiyo.channel.component.bottombar.b.a.n(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void m() {
            com.yy.hiyo.channel.component.bottombar.b.a.u(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void n() {
            com.yy.hiyo.channel.component.bottombar.b.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void o() {
            com.yy.hiyo.channel.component.bottombar.b.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void p() {
            com.yy.hiyo.channel.component.bottombar.b.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void q() {
            com.yy.hiyo.channel.component.bottombar.b.a.x(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void r() {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void s() {
            com.yy.hiyo.channel.component.bottombar.b.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void t() {
            com.yy.hiyo.channel.component.bottombar.b.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void u() {
            com.yy.hiyo.channel.component.bottombar.b.a.y(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void v() {
            com.yy.hiyo.channel.component.bottombar.b.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void w() {
            com.yy.hiyo.channel.component.bottombar.b.a.q(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void x(boolean r1) {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void y(@NotNull ActivityAction r1) {
            com.yy.hiyo.channel.component.bottombar.b.a.g(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.d0
        public void z() {
            com.yy.hiyo.channel.component.bottombar.b.a.A(this);
        }
    }

    public static final class e implements f {
        final /* synthetic */ ProxyPresenter a;

        e(ProxyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void a() {
            f.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void b() {
            f.a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void c() {
            f.a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void clickBack() {
            this.a.pf().invoke();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void d() {
            f.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void e() {
            f.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void f() {
            f.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "bannerIds");
            this.a.rf().z7(r2);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void h() {
            f.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void i() {
            f.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void j() {
            f.a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void k() {
            f.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void l() {
            f.a.g(this);
        }
    }

    public ProxyPresenter() {
        this.k = new LinkedHashSet();
    }

    private final void Bf(final com.yy.hiyo.channel.base.bean.plugins.c r2, final com.yy.base.callback.a<Boolean> r3) {
        wf(r2, new ProxyPresenter$switchMode$1(this, r2, r3));
    }

    public static final /* synthetic */ void jf(ProxyPresenter r0, com.yy.hiyo.channel.base.bean.plugins.c r1, com.yy.base.callback.a r2) {
        r0.nf(r1, r2);
    }

    public static final /* synthetic */ Set kf(ProxyPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean lf(ProxyPresenter r0, int r1) {
        return r0.vf(r1);
    }

    private final void nf(com.yy.hiyo.channel.base.bean.plugins.c r4, com.yy.base.callback.a<Boolean> r5) {
        m.l("ProxyPresenter", "doSwitchMode " + r4, new Object[0]);
        sf().M(ProxyPresenter$doSwitchMode$1.INSTANCE);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().s6(r4, new b(r5, this, r4));
    }

    private final void tf() {
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Qh(new d());
    }

    private final void uf() {
        ((TopPresenter) getPresenter(TopPresenter.class)).hg(new e(this));
    }

    private final boolean vf(int r3) {
        if (r3 != 1) goto L5;
    L21:
        return false;
    L5:
        if (r3 == 10) goto L21;
        if (r3 == 11) goto L21;
        if (r3 == 12) goto L21;
        if (r3 == 13) goto L21;
        if (r3 == 101) goto L21;
        if (r3 == 103) goto L21;
        if (r3 == 200) goto L21;
        if (r3 == 100) goto L21;
        return true;
    }

    public final void Af(int r4, @NotNull String r5, @Nullable GameInfo r6, @Nullable com.yy.base.callback.a<Boolean> r7) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        com.yy.hiyo.channel.base.bean.plugins.c r0 = new com.yy.hiyo.channel.base.bean.plugins.c();
        r0.a = r4;
        r0.b = r5;
        long r8 = 0;
        if (r6 == null) goto L5;
        long r1 = r6.getRoomTemplate();
    L6:
        r0.c = r1;
        if (r6 == null) goto L9;
        String r2 = r6.getModulerVer();
    L11:
        if (r.e(r2) == false) goto L13;
    L12:
        r0.d = r8;
        Bf(r0, r7);
        return;
    L13:
        if (r6 == null) goto L12;
        String r9 = r6.getModulerVer();
        if (r9 == null) goto L12;
        r8 = Long.parseLong(r9);
        goto L12
    L9:
        r2 = null;
        goto L11
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        uf();
        tf();
    }

    public final void mf(@Nullable com.yy.base.callback.a<Boolean> r3) {
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().Dc(new a(r3));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Iterator<T> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.base.callback.a<Integer> r1 = (com.yy.base.callback.a) r0.next();
        rf().W1(r1);
        goto L4
    L6:
        this.k.clear();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @NotNull
    public final Function0<Unit> pf() {
        Function0<Unit> r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("backClickListener");
        return null;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.widget.d qf() {
        if (this.i == null) goto L6;
        return new c(this);
    L6:
        return new com.yy.hiyo.channel.cbase.widget.a();
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.widget.d rf() {
        com.yy.hiyo.channel.cbase.widget.d r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("channelListDrawerListener");
        return null;
    }

    @NotNull
    public final AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> sf() {
        AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("plugin");
        return null;
    }

    protected void wf(@NotNull com.yy.hiyo.channel.base.bean.plugins.c r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        Intrinsics.checkNotNullParameter(r3, "callback");
        String r4 = r2.b;
        Intrinsics.checkNotNullExpressionValue(r4, "params.id");
        if (com.yy.hiyo.channel.service.request.join.h.a(r4) == false) goto L5;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.short_tips_game_not_compat), 0);
        Boolean r5 = Boolean.FALSE;
    L6:
        r3.invoke(r5);
        return;
    L5:
        r5 = Boolean.TRUE;
        goto L6
    }

    public final void xf(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void yf(@NotNull com.yy.hiyo.channel.cbase.widget.d r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void zf(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }
}
