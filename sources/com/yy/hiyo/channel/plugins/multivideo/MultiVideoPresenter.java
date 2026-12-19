package com.yy.hiyo.channel.plugins.multivideo;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.randomavator.RandomAvatarPresenter;
import com.yy.hiyo.channel.plugins.multivideo.bottombar.MultiVideoBottomAddPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.seat.MultiVideoSeatPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.top.MultiVideoTopPresenter;
import com.yy.hiyo.channel.plugins.multivideo.light.LightPanelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.mediaservice.d0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoPresenter extends IMultiVideoPresenter implements com.yy.framework.core.t, j1 {

    @NotNull
    public static final a u = null;

    @Nullable
    private com.yy.hiyo.multivideo.b l;
    private g m;

    @NotNull
    private final kotlin.j n;
    private boolean o;
    private boolean p;

    @NotNull
    private com.yy.appbase.util.m q;

    @Nullable
    private z r;
    private final Runnable s;

    @Nullable
    private e t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.weight.tablayout.e {
        b() {
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r1) {
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r3) {
            if (1 != r3) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "online_list_friendtab_click"));
            return;
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ com.yy.base.callback.a<Boolean> a;

        c(com.yy.base.callback.a<Boolean> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            com.yy.base.logger.m.d("MultiVideoPresenter", "enableCamera but permission denied!", new Object[0]);
            this.a.onResponse(Boolean.FALSE);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.onResponse(Boolean.TRUE);
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ com.yy.base.callback.a<Boolean> a;

        d(com.yy.base.callback.a<Boolean> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            com.yy.base.logger.m.d("MultiVideoPresenter", "enablePublishMic but permission denied!", new Object[0]);
            this.a.onResponse(Boolean.FALSE);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.onResponse(Boolean.TRUE);
        }
    }

    static {
        u = new a(null);
    }

    public MultiVideoPresenter() {
        this.n = kotlin.k.b(MultiVideoPresenter$mScreenSwipeHelper$2.INSTANCE);
        this.o = true;
        this.q = new com.yy.appbase.util.m();
        this.s = com.yy.hiyo.mvp.base.callback.n.f(this, new k(this));
    }

    public static /* synthetic */ void Ff(long r0) {
        dg(r0);
    }

    public static /* synthetic */ void Gf(MultiVideoPresenter r0) {
        Wf(r0);
    }

    public static /* synthetic */ void Hf(MultiVideoPresenter r0, View r1) {
        Yf(r0, r1);
    }

    public static /* synthetic */ void If(MultiVideoPresenter r0, Boolean r1) {
        cg(r0, r1);
    }

    public static /* synthetic */ void Jf(MultiVideoPresenter r0, Boolean r1) {
        Pf(r0, r1);
    }

    public static /* synthetic */ void Kf(MultiVideoPresenter r0) {
        bg(r0);
    }

    public static /* synthetic */ void Lf(MultiVideoPresenter r0) {
        Qf(r0);
    }

    public static /* synthetic */ void Mf(MultiVideoPresenter r0) {
        Sf(r0);
    }

    private final void Nf() {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L7;
        z r0 = this.r;
        if (r0 == null) goto L12;
        boolean r1 = false;
    L10:
        r0.q(r1);
        return;
    L12:
        return;
    L7:
        r0 = this.r;
        if (r0 == null) goto L13;
        r1 = true;
        goto L10
    }

    private final void Of() {
        if (getChannel().T2().W8() == false) goto L6;
        com.yy.base.logger.m.l("MultiVideoPresenter", "checkCameraPermission", new Object[0]);
        gg(new m(this));
        return;
    }

    private static final void Pf(final MultiVideoPresenter r9, Boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r9.isDestroyed() == false) goto L5;
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r10, "it");
        if (r10.booleanValue() == false) goto L12;
        ((MultiVideoSeatPresenter) r9.getPresenter(MultiVideoSeatPresenter.class)).Bh();
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(r9, new p(r9)), 100);
        if (r9.getChannel().T2().dc() == true) goto L10;
        return;
    L10:
        if (e0.i(r9.getChannel().T2().H(com.yy.appbase.account.b.n())) == false) goto L15;
        com.yy.base.logger.m.l("MultiVideoPresenter", "checkCameraPermission to forbid camera.", new Object[0]);
        r9.Cf(r9.getChannel().T2().Eb(com.yy.appbase.account.b.n()), com.yy.appbase.account.b.n(), false, true, null);
        r9.jg();
        return;
    L15:
        return;
    L12:
        r9.Cf(r9.getChannel().T2().Eb(com.yy.appbase.account.b.n()), com.yy.appbase.account.b.n(), false, true, null);
    }

    private static final void Qf(MultiVideoPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Rf();
    }

    private final void Rf() {
        if (getChannel().v().entry == 66) goto L5;
        return;
    L5:
        if (((MultiVideoBottomAddPresenter) getPresenter(MultiVideoBottomAddPresenter.class)).lf() == false) goto L7;
        return;
    L7:
        if (com.yy.appbase.permission.helper.e.z(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L9;
        return;
    L9:
        if (com.yy.appbase.permission.helper.e.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L11;
        return;
    L11:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L13;
        return;
    L13:
        if (e0.i(getChannel().T2().H(com.yy.appbase.account.b.n())) == true) goto L15;
        return;
    L15:
        if (this.p == true) goto L24;
        com.yy.hiyo.channel.cbase.widget.d.a.a(((ProxyPresenter) getPresenter(ProxyPresenter.class)).qf(), false, 1, null);
        this.p = true;
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new q(this)), 100);
        return;
    }

    private static final void Sf(MultiVideoPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((MultiVideoSeatPresenter) r1.getPresenter(MultiVideoSeatPresenter.class)).uh();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.yy.hiyo.mvp.base.h, java.lang.Object] */
    private final void Tf() {
        this.t = new e(this);
        ?? r1 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        e r2 = this.t;
        Intrinsics.e(r2);
        this.l = new f(r1, r2);
    }

    private final com.yy.hiyo.channel.plugins.multivideo.business.screen.a Uf() {
        return (com.yy.hiyo.channel.plugins.multivideo.business.screen.a) this.n.getValue();
    }

    private final void Vf() {
        if (LightPanelPresenter.l.b() == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new j(this)), 100);
    }

    private static final void Wf(MultiVideoPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((MultiVideoBottomAddPresenter) r2.getPresenter(MultiVideoBottomAddPresenter.class)).nf();
        ((MultiVideoBottomAddPresenter) r2.getPresenter(MultiVideoBottomAddPresenter.class)).vf();
    }

    private final void Xf() {
        com.yy.hiyo.channel.plugins.multivideo.business.screen.a r0 = Uf();
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        com.yy.hiyo.channel.cbase.c r2 = bf();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.MultiVideoPage");
        View r3 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.a) r2).N();
        View r4 = bf().o();
        RelativeLayout r5 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r5, "window.extLayer");
        com.yy.hiyo.channel.base.service.e0 r6 = getChannel();
        if (r6 == null) goto L5;
        com.yy.hiyo.channel.base.service.y r7 = r6.x();
    L6:
        r0.g(r1, r3, r4, r5, r7);
        com.yy.hiyo.channel.cbase.c r8 = bf();
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.MultiVideoPage");
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.a) r8).O(new l(this));
        Uf().m(true);
        if (getChannel().v().swipeEnd == false) goto L10;
        Uf().k(false);
        return;
    L10:
        return;
    L5:
        r7 = null;
        goto L6
    }

    private static final void Yf(MultiVideoPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((MultiVideoTopPresenter) r0.getPresenter(MultiVideoTopPresenter.class)).Cg();
    }

    private static final void bg(MultiVideoPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.multivideo.b r2 = r1.l;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private static final void cg(MultiVideoPresenter r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L6;
        r1.eg();
        return;
    }

    private static final void dg(long r0) {
    }

    private final void eg() {
        com.yy.base.taskexecutor.u.Y(this.s);
        com.yy.hiyo.multivideo.b r0 = this.l;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private final void fg() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "multivideo_cpu");
        if (getChannel().T2().W8() == false) goto L5;
        int r1 = 1;
    L6:
        r0.f("ifield", r1);
        r0.h("sfield", com.yy.base.utils.u.g());
        r0.f("sfieldtwo", com.yy.base.utils.u.f());
        r0.h("sfieldthree", com.yy.base.utils.u.e());
        r0.g("sfieldfour", com.yy.base.utils.u.p());
        r0.g("sfieldfive", com.yy.base.utils.u.o());
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L5:
        r1 = 2;
        goto L6
    }

    private final void jg() {
        com.yy.appbase.ui.toast.h.j(x0.k(R.string.teenager_age_limit_open_camera_tip), x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public void Af() {
        if (Zf(com.yy.appbase.account.b.n()) == false) goto L7;
        com.yy.base.logger.m.l("MultiVideoPresenter", "already in seat", new Object[0]);
        return;
    L7:
        if (zf() == false) goto L18;
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 != null) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L18;
        com.yy.base.logger.m.l("MultiVideoPresenter", "isAllSeatLock", new Object[0]);
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_seat_had_locked), 0);
        return;
    L11:
        if (r0.getOwnerUid() != com.yy.appbase.account.b.n()) goto L13;
        r1 = true;
    L18:
        if (((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).nh() == true) goto L20;
    L23:
        com.yy.base.logger.m.l("MultiVideoPresenter", "joinSeat", new Object[0]);
        com.yy.hiyo.channel.base.service.e0 r2 = getChannel();
        if (r2 == null) goto L28;
        h1 r3 = r2.T2();
        if (r3 == null) goto L28;
        r3.zc(-1, null);
    L28:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Cf();
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "video_button_click");
        if (wf() != com.yy.appbase.account.b.n()) goto L31;
        String r5 = "1";
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("clickers_role", r5));
        return;
    L31:
        r5 = "3";
        goto L32
    L20:
        if (getChannel().getOwnerUid() == com.yy.appbase.account.b.n()) goto L23;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.short_tips_seat_full);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public void Bf() {
        com.yy.hiyo.channel.component.invite.voiceroom.b r1 = new com.yy.hiyo.channel.component.invite.voiceroom.b(getChannel(), true);
        r1.l(new n(this));
        boolean r2 = com.yy.appbase.abtest.newab.d.f0.matchB();
        InvitePresenter r0 = (InvitePresenter) getPresenter(InvitePresenter.class);
        if (r2 == false) goto L5;
        r0.Tf(InvitePanelFrom.NONE, new o());
        return;
    L5:
        r0.Yf(r1, new com.yy.hiyo.channel.component.invite.friend.behavior.e(getMvpContext(), null), new b());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public void Cf(int r9, long r10, boolean r12, boolean r13, @Nullable z0 r14) {
        com.yy.base.logger.m.l("MultiVideoPresenter", "setVideo turnOn = " + r12 + " , videoForbid = " + getChannel().T2().dc(), new Object[0]);
        if (r12 == true) goto L5;
    L8:
        g r0 = this.m;
        if (r0 != null) goto L11;
        Intrinsics.x("mModel");
        r0 = null;
    L11:
        r0.f(r9, r10, r12, r13, r14);
        return;
    L5:
        if (getChannel().T2().dc() == false) goto L8;
        jg();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public void Df(long r11) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r11, OpenProfileFrom.FROM_OTHER);
        List<com.yy.hiyo.voice.base.bean.i> r0 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).kh();
        if (r.f(r0) == true) goto L39;
        Iterator<com.yy.hiyo.voice.base.bean.i> r1 = r0.iterator();
        boolean r2 = false;
        int r3 = 0;
    L9:
        if (r1.hasNext() == false) goto L24;
        com.yy.hiyo.voice.base.bean.i r4 = r1.next();
        if (r4.b() != 1) goto L13;
    L14:
        r3 = r3 + 1;
    L16:
        if (r4.d() != r11) goto L9;
        if (r4.b() == 1) goto L23;
        if (r4.b() == 3) goto L23;
        r2 = false;
    L23:
        r2 = true;
        goto L9
    L13:
        if (r4.b() != 3) goto L16;
    L24:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "profile_card_avatar_click");
        if (r2 == false) goto L27;
        String r13 = "1";
    L28:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("whichbit", r13).p("few_video_bits", String.valueOf(r3)));
        return;
    L27:
        r13 = "0";
        goto L28
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public boolean Ef() {
        this.o = !this.o;
        ((d0) ServiceManagerProxy.getService(d0.class)).Kn(this.o);
        return this.o;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Xf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r3, long r4) {
        super.Hc(r3, r4);
        if (r4 <= 1) goto L6;
        eg();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public boolean N() {
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 == null) goto L9;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        if (r1.N() != true) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean Zf(long r2) {
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 == null) goto L7;
        h1 r1 = r0.T2();
        if (r1 == null) goto L7;
        return r1.Fa(r2);
    L7:
        return false;
    }

    public final void ag(boolean r2) {
        g r0 = this.m;
        if (r0 != null) goto L5;
        Intrinsics.x("mModel");
        r0 = null;
    L5:
        r0.d(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    @NotNull
    public String getRoomId() {
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 == null) goto L5;
        String r1 = r0.e();
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    public final void gg(@NotNull com.yy.base.callback.a<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (com.yy.appbase.permission.helper.e.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == false) goto L5;
        r4.onResponse(Boolean.TRUE);
        return;
    L5:
        com.yy.appbase.permission.i r0 = new com.yy.appbase.permission.i(8);
        com.yy.appbase.permission.helper.e.C(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r0, new c(r4));
    }

    public final void hg(@NotNull com.yy.base.callback.a<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (com.yy.appbase.permission.helper.e.z(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == false) goto L5;
        r3.onResponse(Boolean.TRUE);
        return;
    L5:
        com.yy.appbase.permission.helper.e.J(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), new d(r3));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super.mo751if(r7);
        this.m = new g(e());
        Tf();
        Vf();
        getChannel().T2().o2(this);
        com.yy.framework.core.z.i();
        com.yy.framework.core.z.i().p(com.yy.hiyo.channel.service.media.a.a.a(), this);
        fg();
        this.q.a(r7.getContext());
        com.yy.hiyo.channel.base.service.e0 r8 = getChannel();
        boolean r0 = true;
        if (r8 == null) goto L9;
        d1 r9 = r8.t3();
        if (r9 == null) goto L9;
        if (r9.N() != true) goto L9;
        boolean r10 = true;
    L10:
        if (r10 == true) goto L42;
        com.yy.hiyo.channel.base.service.e0 r11 = getChannel();
        if (r11 == null) goto L18;
        d1 r12 = r11.t3();
        if (r12 == null) goto L18;
        if (r12.S1() != true) goto L18;
        boolean r13 = true;
    L19:
        if (r13 == false) goto L44;
        com.yy.hiyo.channel.base.service.e0 r14 = getChannel();
        if (r14 == null) goto L29;
        ChannelDetailInfo r15 = r14.t();
        if (r15 == null) goto L29;
        ChannelInfo r16 = r15.baseInfo;
        if (r16 == null) goto L29;
        if (r16.showUid != 0) goto L29;
        boolean r17 = true;
    L30:
        if (r17 == true) goto L42;
        com.yy.hiyo.channel.base.service.e0 r18 = getChannel();
        if (r18 == null) goto L40;
        ChannelDetailInfo r19 = r18.t();
        if (r19 == null) goto L40;
        ChannelInfo r20 = r19.baseInfo;
        if (r20 == null) goto L40;
        if (r20.showUid != com.yy.appbase.account.b.n()) goto L40;
    L41:
        if (r0 == true) goto L42;
        return;
    L40:
        r0 = false;
    L29:
        r17 = false;
        goto L30
    L44:
        return;
    L18:
        r13 = false;
    L42:
        ((RandomAvatarPresenter) getPresenter(RandomAvatarPresenter.class)).lf(null);
        com.yy.base.taskexecutor.u.X(this.s, 15000);
        return;
    L9:
        r10 = false;
        goto L10
    }

    public final void ig(@NotNull z r2) {
        Intrinsics.checkNotNullParameter(r2, "swipeWindowCallback");
        this.r = r2;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = com.yy.hiyo.channel.service.media.a.a.a();
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != r0) goto L12;
        Of();
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        eg();
        Uf().h();
        com.yy.hiyo.multivideo.b r0 = this.l;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.l = null;
        com.yy.framework.core.z.i().t(com.yy.hiyo.channel.service.media.a.a.a(), this);
        getChannel().T2().Q6(this);
        this.q.b(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        e r1 = this.t;
        if (r1 == null) goto L8;
        r1.j();
    L8:
        this.t = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r1) {
        Nf();
    }

    public final void q(boolean r5) {
        z r0 = this.r;
        if (r0 != null) goto L5;
        return;
    L5:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L8;
        if (r5 == false) goto L8;
        boolean r6 = true;
    L9:
        r0.q(r6);
        return;
    L8:
        r6 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    @Nullable
    public ViewGroup tf() {
        if (isDestroyed() == false) goto L7;
        return null;
    L7:
        return ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).hh();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    @Nullable
    public ViewGroup uf() {
        if (isDestroyed() == false) goto L7;
        return null;
    L7:
        return ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).ih();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    @Nullable
    public ViewGroup vf() {
        if (isDestroyed() == false) goto L7;
        return null;
    L7:
        return ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).jh();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public long wf() {
        return getChannel().getOwnerUid();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    @NotNull
    public String xf() {
        if (isDestroyed() == false) goto L7;
        return "";
    L7:
        return ((RandomAvatarPresenter) getPresenter(RandomAvatarPresenter.class)).kf();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public boolean yf() {
        return Uf().f();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.IMultiVideoPresenter
    public boolean zf() {
        com.yy.hiyo.channel.base.service.e0 r0 = getChannel();
        if (r0 == null) goto L9;
        ChannelDetailInfo r1 = r0.t();
        if (r1 == null) goto L9;
        ChannelDynamicInfo r2 = r1.dynamicInfo;
        if (r2 == null) goto L9;
        return r2.mIsAllSeatLock;
    L9:
        return false;
    }
}
