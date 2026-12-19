package com.yy.hiyo.channel.plugins.party3d.camp;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.CampData;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.l1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.camp.ICampGamePresenter;
import com.yy.hiyo.channel.plugins.party3d.anchoract.Party3dAnchorActPresenter;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import net.ihago.interact.api.room.BallTeam;
import net.ihago.interact.api.room.ChangeType;
import net.ihago.interact.api.room.ClearScoreReq;
import net.ihago.interact.api.room.GetGameInfoReq;
import net.ihago.interact.api.room.JoinTeamReq;
import net.ihago.interact.api.room.LeaveTeamReq;
import net.ihago.interact.api.room.Notify;
import net.ihago.interact.api.room.NotifyUri;
import net.ihago.interact.api.room.ScoreBoard;
import net.ihago.interact.api.room.TeamType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FootballPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final j1 i;

    @NotNull
    private final c j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<CampData> {
        b() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CampData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("FootballPresenter_TAG", "handleDeeplinkUri join football fail", new Object[0]);
        }

        public void a(@Nullable CampData r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("FootballPresenter_TAG", "handleDeeplinkUri join football success", new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<Notify> {
        final /* synthetic */ FootballPresenter a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[ChangeType.values().length];
                r0[ChangeType.ChangeTypeScore.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[ChangeType.ChangeTypeTeam.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        c(FootballPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Notify r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            if (r7.uri != NotifyUri.NotifyUriFootballGameChange) goto L26;
            ChangeType r0 = r7.football_game_change.ch_type;
            if (r0 != null) goto L7;
            int r1 = -1;
        L8:
            boolean r2 = true;
            if (r1 != 1) goto L11;
            CampData r3 = this.a.getChannel().M2().J1().a();
            ScoreBoard r8 = r7.football_game_change.score;
            Intrinsics.checkNotNullExpressionValue(r8, "notify.football_game_change.score");
            r3.setScore(com.yy.hiyo.channel.base.bean.h.a(r8));
            m.l("FootballPresenter_TAG", "onNotify score change: " + this.a.getChannel().M2().J1().a().getScore(), new Object[0]);
            return;
        L11:
            if (r1 != 2) goto L28;
            CampData r4 = this.a.getChannel().M2().J1().a();
            BallTeam r9 = r7.football_game_change.team;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.football_game_change.team");
            r4.setTeam(com.yy.hiyo.channel.base.bean.h.b(r9));
            com.yy.hiyo.channel.plugins.party3d.camp.c r10 = com.yy.hiyo.channel.plugins.party3d.camp.c.a;
            String r5 = r10.c();
            if (r5 != null) goto L16;
        L19:
            if (r2 == true) goto L21;
        L23:
            m.l("FootballPresenter_TAG", "onNotify player change: " + this.a.getChannel().M2().J1().a().getTeam(), new Object[0]);
            return;
        L21:
            if (this.a.getChannel().M2().J1().a().getTeam().c() == false) goto L23;
            StringBuilder r6 = new StringBuilder();
            r6.append(com.yy.appbase.account.b.n());
            r6.append('_');
            r6.append(System.currentTimeMillis());
            r10.i(r6.toString());
            goto L23
        L16:
            if (r5.length() == 0) goto L19;
            r2 = false;
            goto L19
        L28:
            return;
        L7:
            r1 = a.a[r0.ordinal()];
            goto L8
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.interact.api.room";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        k = new a(null);
    }

    public FootballPresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = new e(this);
        this.j = new c(this);
    }

    public static /* synthetic */ void jf(FootballPresenter r0, List r1) {
        pf(r0, r1);
    }

    public static /* synthetic */ void kf(FootballPresenter r0) {
        nf(r0);
    }

    private final void lf() {
        Object r0 = getChannel().v().extra.get("key_enter_football");
        if ((r0 instanceof Boolean) == false) goto L5;
        Boolean r1 = (Boolean) r0;
    L7:
        if (Intrinsics.c(r1, Boolean.TRUE) == true) goto L9;
        return;
    L9:
        if (getChannel().T2().W8() == false) goto L11;
        mf();
        return;
    L11:
        getChannel().T2().o2(this.i);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void mf() {
        u.X(new f(this), 3000);
    }

    private static final void nf(FootballPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.isDestroyed() == false) goto L5;
        return;
    L5:
        CampData r0 = r3.getChannel().M2().J1().a();
        int r1 = r0.getTeam().a().size();
        int r2 = r0.getTeam().b().size();
        int r4 = r0.getMaxPlayer();
        if (r4 <= 0) goto L10;
        if (r2 < r4) goto L10;
        if (r1 < r4) goto L10;
        return;
    L10:
        if (r1 != r2) goto L12;
        boolean r5 = Random.Default.nextBoolean();
    L15:
        r3.sf(r5, new b());
        HashMap<String, Object> r6 = r3.getChannel().v().extra;
        Intrinsics.checkNotNullExpressionValue(r6, "channel.enterParam.extra");
        r6.put("key_enter_football", Boolean.FALSE);
        return;
    L12:
        if (r1 >= r2) goto L14;
        r5 = true;
        goto L15
    L14:
        r5 = false;
        goto L15
    }

    private static final void pf(FootballPresenter r9, List r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Object r0 = r9.getChannel().v().extra.get("key_enter_football");
        Object r2 = null;
        if ((r0 instanceof Boolean) == false) goto L5;
        Boolean r1 = (Boolean) r0;
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L28;
        Intrinsics.checkNotNullExpressionValue(r10, "seatUsers");
        Iterator r11 = r10.iterator();
    L9:
        boolean r3 = true;
        if (r11.hasNext() == false) goto L17;
        Object r4 = r11.next();
        if (((m1) r4).b != com.yy.appbase.account.b.n()) goto L14;
        boolean r5 = true;
    L15:
        if (r5 == false) goto L9;
        r2 = r4;
        goto L17
    L14:
        r5 = false;
    L17:
        if (r2 != null) goto L20;
        r3 = false;
    L20:
        if (r3 == false) goto L29;
        r9.mf();
        return;
    L29:
        return;
    L28:
        return;
    L5:
        r1 = null;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void rf(FootballPresenter r0, com.yy.appbase.callback.b r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.qf(r1);
    }

    @KvoMethodAnnotation(name = "kvo_show_football_ui", sourceClass = CampData.class)
    public final void footballStateChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "kvoEvent");
        Object r6 = r5.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r6, "kvoEvent.caseNewValue(false)");
        if (((Boolean) r6).booleanValue() == false) goto L12;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(ScoreboardPresenter.class) == false) goto L8;
        ((ScoreboardPresenter) getPresenter(ScoreboardPresenter.class)).setVisible(true);
    L8:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(Party3dAnchorActPresenter.class) == false) goto L10;
        ((Party3dAnchorActPresenter) getPresenter(Party3dAnchorActPresenter.class)).setVisible(false);
    L10:
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).lf().show();
        return;
    L12:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(ScoreboardPresenter.class) == false) goto L15;
        ((ScoreboardPresenter) getPresenter(ScoreboardPresenter.class)).setVisible(false);
    L15:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(Party3dAnchorActPresenter.class) == false) goto L19;
        ((Party3dAnchorActPresenter) getPresenter(Party3dAnchorActPresenter.class)).setVisible(true);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        com.yy.hiyo.mvp.base.e r4 = getPresenter(ICampGamePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter(ICampGamePresenter::class.java)");
        com.yy.hiyo.game.service.callback.a.C1870a.j((com.yy.hiyo.game.service.callback.a) r4, null, 1, null);
        lf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        r.o().B(this.j);
        this.h.d(getChannel().M2().a());
        this.h.d(getChannel().M2().J1().a());
        rf(this, null, 1, null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.a();
        r.o().S(this.j);
        getChannel().T2().Q6(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void qf(@Nullable final com.yy.appbase.callback.b<CampData> r4) {
        m.l("FootballPresenter_TAG", "requestGameState", new Object[0]);
        GetGameInfoReq r0 = new GetGameInfoReq.Builder().cid(e()).gid(cf()).uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.interact.api.room.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.interact.api.room.a) ((l) r2)).b(r0).a().a(new FootballPresenter$requestGameState$1(this, r4)).a(new FootballPresenter$requestGameState$2(r4));
    }

    public final void sf(final boolean r4, @Nullable final com.yy.appbase.callback.b<CampData> r5) {
        m.l("FootballPresenter_TAG", "requestJoinTeam blueTeam: " + r4, new Object[0]);
        JoinTeamReq.Builder r0 = new JoinTeamReq.Builder().cid(e()).uid(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r4 == false) goto L5;
        TeamType r1 = TeamType.TeamTypeBlue;
    L6:
        JoinTeamReq r2 = r0.team(r1).gid(cf()).build();
        p0.a r3 = p0.a;
        Object r6 = net.ihago.interact.api.room.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r6, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.interact.api.room.a) ((l) r6)).c(r2).a().a(new FootballPresenter$requestJoinTeam$1(r5, this, r4)).a(new FootballPresenter$requestJoinTeam$2(r5));
        return;
    L5:
        r1 = TeamType.TeamTypeRed;
        goto L6
    }

    public final void tf() {
        m.l("FootballPresenter_TAG", "requestLeaveTeam", new Object[0]);
        LeaveTeamReq r0 = new LeaveTeamReq.Builder().cid(e()).gid(cf()).uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.interact.api.room.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.interact.api.room.a) ((l) r2)).d(r0).a().a(new FootballPresenter$requestLeaveTeam$1(this)).a(FootballPresenter$requestLeaveTeam$2.INSTANCE);
    }

    public final void uf() {
        m.l("FootballPresenter_TAG", "requestResetScore", new Object[0]);
        ClearScoreReq r0 = new ClearScoreReq.Builder().cid(e()).gid(cf()).uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.interact.api.room.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.interact.api.room.a) ((l) r2)).a(r0).a().a(FootballPresenter$requestResetScore$1.INSTANCE).a(FootballPresenter$requestResetScore$2.INSTANCE);
        l1 r3 = getChannel().M2().J1().a().getScore();
        StringBuilder r4 = new StringBuilder();
        r4.append(r3.a());
        r4.append(':');
        r4.append(r3.b());
        String r5 = r4.toString();
        com.yy.hiyo.channel.plugins.party3d.camp.c.a.b("camp_unity_3d", e(), r5);
    }
}
