package com.yy.hiyo.channel.plugins.teamup;

import android.os.SystemClock;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ec;
import com.yy.appbase.unifyconfig.config.vb;
import com.yy.base.utils.d1;
import com.yy.base.utils.u1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.TeamUpGameFriendsBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.teamup.match.TeamUpMatchPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.amongus.SeatReportType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TeamUpPresenter extends ITeamUpPresenter {

    @NotNull
    public static final a q = null;
    private long l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private Runnable n;
    private final int o;

    @NotNull
    private final com.yy.framework.core.t p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpPresenter a;

        b(TeamUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            TeamUpPresenter.Ef(this.a);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            Object r10 = this.a.getChannel().v().extra.get("open_team_up_game_gard");
            com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r0 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList();
            if (r0 != null) goto L8;
        L11:
            boolean r1 = true;
        L13:
            if (r1 == true) goto L21;
            if (Intrinsics.c(r10, Boolean.TRUE) == true) goto L21;
            d1.u("key_boolean_first_team_up_fill" + com.yy.appbase.account.b.n(), false);
            d1.u("key_boolean_has_guide_team_up_fill" + com.yy.appbase.account.b.n(), true);
            if (this.a.getChannel().R2().yf().mode != 400) goto L30;
        L19:
            ((TeamUpMatchPresenter) this.a.getPresenter(TeamUpMatchPresenter.class)).Yf();
            return;
        L30:
            return;
        L21:
            if (d1.g("key_boolean_first_team_up_fill" + com.yy.appbase.account.b.n(), true) == false) goto L23;
        L28:
            d1.u("key_boolean_first_team_up_fill" + com.yy.appbase.account.b.n(), false);
            TeamUpPresenter r11 = this.a;
            ITeamUpPresenter.uf(r11, TeamUpPresenter.Ff(r11), false, 2, null);
            return;
        L23:
            if (Intrinsics.c(r10, Boolean.TRUE) == true) goto L28;
            if (this.a.getChannel().R2().yf().mode == 400) goto L19;
            return;
        L8:
            if (r0.isEmpty() == true) goto L11;
            r1 = false;
            goto L13
        }
    }

    public static final class c implements ITeamUpGameProfileService.c {
        final /* synthetic */ TeamUpPresenter a;

        c(TeamUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.c
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gid");
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.c
        public void onHide() {
            if (this.a.isDestroyed() == false) goto L6;
            return;
        L6:
            if (this.a.getChannel().R2().yf().mode != 400) goto L9;
            ((VoiceRoomBottomPresenterV2) this.a.getPresenter(VoiceRoomBottomPresenterV2.class)).rj();
            ((TeamUpMatchPresenter) this.a.getPresenter(TeamUpMatchPresenter.class)).Yf();
            return;
        }
    }

    public static final class d extends ITeamUpGameProfileService.a {
        final /* synthetic */ TeamUpPresenter a;

        d(TeamUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.a, com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void S1() {
            TeamUpPresenter r0 = this.a;
            r0.tf(TeamUpPresenter.Ff(r0), true);
        }

        @Override // com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.a, com.yy.hiyo.channel.base.service.ITeamUpGameProfileService.b
        public void V1(@Nullable String r2) {
            this.a.Rf(r2);
        }
    }

    static {
        q = new a(null);
    }

    public TeamUpPresenter() {
        this.m = kotlin.k.b(TeamUpPresenter$teamUpGamePresenter$2.INSTANCE);
        this.n = new u(this);
        this.o = com.yy.base.logger.m.h();
        this.p = new v(this);
    }

    public static /* synthetic */ void Af(TeamUpPresenter r0, TeamUpGameFriendsBean r1) {
        Qf(r0, r1);
    }

    public static /* synthetic */ void Bf(TeamUpPresenter r0, TeamUpGameInfoBean r1) {
        Sf(r0, r1);
    }

    public static /* synthetic */ void Cf(TeamUpPresenter r0) {
        Yf(r0);
    }

    public static /* synthetic */ void Df(TeamUpPresenter r0) {
        Of(r0);
    }

    public static final /* synthetic */ void Ef(TeamUpPresenter r0) {
        r0.Hf();
    }

    public static final /* synthetic */ String Ff(TeamUpPresenter r0) {
        return r0.Kf();
    }

    public static final /* synthetic */ ITeamUpGameProfileService Gf(TeamUpPresenter r0) {
        return r0.Lf();
    }

    private final void Hf() {
        ((m1) ServiceManagerProxy.getService(m1.class)).gy();
    }

    private final void If(String r2, com.yy.appbase.callback.b<Boolean> r3) {
        ((m1) ServiceManagerProxy.getService(m1.class)).Fg(r2, r3);
    }

    private final List<Long> Jf() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = getChannel().T2().Af().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        com.yy.hiyo.channel.base.bean.m1 r2 = (com.yy.hiyo.channel.base.bean.m1) r1.next();
        if (r2.b == com.yy.appbase.account.b.n()) goto L4;
        r0.add(Long.valueOf(r2.b));
        goto L4
    L8:
        return r0;
    }

    private final String Kf() {
        String r0 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.pluginService.cu…ata\n            .pluginId");
        return r0;
    }

    private final ITeamUpGameProfileService Lf() {
        return (ITeamUpGameProfileService) this.m.getValue();
    }

    private static final void Mf(TeamUpPresenter r2, com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getChannel().R2().yf().mode == 400) goto L5;
        return;
    L5:
        Object r0 = r3.b;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r3.a != com.yy.framework.core.e.e) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L15;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        r2.Nf(((Boolean) r0).booleanValue());
        return;
    L15:
        return;
    L10:
        r4 = false;
        goto L11
    }

    private static final void Of(final TeamUpPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (u1.a.a("4.9.0") == true) goto L6;
        return;
    L6:
        if (d1.g("key_is_show_game_card_fill_guide", false) == false) goto L8;
        return;
    L8:
        ITeamUpGameProfileService.DefaultImpls.a(r4.Lf(), new TeamUpPresenter$onPageAttach$2$1(r4), null, 2, null);
        d1.u("key_is_show_game_card_fill_guide", true);
    }

    private final void Pf() {
        com.yy.base.logger.m.l("TeamUpPresenter", "pushFollowMsg", new Object[0]);
        d1.x("key_team_up_show_follow_time" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        final TeamUpGameFriendsBean r0 = new TeamUpGameFriendsBean();
        r0.setList(Jf());
        String r1 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.pluginService.curPluginData.pluginId");
        r0.setGid(r1);
        if (r0.getList().isEmpty() == false) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new z(this, r0));
    }

    private static final void Qf(TeamUpPresenter r7, TeamUpGameFriendsBean r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$info");
        r7.Zf(r8.getList());
        BaseImMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().r0(r7.getChannel().e(), r7.getChannel().t3().d4(), com.yy.appbase.account.b.n(), r8);
        if (r7.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r10 = ((IPublicScreenModulePresenter) r7.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r10 == null) goto L9;
        r10.b8(r9);
        return;
    }

    private static final void Sf(TeamUpPresenter r7, TeamUpGameInfoBean r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r2 = r7.getChannel().e();
        int r3 = r7.getChannel().t3().d4();
        long r4 = com.yy.appbase.account.b.n();
        Intrinsics.checkNotNullExpressionValue(r8, "info");
        BaseImMsg r9 = r1.q0(r2, r3, r4, r8);
        if (r7.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) r7.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r0 == null) goto L8;
        r0.b8(r9);
    L8:
        r7.getChannel().u3().Sd(r9);
    }

    private final void Tf() {
        com.yy.base.logger.m.l("TeamUpPresenter", "pushInvitedTeamUpMsg", new Object[0]);
        com.yy.base.taskexecutor.u.W(new w(this));
    }

    private static final void Uf(TeamUpPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r1 = x0.k(R.string.among_us_invite_button);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.among_us_invite_button)");
        BaseImMsg r2 = r0.t0(r1);
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r4 = ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r4 == null) goto L9;
        r4.b8(r2);
        return;
    }

    private static final void Wf(TeamUpPresenter r7, TeamUpInfoBean r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$info");
        BaseImMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().I(r7.getChannel().e(), r7.getChannel().t3().d4(), com.yy.appbase.account.b.n(), r8);
        if (r7.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r10 = ((IPublicScreenModulePresenter) r7.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r10 == null) goto L9;
        r10.b8(r9);
        return;
    }

    private final void Xf() {
        com.yy.base.logger.m.l("TeamUpPresenter", "pushTeamGuide", new Object[0]);
        com.yy.base.taskexecutor.u.W(new y(this));
    }

    private static final void Yf(TeamUpPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        BaseImMsg r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().k();
        if (r2.isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r3 = ((IPublicScreenModulePresenter) r2.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r3 == null) goto L9;
        r3.b8(r0);
        return;
    }

    private final void Zf(List<Long> r9) {
        Iterator<T> r0 = r9.iterator();
        String r2 = "";
    L4:
        if (r0.hasNext() == false) goto L7;
        r2 = r2 + '#' + ((Number) r0.next()).longValue();
        goto L4
    L7:
        if (kotlin.text.h.P(r2, "#", false, 2, null) == false) goto L11;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "g_follow_show").p("to_be_followed", String.valueOf(r9.size())).p("gid", getChannel().R2().yf().getPluginId()).p("follow_uid", kotlin.text.h.L(r2, "#", "", false, 4, null)));
        return;
    }

    private final void ag(SeatReportType r15) {
        int r8 = getChannel().T2().Eb(com.yy.appbase.account.b.n());
        long r0 = SystemClock.uptimeMillis();
        long r4 = 1000;
        long r10 = (r0 - this.l) / r4;
        this.l = r0;
        int r13 = 0;
        com.yy.base.logger.m.l("TeamUpPresenter", "reportType:" + r15 + " duringTime:" + r10, new Object[0]);
        getChannel().s3().A8(e(), r15, r0 / r4, r8, Kf(), r10, null);
        String r1 = e();
        if (r15 != SeatReportType.REPORT_TYPE_BACKEND) goto L5;
        r13 = 1;
    L5:
        com.yy.base.env.l.o0(r1, r13);
    }

    private static final void bg(TeamUpPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Pf();
    }

    private final void cg(boolean r2) {
        if (ec.c.j() == false) goto L9;
        if (r2 == false) goto L6;
        int r3 = this.o;
    L7:
        com.yy.base.logger.m.v(r3);
        return;
    L6:
        r3 = com.yy.hago.xlog.i.e;
        goto L7
    }

    public static /* synthetic */ void wf(TeamUpPresenter r0) {
        bg(r0);
    }

    public static /* synthetic */ void xf(TeamUpPresenter r0, TeamUpInfoBean r1) {
        Wf(r0, r1);
    }

    public static /* synthetic */ void yf(TeamUpPresenter r0, com.yy.framework.core.y r1) {
        Mf(r0, r1);
    }

    public static /* synthetic */ void zf(TeamUpPresenter r0) {
        Uf(r0);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@Nullable com.yy.hiyo.channel.cbase.c r5, boolean r6) {
        super.Fc(r5, r6);
        if (r6 == true) goto L20;
        Object r7 = getChannel().v().extra.get("last_report_status_time");
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this.p);
        long r0 = 0;
        if (r7 != null) goto L12;
        d1.x("key_team_up_show_follow_time" + com.yy.appbase.account.b.n(), 0);
        this.l = SystemClock.uptimeMillis();
        if (getChannel().R2().yf().mode != 400) goto L9;
        Xf();
        Tf();
    L9:
        If(Kf(), new b(this));
        if (getChannel().R2().yf().mode != 400) goto L21;
        com.yy.base.taskexecutor.u.X(this.n, vb.b.a() * ((long) 1000));
        com.yy.base.taskexecutor.u.X(new t(this), 1000);
        return;
    L21:
        return;
    L12:
        getChannel().v().extra.remove("last_report_status_time");
        if ((r7 instanceof Long) == false) goto L15;
        Long r8 = (Long) r7;
    L16:
        if (r8 == null) goto L18;
        r0 = r8.longValue();
    L18:
        this.l = r0;
        Nf(true);
        return;
    L15:
        r8 = null;
        goto L16
    }

    public final void Nf(boolean r6) {
        if (r6 == false) goto L7;
        ag(SeatReportType.REPORT_TYPE_FRONT);
        if ((System.currentTimeMillis() - d1.n("key_team_up_show_follow_time" + com.yy.appbase.account.b.n(), 0)) <= 600000) goto L6;
        Pf();
    L6:
        String r0 = e();
        String r1 = "";
    L8:
        com.yy.base.env.l.n0(r0, r1);
        cg(r6);
        if (r6 == false) goto L11;
        long r2 = com.yy.hiyo.voice.base.c.n;
    L12:
        com.yy.mediaservice.room.a r7 = getChannel().D3().N8();
        if (r7 == null) goto L16;
        r7.setSceneId(r2);
        return;
    L16:
        return;
    L11:
        r2 = com.yy.hiyo.voice.base.c.o;
        goto L12
    L7:
        ag(SeatReportType.REPORT_TYPE_BACKEND);
        r0 = e();
        r1 = getChannel().s3().G1();
        goto L8
    }

    public final void Rf(@Nullable String r4) {
        com.yy.base.logger.m.l("TeamUpPresenter", "pushGameCardMsg gid:" + r4, new Object[0]);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        Iterator<TeamUpGameInfoBean> r0 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList().iterator();
    L7:
        if (r0.hasNext() == false) goto L15;
        final TeamUpGameInfoBean r1 = r0.next();
        if (Intrinsics.c(r1.getGid(), r4) == false) goto L7;
        com.yy.base.taskexecutor.u.W(new x(this, r1));
        return;
    }

    public final void Vf(@NotNull final TeamUpInfoBean r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.base.logger.m.l("TeamUpPresenter", "pushLocalInviteJoinMsg", new Object[0]);
        com.yy.base.taskexecutor.u.W(new a0(this, r4));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    @NotNull
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r2, @Nullable GameInfo r3) {
        if (((ScreenLiveDataPresenter) getPresenter(ScreenLiveDataPresenter.class)).xf() == false) goto L6;
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r4 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
        r4.a = true;
        r4.c = x0.k(R.string.screen_live_change_plugin_warn);
        return r4;
    L6:
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r5 = super.jf(r2, r3);
        Intrinsics.checkNotNullExpressionValue(r5, "super.canBeRemoveWhileRunning(cur, next)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("TeamUpPresenter", "onDestroy savingStatesForTeamUp：" + getChannel().v().savingStatesForTeamUp, new Object[0]);
        if (getChannel().v().savingStatesForTeamUp == true) goto L5;
        com.yy.base.env.l.n0(e(), "");
        cg(true);
    L6:
        com.yy.base.taskexecutor.u.Z(this.n);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.e, this.p);
        if (getChannel().R2().yf().mode == 400) goto L9;
        return;
    L9:
        if (getChannel().v().savingStatesForTeamUp == true) goto L13;
        ag(SeatReportType.REPORT_TYPE_LEAVE);
        return;
    L13:
        return;
    L5:
        getChannel().v().extra.put("last_report_status_time", Long.valueOf(this.l));
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter
    public void tf(@NotNull String r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        Lf().c(e(), r8, r9, ITeamUpGameProfileService.OpenTeamUpSource.TEAM_UP_NORMAL, new c(this));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter
    public void vf() {
        ITeamUpGameProfileService.DefaultImpls.b(Lf(), e(), null, new d(this), null, 10, null);
    }
}
