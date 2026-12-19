package com.yy.hiyo.channel.component.topbar.virtual;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class BaseVirtualTopPresenter extends TopPresenter {

    @NotNull
    public static final a C = null;

    @NotNull
    private final d A;

    @NotNull
    private final c B;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ BaseVirtualTopPresenter a;

        b(BaseVirtualTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            m.d("VirtualTopPresenter", "initOnline error channelId: " + r2 + ", errorCode: " + r3 + ", errorTips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r5, @Nullable ChannelDetailInfo r6) {
            if (r6 != null) goto L5;
            m.d("VirtualTopPresenter", "initOnline info is null id: " + r5, new Object[0]);
            return;
        L5:
            m.l("VirtualTopPresenter", "initOnline : " + r6.dynamicInfo.onlines, new Object[0]);
            com.yy.hiyo.channel.component.topbar.g r7 = BaseVirtualTopPresenter.zg(this.a);
            if (r7 == null) goto L10;
            r7.D4(r6.dynamicInfo.onlines);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.component.topbar.a {
        final /* synthetic */ BaseVirtualTopPresenter a;

        c(BaseVirtualTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void a() {
            BaseVirtualTopPresenter.Cg(this.a);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void b() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void c() {
            BaseVirtualTopPresenter.Dg(this.a);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void clickBack() {
            this.a.Ef();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void d() {
            BaseVirtualTopPresenter.Ag(this.a);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void e() {
            this.a.Jf();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void f() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "bannerIds");
            BaseVirtualTopPresenter.Bg(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void h() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void i() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void j() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void k() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void l() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.h(this);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.callback.f {
        final /* synthetic */ BaseVirtualTopPresenter a;

        d(BaseVirtualTopPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void A(String r1, List r2) {
            com.yy.hiyo.channel.base.callback.e.v(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
            com.yy.hiyo.channel.base.callback.g.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void C(String r1, NotifyDataDefine.SetHiddenChannelNick r2) {
            com.yy.hiyo.channel.base.callback.e.s(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void D(String r1, NotifyDataDefine.DisbandGroup r2) {
            com.yy.hiyo.channel.base.callback.e.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void E(String r1, NotifyDataDefine.SetAnnouncement r2) {
            com.yy.hiyo.channel.base.callback.e.l(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public void F(@Nullable String r4, long r5) {
            m.l("VirtualTopPresenter", "handleNotifyOnline channelId: " + r4 + ", cur channelId: " + this.a.e() + ", onlineNum: " + r5, new Object[0]);
            if (Intrinsics.c(r4, this.a.e()) == false) goto L8;
            com.yy.hiyo.channel.component.topbar.g r6 = BaseVirtualTopPresenter.zg(this.a);
            if (r6 == null) goto L9;
            r6.D4(r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void G(String r1, NotifyDataDefine.InviteApprove r2) {
            com.yy.hiyo.channel.base.callback.e.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void b(String r1, q r2) {
            com.yy.hiyo.channel.base.callback.e.f(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void c(String r1, NotifyDataDefine.SetGuestSpeakLimit r2) {
            com.yy.hiyo.channel.base.callback.e.m(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void f(String r1, NotifyDataDefine.ChannelNewPost r2) {
            com.yy.hiyo.channel.base.callback.e.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void g(String r1, NotifyDataDefine.CreateGroup r2) {
            com.yy.hiyo.channel.base.callback.e.h(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void h(String r1, NotifyDataDefine.FamilyShowNotify r2) {
            com.yy.hiyo.channel.base.callback.e.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void i(String r1, NotifyDataDefine.SetName r2) {
            com.yy.hiyo.channel.base.callback.e.o(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void j(String r1, NotifyDataDefine.SetPicSendMode r2) {
            com.yy.hiyo.channel.base.callback.e.t(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void k(String r1, NotifyDataDefine.SetJoinMode r2) {
            com.yy.hiyo.channel.base.callback.e.n(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void m(String r1, NotifyDataDefine.InviteApproveStatus r2) {
            com.yy.hiyo.channel.base.callback.e.e(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void n(String r1, NotifyDataDefine.SetSpeakMode r2) {
            com.yy.hiyo.channel.base.callback.e.q(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void o(String r1, NotifyDataDefine.SetVoiceEnterMode r2) {
            com.yy.hiyo.channel.base.callback.e.r(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void p(String r1, NotifyDataDefine.SetRole r2) {
            com.yy.hiyo.channel.base.callback.e.p(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void r(String r1, NotifyDataDefine.SetHiddenChannelTitle r2) {
            com.yy.hiyo.channel.base.callback.e.u(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void s(String r1, List r2) {
            com.yy.hiyo.channel.base.callback.e.k(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void w(String r1, NotifyDataDefine.ChannelNewPost r2) {
            com.yy.hiyo.channel.base.callback.e.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void z(String r1, long r2, boolean r4, long r5) {
            com.yy.hiyo.channel.base.callback.e.g(this, r1, r2, r4, r5);
        }
    }

    static {
        C = new a(null);
    }

    public BaseVirtualTopPresenter() {
        this.A = new d(this);
        this.B = new c(this);
    }

    public static final /* synthetic */ void Ag(BaseVirtualTopPresenter r0) {
        r0.Gf();
    }

    public static final /* synthetic */ void Bg(BaseVirtualTopPresenter r0, String r1) {
        r0.Hf(r1);
    }

    public static final /* synthetic */ void Cg(BaseVirtualTopPresenter r0) {
        r0.If();
    }

    public static final /* synthetic */ void Dg(BaseVirtualTopPresenter r0) {
        r0.Lf();
    }

    private final void Fg() {
        ((l) ServiceManagerProxy.getService(l.class)).tm(e()).x().zb(new b(this));
        ((l) ServiceManagerProxy.getService(l.class)).wD(this.A);
    }

    private final void Gg() {
        if ((yf() instanceof i) == false) goto L6;
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.topbar.virtual.VirtualTopView");
        ((i) r0).getBinding().m.setVisibility(0);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.topbar.g zg(BaseVirtualTopPresenter r0) {
        return r0.yf();
    }

    public void Eg(@NotNull YYPlaceHolderView r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        kg(new i(r1));
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        Intrinsics.e(r0);
        r0.setPresenter(this);
        com.yy.hiyo.channel.component.topbar.g r2 = yf();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.component.topbar.virtual.VirtualTopView");
        r4.c((i) r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void Tf() {
        if (Ze().baseInfo.isPrivate == true) goto L5;
    L10:
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Tf(InvitePanelFrom.THREE_DIMEN_SHARE_CLICK, null);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y4("1", "2");
        return;
    L5:
        if (getChannel().t3().d4() > 5) goto L10;
        if (Ze().baseInfo.isAmongUs() == true) goto L10;
        ToastUtils.k(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_channel_share_private, 0);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(@Nullable String r1, long r2, int r4) {
        super.onRoleChanged(r1, r2, r4);
        Gg();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        this.z = new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        Eg((YYPlaceHolderView) r4);
        com.yy.hiyo.channel.component.topbar.g r5 = yf();
        Intrinsics.e(r5);
        r5.setOnViewClickListener(this.B);
        Object r6 = yf();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r7 = (ViewGroup) r6;
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = r7.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, r7, ef());
        initView();
        Gg();
        Fg();
    }
}
