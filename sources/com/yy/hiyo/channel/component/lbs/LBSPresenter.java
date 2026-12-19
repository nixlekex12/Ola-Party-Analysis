package com.yy.hiyo.channel.component.lbs;

import android.text.style.TextAppearanceSpan;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.h;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.weight.span.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LBSPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private boolean h;
    private boolean i;

    @Nullable
    private SwitchLBSMsg j;

    @NotNull
    private final h k;

    @NotNull
    private final c l;

    public interface a {
        void a(boolean r1);
    }

    public static final class b implements l.d {
        final /* synthetic */ LBSPresenter a;
        final /* synthetic */ a b;

        b(LBSPresenter r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(LBSPresenter r0) {
            d(r0);
        }

        private static final void d(LBSPresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            LBSPresenter.mf(r1);
        }

        @Override // com.yy.hiyo.channel.base.l.d
        public void a(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            if (this.a.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r.k(r5, "1") == false) goto L24;
            LBSPresenter.pf(this.a, true);
            ((TopPresenter) this.a.getPresenter(TopPresenter.class)).vg(this.a.vf());
            if (LBSPresenter.lf(this.a) == true) goto L18;
            e0 r6 = this.a.getChannel();
            boolean r7 = false;
            if (r6 == null) goto L16;
            d1 r8 = r6.t3();
            if (r8 == null) goto L16;
            if (r8.N() != true) goto L16;
            r7 = true;
        L16:
            if (r7 == false) goto L24;
        L18:
            if (this.a.Ze().baseInfo.isSameCity == true) goto L24;
            if (this.a.getChannel().v().entry != 23) goto L22;
        L23:
            final LBSPresenter r9 = this.a;
            u.X(n.f(r9, new com.yy.hiyo.channel.component.lbs.b(r9)), 3500);
            goto L24
        L22:
            if (this.a.getChannel().i3().i == true) goto L23;
        L24:
            a r10 = this.b;
            if (r10 == null) goto L27;
            r10.a(LBSPresenter.kf(this.a));
        L27:
            LBSPresenter.nf(this.a, true);
        }

        @Override // com.yy.hiyo.channel.base.l.d
        public void b(long r1, @Nullable String r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            a r2 = this.b;
            if (r2 == null) goto L9;
            r2.a(LBSPresenter.kf(this.a));
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ LBSPresenter a;

        c(LBSPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            ((TopPresenter) this.a.getPresenter(TopPresenter.class)).vg(this.a.vf());
        }
    }

    public LBSPresenter() {
        this.k = new com.yy.hiyo.channel.component.lbs.a(this);
        this.l = new c(this);
    }

    private final boolean e0() {
        if (getChannel().t3().d4() != 15) goto L5;
    L8:
        return true;
    L5:
        if (getChannel().t3().d4() == 10) goto L8;
        return false;
    }

    public static /* synthetic */ void jf(LBSPresenter r0, String r1, q r2) {
        rf(r0, r1, r2);
    }

    public static final /* synthetic */ boolean kf(LBSPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean lf(LBSPresenter r0) {
        return r0.e0();
    }

    public static final /* synthetic */ void mf(LBSPresenter r0) {
        r0.tf();
    }

    public static final /* synthetic */ void nf(LBSPresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void pf(LBSPresenter r0, boolean r1) {
        r0.h = r1;
    }

    private final void qf(a r8) {
        if (this.i == false) goto L7;
        if (r8 == null) goto L6;
        r8.a(this.h);
    L6:
        ((TopPresenter) getPresenter(TopPresenter.class)).vg(vf());
        return;
    L7:
        e0 r0 = getChannel();
        if (r0 == null) goto L14;
        l r1 = r0.y3();
        if (r1 == null) goto L15;
        r1.XL(e(), "hago_channel_lbs", getChannel().getOwnerUid(), new b(this, r8));
        return;
    L15:
        return;
    }

    private static final void rf(LBSPresenter r1, String r2, q r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3.b != q.b.U) goto L18;
        NotifyDataDefine.a0 r4 = r3.c.B;
        r1.uf(r4.a);
        if (r4.a == false) goto L13;
        SwitchLBSMsg r5 = r1.j;
        if (r5 == null) goto L11;
        r5.setClickState(1);
    L11:
        if (e.v(((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getContext()) == true) goto L13;
        r1.sf();
    L13:
        j r6 = ((IPublicScreenModulePresenter) r1.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r6 == null) goto L16;
        r6.t7(r4.a);
    L16:
        com.yy.base.env.l.g0(r1.e(), r4.a);
        return;
    }

    private final void sf() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        BaseImMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().L(e(), 1, r0.nick);
        j r2 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 == null) goto L6;
        r2.b8(r1);
        return;
    }

    private final void tf() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        this.j = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().q(e(), r0.nick);
        j r1 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r1 == null) goto L6;
        SwitchLBSMsg r2 = this.j;
        Intrinsics.e(r2);
        r1.b8(r2);
        return;
    }

    private final void uf(boolean r6) {
        ChainSpan r0 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r1 = '@' + x0.k(R.string.tips_lbs_channge_notify_mention);
        TextAppearanceSpan r3 = f.d().e(11).c(i.e("#EA7F07")).b();
        Intrinsics.checkNotNullExpressionValue(r3, "of().size(11).color(Colo…Color(\"#EA7F07\")).build()");
        IChainSpan r2 = r0.w(r1, new Object[]{r3}).d();
        if (r6 == false) goto L5;
        int r7 = R.string.tips_lbs_open_notify;
    L6:
        r2.append(x0.k(r7)).a(new LBSPresenter$sendSwitchLBSNotifyMsg$1(this)).build();
        return;
    L5:
        r7 = R.string.tips_lbs_close_notify;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        com.yy.hiyo.channel.cbase.context.c r4 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r4 == null) goto L8;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r5 = r4.E5();
        if (r5 == null) goto L9;
        r5.G4(this.l);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        l r5 = (l) r4.U(l.class);
        if (r5 == null) goto L8;
        r5.Cb(this.k);
    L8:
        if (e0() == true) goto L18;
        e0 r6 = getChannel();
        boolean r0 = true;
        if (r6 == null) goto L16;
        d1 r7 = r6.t3();
        if (r7 == null) goto L16;
        if (r7.N() != true) goto L16;
    L17:
        if (r0 == true) goto L18;
        return;
    L16:
        r0 = false;
    L18:
        qf(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L7;
        r1.Fl(this.k);
    L7:
        com.yy.hiyo.channel.cbase.context.c r2 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r2 == null) goto L13;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r3 = r2.E5();
        if (r3 == null) goto L14;
        r3.t6(this.l);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public boolean vf() {
        if (com.yy.base.utils.d1.g("key_show_channel_lbs_switch_notice", true) == true) goto L5;
    L18:
        return false;
    L5:
        if (this.h == false) goto L18;
        if (e0() == true) goto L20;
        e0 r0 = getChannel();
        if (r0 == null) goto L15;
        d1 r1 = r0.t3();
        if (r1 == null) goto L15;
        if (r1.N() != true) goto L15;
        boolean r2 = true;
    L16:
        if (r2 == false) goto L18;
        return true;
    L15:
        r2 = false;
        goto L16
    L20:
        return true;
    }
}
