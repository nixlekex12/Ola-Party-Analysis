package com.yy.hiyo.channel.plugins.teamup;

import android.os.Message;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.teamup.match.TeamUpMatchPresenter;
import com.yy.hiyo.channel.component.teamup.quicktool.TeamUpToolPresenter;
import com.yy.hiyo.channel.component.teamup.startgame.StartGamePresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.teamup.screenlive.TeamUpScreenLivePresenter;
import com.yy.hiyo.channel.plugins.teamup.seat.TeamUpSeatPresenter;
import com.yy.hiyo.channel.plugins.teamup.tips.TeamUpMatchingStrategyPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import com.yy.mediaservice.PlayerStatus;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class s extends com.yy.hiyo.channel.plugins.voiceroom.c {
    private boolean p;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.pagelifecycle.b q;

    public static final class a implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ s a;

        a(s r1) {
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

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void l() {
            if (s.S0(this.a) == false) goto L6;
            ((com.yy.hiyo.channel.plugins.voiceroom.b) this.a.U()).o().setVisibility(0);
            return;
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
        public /* synthetic */ void onShown() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.h(this);
        }
    }

    public s(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.framework.core.m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
        this.p = true;
        this.q = new a(this);
    }

    public static final /* synthetic */ boolean S0(s r0) {
        return r0.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b1() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        String r1 = null;
        if (r0 == null) goto L8;
        if ((r0 instanceof na) == false) goto L8;
        r1 = ((na) r0).a(Nd().getId());
    L8:
        if (p1.E(r1) == false) goto L10;
        com.yy.hiyo.channel.base.bean.theme.a r2 = new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_assist_plugin);
    L11:
        ((ThemePresenter) ((ChannelPageContext) r()).getPresenter(ThemePresenter.class)).Q9().q(r2);
        return;
    L10:
        r2 = new com.yy.hiyo.channel.base.bean.theme.a(r1);
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return TeamUpPresenter.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public boolean K() {
        boolean r0 = ((TeamUpScreenLivePresenter) ((ChannelPageContext) r()).getPresenter(TeamUpScreenLivePresenter.class)).mf();
        com.yy.base.logger.m.l("TeamUpPlugin", "handle back:" + r0, new Object[0]);
        if (r0 == false) goto L7;
        return true;
    L7:
        return super.K();
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b T0(@NotNull AbsChannelWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        q r0 = new q(r3, this);
        if (Intrinsics.c(p().extra.get("create_mini_window"), Boolean.TRUE) == false) goto L5;
        r0.o().setVisibility(8);
        this.p = false;
    L5:
        return r0;
    }

    @NotNull
    protected TeamUpContext U0(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        return new TeamUpContext(getChannel(), p(), r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public androidx.lifecycle.t<Map<Long, FacePoint>> V0() {
        androidx.lifecycle.t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean X0() {
        return true;
    }

    protected void Z0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.l0(r3, r4);
        YYPlaceHolderView r0 = r3.l(R.id.matchHolder);
        if (r0 == null) goto L5;
        ((TeamUpMatchPresenter) r4.getPresenter(TeamUpMatchPresenter.class)).ta(r0);
    L5:
        YYPlaceHolderView r5 = r3.l(R.id.quickToolHolder);
        if (r5 == null) goto L8;
        ((TeamUpToolPresenter) r4.getPresenter(TeamUpToolPresenter.class)).ta(r5);
    L8:
        r4.getPresenter(TeamUpMatchingStrategyPresenter.class);
    }

    protected void a1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.m0(r3, r4);
        if (X0() == false) goto L5;
        ((SeatLocationPresenter) r4.getPresenter(SeatLocationPresenter.class)).lf(V0());
    L5:
        YYPlaceHolderView r5 = r3.l(R.id.startGameHolder);
        if (r5 == null) goto L8;
        ((StartGamePresenter) r4.getPresenter(StartGamePresenter.class)).ta(r5);
    L8:
        r4.getPresenter(ScreenLivePresenter.class);
        b1();
        if (Intrinsics.c(p().extra.get("create_mini_window"), Boolean.TRUE) == false) goto L11;
        t0();
        this.p = true;
    L11:
        t().G4(this.q);
        d1.y("last_team_up_plugin_id", Nd().getPluginId());
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return U0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{kotlin.o.a(SeatPresenter.class, TeamUpSeatPresenter.class), kotlin.o.a(ScreenLivePresenter.class, TeamUpScreenLivePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void l() {
        super.l();
        t().t6(this.q);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        Z0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        a1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        super.y(r7);
        boolean r2 = false;
        com.yy.base.logger.m.l("TeamUpPlugin", "msg:" + r7.what, new Object[0]);
        int r1 = r7.what;
        if (r1 != com.yy.appbase.a.d.F0) goto L14;
        if ((r7.obj instanceof TeamUpInfoBean) == false) goto L57;
        com.yy.base.logger.m.l("TeamUpPlugin", "teamup game back channel send local msg", new Object[0]);
        if (Intrinsics.c(E().f(), Boolean.TRUE) == false) goto L9;
        return;
    L9:
        com.yy.hiyo.channel.base.service.p1 r3 = getChannel().s3();
        if (r3 == null) goto L12;
        Object r4 = r7.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.TeamUpInfoBean");
        r3.c1((TeamUpInfoBean) r4);
    L12:
        TeamUpPresenter r0 = (TeamUpPresenter) ((ChannelPageContext) r()).getPresenter(TeamUpPresenter.class);
        Object r8 = r7.obj;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.TeamUpInfoBean");
        r0.Vf((TeamUpInfoBean) r8);
        return;
    L57:
        return;
    L14:
        if (r1 == com.yy.appbase.a.d.O0) goto L16;
        com.yy.mediaservice.g r5 = null;
        if (r1 != com.yy.appbase.a.d.a) goto L54;
        if (getChannel().s3().Wd().d() == true) goto L24;
    L50:
        com.yy.mediaservice.room.a r9 = com.yy.mediaservice.x.a.a((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class), e(), false, 2, null);
        if (r9 == null) goto L63;
        r9.L();
        return;
    L63:
        return;
    L24:
        if (getChannel().s3().Wd().g() == true) goto L50;
        com.yy.mediaservice.d r10 = getChannel().D3().t();
        if (r10 != null) goto L28;
    L39:
        com.yy.mediaservice.g r11 = getChannel().D3().h();
        if (r11 != null) goto L42;
        return;
    L42:
        if (r11.k() != PlayerStatus.STARTED) goto L44;
    L45:
        r2 = true;
    L46:
        if (r2 == false) goto L48;
        r5 = r11;
    L48:
        if (r5 == null) goto L61;
        r5.s(1000);
        return;
    L61:
        return;
    L44:
        if (r11.k() != PlayerStatus.PLAYED) goto L46;
    L28:
        if (r10.k() != PlayerStatus.STARTED) goto L30;
    L33:
        boolean r6 = true;
    L34:
        if (r6 == true) goto L37;
        r10 = null;
    L37:
        if (r10 == null) goto L39;
        r10.s(1000);
        goto L39
    L30:
        if (r10.k() == PlayerStatus.PLAYED) goto L33;
        r6 = false;
        goto L34
    L54:
        if (r1 != com.yy.appbase.a.d.U0) goto L65;
        ITeamUpPresenter r12 = (ITeamUpPresenter) ((ChannelPageContext) r()).getPresenter(TeamUpPresenter.class);
        String r13 = Nd().getId();
        Intrinsics.checkNotNullExpressionValue(r13, "pluginData.id");
        ITeamUpPresenter.uf(r12, r13, false, 2, null);
        return;
    L65:
        return;
    L16:
        if (Intrinsics.c(E().f(), Boolean.TRUE) == false) goto L18;
        return;
    L18:
        ((InvitePresenter) ((ChannelPageContext) r()).getPresenter(InvitePresenter.class)).wf();
    }
}
