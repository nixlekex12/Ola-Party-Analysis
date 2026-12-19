package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.channel.srv.teamBattle.ChallengeInfo;
import net.ihago.channel.srv.teamBattle.ECode;
import net.ihago.channel.srv.teamBattle.GameInfo;
import net.ihago.channel.srv.teamBattle.GameMatch;
import net.ihago.channel.srv.teamBattle.GameMode;
import net.ihago.channel.srv.teamBattle.GetTeamGameFromReconnectRes;
import net.ihago.channel.srv.teamBattle.JoinTeamRes;
import net.ihago.channel.srv.teamBattle.LabelTips;
import net.ihago.channel.srv.teamBattle.QuitTeamRes;
import net.ihago.channel.srv.teamBattle.TeamBattleType;
import net.ihago.channel.srv.teamBattle.TeamInfo;
import net.ihago.channel.srv.teamBattle.TeamListUpdate;
import net.ihago.channel.srv.teamBattle.TeamNotify;
import net.ihago.channel.srv.teamBattle.UpdateType;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GameLobbyPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a {
    private final String h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final m1 l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private d o;

    @Nullable
    private Function0<Unit> p;

    @Nullable
    private Runnable q;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[GameMode.values().length];
            r0[GameMode.GameModePk.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L24:
            r0[GameMode.GameModeTwoVsTwo.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L30:
            r0[GameMode.GameModeTeam.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L8:
            a = r0;
            int[] r1 = new int[UpdateType.values().length];
            r1[UpdateType.ChallengeUpdating.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L26:
            r1[UpdateType.TeamUpdating.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L32:
            r1[UpdateType.TeamDeleted.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L22:
            r1[UpdateType.TeamIsBegin.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L13:
            b = r1;
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.i {
        final /* synthetic */ GameLobbyPresenter a;

        b(GameLobbyPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(List r0, List r1, GameLobbyPresenter r2) {
            e(r0, r1, r2);
        }

        public static /* synthetic */ void d(GameLobbyPresenter r0, List r1) {
            f(r0, r1);
        }

        private static final void e(List r9, List r10, final GameLobbyPresenter r11) {
            Intrinsics.checkNotNullParameter(r9, "$challengeInfos");
            Intrinsics.checkNotNullParameter(r10, "$teamInfos");
            Intrinsics.checkNotNullParameter(r11, "this$0");
            final ArrayList r0 = new ArrayList();
            com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
            Iterator r12 = r9.iterator();
        L3:
            String r4 = null;
            if (r12.hasNext() == false) goto L22;
            ChallengeInfo r2 = (ChallengeInfo) r12.next();
            GameInfo r5 = r2.gameInfo;
            if (r5 == null) goto L8;
            String r6 = r5.gameID;
        L10:
            if (r1.getGameInfoByGid(r6) == null) goto L11;
            Long r7 = r2.defenderUid;
            long r8 = com.yy.appbase.account.b.n();
            if (r7 == null) goto L21;
            if (r7.longValue() != r8) goto L21;
            r0.add(0, new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a(r2));
        L21:
            r0.add(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a(r2));
            goto L3
        L11:
            String r13 = GameLobbyPresenter.uf(r11);
            StringBuilder r14 = new StringBuilder();
            r14.append("chal game info null return!!! gid:");
            GameInfo r3 = r2.gameInfo;
            if (r3 == null) goto L14;
            r4 = r3.gameID;
        L14:
            r14.append(r4);
            com.yy.base.logger.m.d(r13, r14.toString(), new Object[0]);
            goto L3
        L8:
            r6 = null;
            goto L10
        L22:
            int r15 = 1;
            Iterator r16 = r10.iterator();
        L24:
            if (r16.hasNext() == false) goto L43;
            TeamInfo r17 = (TeamInfo) r16.next();
            GameInfo r18 = r17.gameInfo;
            if (r18 == null) goto L28;
            String r19 = r18.gameID;
        L30:
            if (r1.getGameInfoByGid(r19) == null) goto L31;
            r15 = r15 + new Random().nextInt(2);
            Boolean r20 = r17.hasJoined;
            Intrinsics.checkNotNullExpressionValue(r20, "it.hasJoined");
            if (r20.booleanValue() == true) goto L38;
            if (r15 < r0.size()) goto L41;
            r0.add(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b(r17));
            goto L24
        L41:
            r0.add(r15, new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b(r17));
            goto L24
        L38:
            r0.add(0, new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b(r17));
            goto L24
        L31:
            String r21 = GameLobbyPresenter.uf(r11);
            StringBuilder r22 = new StringBuilder();
            r22.append("team game info null return!!! gid:");
            GameInfo r23 = r17.gameInfo;
            if (r23 == null) goto L34;
            String r24 = r23.gameID;
        L35:
            r22.append(r24);
            com.yy.base.logger.m.d(r21, r22.toString(), new Object[0]);
            goto L24
        L34:
            r24 = null;
            goto L35
        L28:
            r19 = null;
            goto L30
        L43:
            com.yy.base.taskexecutor.u.W(new r(r11, r0));
        }

        private static final void f(GameLobbyPresenter r3, List r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "$newList");
            GameLobbyPresenter.wf(r3).clear();
            GameLobbyPresenter.wf(r3).addAll(r4);
            if (r3.isDestroyed() == true) goto L10;
            GameChannelInfoPresenter r0 = (GameChannelInfoPresenter) r3.getPresenter(GameChannelInfoPresenter.class);
            if (r0 == null) goto L10;
            r0.jf();
            Iterator r5 = r4.iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            r0.lf((x1) r5.next(), IGameChannelInfoService$InfoState.UPDATE);
        L10:
            GameLobbyPresenter.rf(r3).F4();
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.i
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "fetchTabList Error,code:" + r4 + ", msg:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.i
        public void b(@NotNull final List<TeamInfo> r4, @NotNull final List<ChallengeInfo> r5) {
            Intrinsics.checkNotNullParameter(r4, "teamInfos");
            Intrinsics.checkNotNullParameter(r5, "challengeInfos");
            com.yy.base.logger.m.l(GameLobbyPresenter.uf(this.a), "fetchTableList success,teamInfos:" + r4 + ", chanllengeInfos:" + r5, new Object[0]);
            final GameLobbyPresenter r0 = this.a;
            com.yy.base.taskexecutor.u.q(new q(r5, r4, r0));
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ Function1<Integer, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super Integer, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1.intValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(-1);
        }

        public void a(int r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Integer.valueOf(r2));
        }
    }

    public static final class d implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ GameLobbyPresenter a;

        d(GameLobbyPresenter r1) {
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
            com.yy.base.logger.m.l(GameLobbyPresenter.uf(this.a), "onShown", new Object[0]);
            EnterParam r0 = new EnterParam();
            com.yy.hiyo.channel.cbase.context.c r2 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r2 == null) goto L7;
            EnterParam r3 = r2.F7();
            if (r3 == null) goto L7;
            EnterParam r1 = (EnterParam) r3.getExtra("bring_to_front_params", r0);
        L8:
            if (r1 != null) goto L10;
        L12:
            if (r1 != null) goto L14;
            return;
        L14:
            if (r1.subPage != 1) goto L19;
            ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).fg();
            return;
        L19:
            return;
        L10:
            if (r1.subPage != 2) goto L12;
            com.yy.base.logger.m.l(GameLobbyPresenter.uf(this.a), "sendStreakCard", new Object[0]);
            ((ChallengePresenter) this.a.getPresenter(ChallengePresenter.class)).Cf();
            return;
        L7:
            r1 = null;
            goto L8
        }
    }

    public static final class e implements com.yy.appbase.callback.b<JoinTeamRes> {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.yy.hiyo.game.base.bean.GameInfo d;
        final /* synthetic */ String f;
        final /* synthetic */ int g;

        e(GameLobbyPresenter r1, String r2, boolean r3, com.yy.hiyo.game.base.bean.GameInfo r4, String r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(JoinTeamRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.featurelog.d.a(GameLobbyPresenter.uf(this.a), "joinTeam Fail,msg:" + r4 + ", errorCode:" + r3, new Object[0]);
            if (com.yy.base.g.f == false) goto L6;
            ToastUtils.q(GameLobbyPresenter.tf(this.a), "JoinTeam Fail:" + r3, 0);
        L6:
            if (r3 != ECode.USER_IN_TEAM_GAME.getValue()) goto L9;
            GameLobbyPresenter r6 = this.a;
            String r7 = this.d.gid;
            Intrinsics.checkNotNullExpressionValue(r7, "gameInfo.gid");
            GameLobbyPresenter.Bf(r6, r7);
            return;
        L9:
            if (r3 != ECode.TEAM_NOT_FOUND.getValue()) goto L17;
            ToastUtils.q(GameLobbyPresenter.tf(this.a), x0.k(R.string.tips_group_game_invite_invalid), 0);
            BaseImMsg r8 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().G(this.b, this.f, 3, this.a.getChannel().t3().d4());
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r9 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r9 == null) goto L14;
            r9.b8(r8);
        L14:
            if (this.g != 2) goto L21;
            GameLobbyPresenter.pf(this.a);
            return;
        L21:
            return;
        L17:
            if (r3 != ECode.NONE_CHALLENGE.getValue()) goto L23;
            ToastUtils.q(GameLobbyPresenter.tf(this.a), x0.k(R.string.tips_someone_has_join_game), 0);
            return;
        }

        public void a(@Nullable JoinTeamRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.featurelog.d.b(GameLobbyPresenter.uf(this.a), "joinTeam Success", new Object[0]);
            if (r4 == null) goto L19;
            int r6 = GameLobbyPresenter.sf(this.a, this.b);
            if (r6 <= (-1)) goto L12;
            x1 r7 = (x1) GameLobbyPresenter.wf(this.a).get(r6);
            if ((r7 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L11;
            ToastUtils.l(GameLobbyPresenter.tf(this.a), R.string.tips_join_team_succ);
            ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r7).h(true);
            GameLobbyPresenter.wf(this.a).set(r6, r7);
            GameLobbyPresenter.rf(this.a).Q3(r6);
            GameChannelInfoPresenter r8 = (GameChannelInfoPresenter) this.a.getPresenter(GameChannelInfoPresenter.class);
            if (r8 == null) goto L14;
            r8.lf(r7, IGameChannelInfoService$InfoState.UPDATE);
        L14:
            if (this.c == false) goto L16;
            this.a.fg();
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.d(this.a.e(), this.a.getChannel().t3().d4(), 3);
        L16:
            BaseImMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().G(this.b, this.d.gid, 2, this.a.getChannel().t3().d4());
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r10 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r10 == null) goto L21;
            r10.b8(r9);
            return;
        L21:
            return;
        L11:
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "joinTeam error,item is not TeamItemEntity", new Object[0]);
            goto L14
        L12:
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "joinTeam error,position:" + r6, new Object[0]);
            goto L14
        L19:
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "joinTeam response empty!!!", new Object[0]);
        }
    }

    public static final class f implements com.yy.appbase.callback.b<QuitTeamRes> {
        final /* synthetic */ long a;
        final /* synthetic */ GameLobbyPresenter b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ com.yy.hiyo.game.base.bean.GameInfo f;
        final /* synthetic */ com.yy.hiyo.game.service.bean.i g;

        f(long r1, GameLobbyPresenter r3, String r4, int r5, com.yy.hiyo.game.base.bean.GameInfo r6, com.yy.hiyo.game.service.bean.i r7) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(QuitTeamRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable QuitTeamRes r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.h(this.a, this.b.e(), this.b.getChannel().t3().d4(), this.c, this.d);
            com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
            if (r10 == null) goto L8;
            com.yy.hiyo.game.service.f r11 = (com.yy.hiyo.game.service.f) r10.U(com.yy.hiyo.game.service.f.class);
            if (r11 == null) goto L9;
            r11.R6(this.f, this.g, null);
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class g implements x {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a b;

        g(GameLobbyPresenter r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.x
        public void a(int r9) {
            GamePlayTabPresenter r0 = (GamePlayTabPresenter) this.a.getPresenter(GamePlayTabPresenter.class);
            String r1 = this.b.a();
            com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.b[] r3 = new com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.b[1];
            Iterator<T> r4 = this.b.b().iterator();
        L4:
            if (r4.hasNext() == false) goto L17;
            Object r5 = r4.next();
            if (((com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.b) r5).a() != r9) goto L8;
            boolean r6 = true;
        L9:
            if (r6 == false) goto L4;
            r3[0] = r5;
            r0.Kf(new com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a(r1, kotlin.collections.r.r(r3)));
            if ((this.a.ef() instanceof DefaultWindow) == true) goto L13;
            return;
        L13:
            if (GameLobbyPresenter.qf(this.a) == null) goto L24;
            AbsChannelWindow r10 = this.a.ef();
            Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
            r10.getPanelLayer().jc(GameLobbyPresenter.qf(this.a), true);
            return;
        L24:
            return;
        L8:
            r6 = false;
            goto L9
        L17:
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    public static final class h implements x {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ com.yy.hiyo.game.base.bean.GameInfo b;

        h(GameLobbyPresenter r1, com.yy.hiyo.game.base.bean.GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.x
        public void a(int r3) {
            GameLobbyPresenter.Cf(this.a, this.b, r3);
            if ((this.a.ef() instanceof DefaultWindow) == true) goto L5;
            return;
        L5:
            if (GameLobbyPresenter.qf(this.a) == null) goto L9;
            AbsChannelWindow r4 = this.a.ef();
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
            r4.getPanelLayer().jc(GameLobbyPresenter.qf(this.a), true);
            return;
        }
    }

    public static final class i implements com.yy.appbase.callback.b<QuitTeamRes> {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.appbase.callback.b<QuitTeamRes> d;
        final /* synthetic */ int f;

        i(GameLobbyPresenter r1, String r2, String r3, com.yy.appbase.callback.b<QuitTeamRes> r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(QuitTeamRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r8, @Nullable String r9, @NotNull Object... r10) {
            Intrinsics.checkNotNullParameter(r10, "ext");
            com.yy.base.featurelog.d.a(GameLobbyPresenter.uf(this.a), "quitTeam Fail,msg:" + r9 + ", errorCode:" + r8, new Object[0]);
            if (com.yy.base.g.f == false) goto L5;
            ToastUtils.q(GameLobbyPresenter.tf(this.a), "quitTeam Fail:" + r8, 0);
        L5:
            ECode r0 = ECode.TEAM_NOT_FOUND;
            if (r8 != r0.getValue()) goto L10;
            ToastUtils.q(GameLobbyPresenter.tf(this.a), x0.k(R.string.tips_group_game_invite_invalid), 0);
            BaseImMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().G(this.b, this.c, 3, this.a.getChannel().t3().d4());
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r3 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r3 == null) goto L10;
            r3.b8(r1);
        L10:
            int r2 = GameLobbyPresenter.sf(this.a, this.b);
            if (r2 <= (-1)) goto L15;
            x1 r4 = (x1) GameLobbyPresenter.wf(this.a).remove(r2);
            GameLobbyPresenter.rf(this.a).notifyItemRemoved(r2);
            GameChannelInfoPresenter r5 = (GameChannelInfoPresenter) this.a.getPresenter(GameChannelInfoPresenter.class);
            if (r5 == null) goto L17;
            r5.lf(r4, IGameChannelInfoService$InfoState.UPDATE);
        L17:
            if (this.f == 2) goto L19;
        L23:
            com.yy.appbase.callback.b<QuitTeamRes> r6 = this.d;
            if (r6 == null) goto L27;
            r6.W8(r8, r9, new Object[]{r10});
            return;
        L27:
            return;
        L19:
            if (r8 != ECode.HAS_QUIT_TEAM.getValue()) goto L21;
        L22:
            GameLobbyPresenter.pf(this.a);
            goto L23
        L21:
            if (r8 != r0.getValue()) goto L23;
        L15:
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "handleTeamListUpdate():item not existed.", new Object[0]);
            goto L17
        }

        public void a(@Nullable QuitTeamRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            int r0 = GameLobbyPresenter.sf(this.a, this.b);
            if (r0 <= (-1)) goto L9;
            x1 r2 = (x1) GameLobbyPresenter.wf(this.a).get(r0);
            if ((r2 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == false) goto L10;
            ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) r2).h(false);
            GameLobbyPresenter.wf(this.a).set(r0, r2);
            GameLobbyPresenter.rf(this.a).Q3(r0);
            GameChannelInfoPresenter r1 = (GameChannelInfoPresenter) this.a.getPresenter(GameChannelInfoPresenter.class);
            if (r1 == null) goto L10;
            r1.lf(r2, IGameChannelInfoService$InfoState.UPDATE);
        L10:
            BaseImMsg r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().G(this.b, this.c, 1, this.a.getChannel().t3().d4());
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r4 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r4 == null) goto L13;
            r4.b8(r3);
        L13:
            com.yy.appbase.callback.b<QuitTeamRes> r5 = this.d;
            if (r5 == null) goto L17;
            r5.O1(r7, new Object[]{r8});
            return;
        L17:
            return;
        L9:
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "quitTeam() error,position:" + r0, new Object[0]);
            goto L10
        }
    }

    public static final class j implements com.yy.appbase.callback.b<GetTeamGameFromReconnectRes> {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ String b;

        j(GameLobbyPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTeamGameFromReconnectRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "getReconnect info error,code:" + r3 + ",msg:" + r4, new Object[0]);
        }

        public void a(@Nullable GetTeamGameFromReconnectRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l(GameLobbyPresenter.uf(this.a), "reconnect to game,gameId:" + this.b, new Object[0]);
            if (r4 == null) goto L9;
            TeamNotify r6 = r4.notify;
            if (r6 == null) goto L9;
            GameMatch r7 = r6.gameMatch;
            if (r7 == null) goto L9;
            GameLobbyPresenter r8 = this.a;
            Intrinsics.checkNotNullExpressionValue(r7, "data.notify.gameMatch");
            GameLobbyPresenter.xf(r8, r7);
            return;
        L9:
            com.yy.base.logger.m.d(GameLobbyPresenter.uf(this.a), "reconnect to game error.result:" + r4, new Object[0]);
        }
    }

    public static final class k implements com.yy.hiyo.game.service.protocol.g {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ com.yy.hiyo.game.base.bean.GameInfo b;

        k(GameLobbyPresenter r1, com.yy.hiyo.game.base.bean.GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void b(@NotNull String r10) {
            Intrinsics.checkNotNullParameter(r10, "teamId");
            int r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a.e()).t3().H1(com.yy.appbase.account.b.n());
            OutsideGameInviteMsg r11 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().h0(this.a.e(), r10, this.b.getTeamTemplate(), this.b, r8);
            r11.setPid(this.a.e());
            r11.setChannelName(this.a.af());
            r11.setGameInfo(this.b);
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r0 == null) goto L5;
            r0.b8(r11);
        L5:
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.d(this.a.e(), this.a.getChannel().t3().d4(), 2);
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void c(@Nullable com.yy.hiyo.game.service.bean.l r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void d(@Nullable com.yy.hiyo.game.service.bean.l r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void onDestroy() {
        }
    }

    public static final class l implements com.yy.hiyo.channel.component.textgroup.gameplay.match.a.b {
        final /* synthetic */ GameLobbyPresenter a;
        final /* synthetic */ com.yy.hiyo.game.service.bean.j b;
        final /* synthetic */ com.yy.hiyo.game.base.bean.GameInfo c;

        l(GameLobbyPresenter r1, com.yy.hiyo.game.service.bean.j r2, com.yy.hiyo.game.base.bean.GameInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.match.a.b
        public void onDismiss() {
            u r0 = u.a;
            FragmentActivity r1 = GameLobbyPresenter.tf(this.a);
            String r2 = this.b.getGameInfo().gid;
            Intrinsics.checkNotNullExpressionValue(r2, "gamePlayContext.gameInfo.gid");
            if (r0.a(r1, r2, GameLobbyPresenter.Af(this.a)) == false) goto L10;
            this.b.addExtendValue("game_from", GameContextDef$GameFrom.GAME_VOICE_JOIN.getId());
            com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
            if (r3 == null) goto L11;
            com.yy.hiyo.game.service.f r4 = (com.yy.hiyo.game.service.f) r3.U(com.yy.hiyo.game.service.f.class);
            if (r4 == null) goto L12;
            r4.Yx(this.c, this.b);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public GameLobbyPresenter() {
        this.h = GameLobbyPresenter.class.getSimpleName();
        this.i = kotlin.k.b(new GameLobbyPresenter$gameLobbyPanel$2(this));
        this.j = kotlin.k.b(new GameLobbyPresenter$basePanel$2(this));
        this.k = kotlin.k.b(new GameLobbyPresenter$_dataList$2(this));
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(m1.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ITeamUpGameService::class.java)");
        this.l = (m1) r0;
        this.m = kotlin.k.b(GameLobbyPresenter$gameLobbyNotifyDispatchService$2.INSTANCE);
        this.n = kotlin.k.b(new GameLobbyPresenter$teamNotifyHandler$2(this));
        this.o = new d(this);
    }

    public static final /* synthetic */ boolean Af(GameLobbyPresenter r0) {
        return r0.Wf();
    }

    public static final /* synthetic */ void Bf(GameLobbyPresenter r0, String r1) {
        r0.ag(r1);
    }

    public static final /* synthetic */ void Cf(GameLobbyPresenter r0, com.yy.hiyo.game.base.bean.GameInfo r1, int r2) {
        r0.bg(r1, r2);
    }

    private final void Df(String r4) {
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r1.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        com.yy.hiyo.game.base.bean.GameInfo r5 = r2.getGameInfoByGid(r4);
    L8:
        if (r5 == null) goto L16;
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r6 = r3.U(IGameService.class);
        Intrinsics.e(r6);
        if (((IGameService) r6).ry(r5) == true) goto L16;
        r5.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.not);
        com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L18;
        IGameService r0 = (IGameService) r7.U(IGameService.class);
        if (r0 == null) goto L19;
        r0.Wf(r5, GameDownloadInfo.DownloadType.no_pause);
        return;
    L19:
        return;
    L18:
        return;
    L16:
        com.yy.base.logger.m.d(this.h, "downloadGame error,gameInfo:" + r5, new Object[0]);
        return;
    L7:
        r5 = null;
        goto L8
    }

    private final void Ff() {
        t.a.c(e(), new b(this));
    }

    private final com.yy.framework.core.ui.l Gf() {
        return (com.yy.framework.core.ui.l) this.j.getValue();
    }

    private final com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.k Hf() {
        return (com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.k) this.m.getValue();
    }

    private final com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.h If() {
        return (com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.h) this.i.getValue();
    }

    private final int Jf(String r6) {
        Iterator<x1> r0 = Of().iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        x1 r3 = r0.next();
        if ((r3 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == false) goto L9;
    L7:
        boolean r4 = Intrinsics.c(r3.a(), r6);
    L12:
        if (r4 == true) goto L19;
        r2 = r2 + 1;
        goto L4
    L19:
        return r2;
    L9:
        if ((r3 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b) == true) goto L7;
        r4 = false;
        goto L12
    L15:
        return -1;
    }

    private final FragmentActivity Kf() {
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context");
        return r0;
    }

    private final com.yy.hiyo.mvp.base.j.a<TeamNotify> Lf() {
        return (com.yy.hiyo.mvp.base.j.a) this.n.getValue();
    }

    private final void Nf(long r3, String r5, Function1<? super Integer, Unit> r6) {
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).zi(r3, r5, new c(r6));
    }

    private final List<x1> Of() {
        return (List) this.k.getValue();
    }

    private final void Pf(GameMatch r18) {
        Function0<Unit> r5 = this.p;
        if (r5 == null) goto L5;
        r5.invoke();
    L5:
        GameMode r6 = r18.gameMode;
        if (r6 != null) goto L8;
        int r7 = -1;
    L9:
        com.yy.hiyo.game.base.bean.GameInfo r12 = null;
        if (r7 != 1) goto L12;
        com.yy.hiyo.game.service.bean.j r8 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
        r8.addExtendValue("extend_channel_id", e());
        r8.addExtendValue("first_ent_type", 13);
        r8.addExtendValue("second_ent_type", 1);
        String r9 = r18.gameMatchPk.game_id;
        com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L43;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r10.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L43;
        com.yy.hiyo.game.base.bean.GameInfo r4 = r3.getGameInfoByGid(r9);
    L44:
        if (r4 == null) goto L57;
        r8.setGameInfo(r4);
        r8.setGameUrl(r18.gameMatchPk.resource.url);
        r8.setPlayerSessionId(r18.gameMatchPk.resource.roomId);
        Long r11 = r18.gameMatchPk.uid;
        Intrinsics.checkNotNullExpressionValue(r11, "notify.gameMatchPk.uid");
        long r13 = r11.longValue();
        com.yy.appbase.kvomodule.d r14 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r14);
        Long r15 = r18.gameMatchPk.uid;
        Intrinsics.checkNotNullExpressionValue(r15, "notify.gameMatchPk.uid");
        r8.updateUserInfo(r13, ((com.yy.appbase.kvomodule.module.c) r14).p(r15.longValue(), null));
        r8.updateUserInfo(com.yy.appbase.account.b.n(), ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()));
        Long r16 = r18.gameMatchPk.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.gameMatchPk.uid");
        List<Long> r2 = kotlin.collections.r.g(new Long[]{Long.valueOf(com.yy.appbase.account.b.n()), r16});
        if (r18.teamBattleType.getValue() != TeamBattleType.TBBattle.getValue()) goto L48;
        boolean r17 = true;
    L49:
        ig(r2, r4, r8, r17);
        return;
    L48:
        r17 = false;
        goto L49
    L57:
        return;
    L43:
        r4 = null;
        goto L44
    L12:
        if (r7 == 2) goto L30;
        if (r7 != 3) goto L58;
        com.yy.hiyo.game.service.bean.teamgame.a r19 = new com.yy.hiyo.game.service.bean.teamgame.a(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
        r19.addExtendValue("extend_channel_id", e());
        r19.addExtendValue("first_ent_type", 13);
        r19.addExtendValue("second_ent_type", 1);
        String r20 = r18.gameMatchTeam.game_id;
        com.yy.appbase.service.c0 r21 = ServiceManagerProxy.d();
        if (r21 == null) goto L20;
        com.yy.hiyo.game.service.i r22 = (com.yy.hiyo.game.service.i) r21.U(com.yy.hiyo.game.service.i.class);
        if (r22 == null) goto L20;
        r12 = r22.getGameInfoByGid(r20);
    L20:
        if (r12 == null) goto L53;
        r19.setGameInfo(r12);
        r19.setPlayerSessionId(r18.gameMatchTeam.room_id);
        r19.setGameUrl(r18.gameMatchTeam.url);
        r19.d(r18.gameMatchTeam.team_id);
        ArrayList r23 = new ArrayList();
        Iterator<UserInfo> r1 = r18.gameMatchTeam.players.iterator();
    L23:
        if (r1.hasNext() == false) goto L25;
        UserInfo r24 = r1.next();
        g0 r25 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r26 = r24.uid;
        Intrinsics.checkNotNullExpressionValue(r26, "item.uid");
        UserInfoKS r27 = r25.u3(r26.longValue());
        Intrinsics.checkNotNullExpressionValue(r27, "getService(\n            …  ).getUserInfo(item.uid)");
        r23.add(r27);
        goto L23
    L25:
        r19.e(r23);
        List<Long> r28 = new ArrayList(kotlin.collections.r.w(r23, 10));
        Iterator r29 = r23.iterator();
    L27:
        if (r29.hasNext() == false) goto L29;
        r28.add(Long.valueOf(((UserInfoKS) r29.next()).uid));
        goto L27
    L29:
        ig(r28, r12, r19, false);
        return;
    L53:
        return;
    L58:
        return;
    L30:
        com.yy.hiyo.game.service.bean.e r30 = new com.yy.hiyo.game.service.bean.e(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
        r30.addExtendValue("extend_channel_id", e());
        r30.addExtendValue("first_ent_type", 13);
        r30.addExtendValue("second_ent_type", 1);
        String r31 = r18.gameMatch2v2.game_id;
        com.yy.appbase.service.c0 r32 = ServiceManagerProxy.d();
        if (r32 == null) goto L35;
        com.yy.hiyo.game.service.i r33 = (com.yy.hiyo.game.service.i) r32.U(com.yy.hiyo.game.service.i.class);
        if (r33 == null) goto L35;
        com.yy.hiyo.game.base.bean.GameInfo r34 = r33.getGameInfoByGid(r31);
    L36:
        if (r34 == null) goto L55;
        r30.setGameInfo(r34);
        r30.setGameUrl(r18.gameMatch2v2.resource.url);
        r30.setPlayerSessionId(r18.gameMatch2v2.resource.roomId);
        LinkedHashMap r35 = new LinkedHashMap();
        LinkedHashMap r36 = new LinkedHashMap();
        Long r37 = r18.gameMatch2v2.red.get(0).uid;
        com.yy.appbase.kvomodule.d r38 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r38);
        Intrinsics.checkNotNullExpressionValue(r37, "uid1");
        UserInfoKS r39 = ((com.yy.appbase.kvomodule.module.c) r38).p(r37.longValue(), null);
        Long r40 = r18.gameMatch2v2.red.get(1).uid;
        com.yy.appbase.kvomodule.d r110 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r110);
        Intrinsics.checkNotNullExpressionValue(r40, "uid2");
        UserInfoKS r111 = ((com.yy.appbase.kvomodule.module.c) r110).p(r40.longValue(), null);
        Long r112 = r18.gameMatch2v2.blue.get(0).uid;
        com.yy.appbase.kvomodule.d r113 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r113);
        Intrinsics.checkNotNullExpressionValue(r112, "uid3");
        com.yy.hiyo.game.base.bean.GameInfo r114 = r34;
        UserInfoKS r41 = ((com.yy.appbase.kvomodule.module.c) r113).p(r112.longValue(), null);
        Long r42 = r18.gameMatch2v2.blue.get(1).uid;
        com.yy.appbase.kvomodule.d r43 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r43);
        Intrinsics.checkNotNullExpressionValue(r42, "uid4");
        UserInfoKS r44 = ((com.yy.appbase.kvomodule.module.c) r43).p(r42.longValue(), null);
        Intrinsics.checkNotNullExpressionValue(r39, "userInfoKs1");
        r35.put(r37, r39);
        Intrinsics.checkNotNullExpressionValue(r111, "userInfoKs2");
        r35.put(r40, r111);
        Intrinsics.checkNotNullExpressionValue(r41, "userInfoKs3");
        r36.put(r112, r41);
        Intrinsics.checkNotNullExpressionValue(r44, "userInfoKs4");
        r36.put(r42, r44);
        r30.c(r35);
        r30.d(r36);
        ig(kotlin.collections.r.g(new Long[]{r37, r40, r112, r42}), r114, r30, false);
        return;
    L55:
        return;
    L35:
        r34 = null;
        goto L36
    L8:
        r7 = a.a[r6.ordinal()];
        goto L9
    }

    private final void Qf(LabelTips r1) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.yy.hiyo.channel.base.bean.x1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameChannelInfoPresenter] */
    private final void Rf(TeamListUpdate r19) {
        final Ref$IntRef r2 = new Ref$IntRef();
        r2.element = -1;
        ?? r4 = (GameChannelInfoPresenter) getPresenter(GameChannelInfoPresenter.class);
        ChallengeInfo r5 = r19.challengeInfo;
        String r6 = null;
        if (r5 == null) goto L7;
        GameInfo r7 = r5.gameInfo;
        if (r7 == null) goto L7;
        String r8 = r7.gameID;
    L9:
        if (p1.G(r8) == false) goto L15;
        ChallengeInfo r9 = r19.challengeInfo;
        if (r9 == null) goto L20;
        GameInfo r10 = r9.gameInfo;
        if (r10 == null) goto L20;
    L19:
        r6 = r10.gameID;
    L20:
        com.yy.hiyo.game.base.bean.GameInfo r11 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6);
        UpdateType r12 = UpdateType.TeamDeleted;
        UpdateType r13 = r19.updateType;
        int r14 = 0;
        if (r12 == r13) goto L25;
        if (r11 != null) goto L25;
        com.yy.base.logger.m.d(this.h, "handleTeamListUpdate type:" + r19.updateType + ", gid:" + r6 + " ,gameInfo null!!!", new Object[0]);
        return;
    L25:
        if (r13 != null) goto L27;
        int r15 = -1;
    L28:
        int r16 = 1;
        if (r15 != 1) goto L31;
        ChallengeInfo r17 = r19.challengeInfo;
        if (r17 == null) goto L159;
        String r18 = r17.teamID;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.challengeInfo.teamID");
        int r20 = Jf(r18);
        r2.element = r20;
        if (r20 <= (-1)) goto L150;
        Boolean r3 = r19.challengeInfo.isDisable;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.challengeInfo.isDisable");
        if (r3.booleanValue() == false) goto L126;
        x1 r1 = Of().remove(r2.element);
        If().notifyItemRemoved(r2.element);
        if (r4 == 0) goto L180;
        r4.lf(r1, IGameChannelInfoService$InfoState.DELETE);
        return;
    L180:
        return;
    L126:
        ChallengeInfo r21 = r19.challengeInfo;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.challengeInfo");
        final com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r22 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a(r21);
        if ((Of().get(r2.element) instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) == true) goto L129;
        return;
    L129:
        x1 r23 = Of().get(r2.element);
        Intrinsics.f(r23, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.ChallengeItemEntity");
        Of().set(r2.element, r22);
        If().N3(r2.element);
        if (r22.g() == ((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a) r23).g()) goto L132;
        If().M3(r2.element);
    L132:
        if (r4 == 0) goto L134;
        r4.lf(r22, IGameChannelInfoService$InfoState.UPDATE);
    L134:
        Integer r24 = r19.challengeInfo.started;
        if (r24 != null) goto L138;
    L141:
        Long r25 = r19.challengeInfo.defenderUid;
        long r26 = com.yy.appbase.account.b.n();
        if (r25 == null) goto L148;
        if (r25.longValue() != r26) goto L148;
        Runnable r27 = new m(r2, this, r22);
    L140:
        com.yy.base.taskexecutor.u.X(r27, 500);
        return;
    L148:
        if ((Of().size() - 1) <= 0) goto L183;
        r27 = new n(this, r2, r22);
        goto L140
    L183:
        return;
    L138:
        if (r24.intValue() != 1) goto L141;
        r27 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.l(r2, this, r22);
        goto L140
    L150:
        ChallengeInfo r28 = r19.challengeInfo;
        Intrinsics.checkNotNullExpressionValue(r28, "notify.challengeInfo");
        ?? r29 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a(r28);
        Long r30 = r19.challengeInfo.defenderUid;
        long r31 = com.yy.appbase.account.b.n();
        if (r30 != null) goto L154;
    L156:
        Of().add(r29);
        If().O3(Of().size() - 1);
    L157:
        if (r4 == 0) goto L184;
    L158:
        r4.lf(r29, IGameChannelInfoService$InfoState.UPDATE);
        return;
    L184:
        return;
    L154:
        if (r30.longValue() != r31) goto L156;
        Of().add(0, r29);
        If().O3(0);
        goto L157
    L159:
        com.yy.base.logger.m.d(this.h, "update Content is null!!! notify:" + r19, new Object[0]);
        return;
    L31:
        if (r15 != 2) goto L33;
        TeamInfo r32 = r19.teamInfo;
        if (r32 == null) goto L116;
        String r33 = r32.teamID;
        Intrinsics.checkNotNullExpressionValue(r33, "notify.teamInfo.teamID");
        int r34 = Jf(r33);
        r2.element = r34;
        if (r34 <= (-1)) goto L177;
        List<UserInfo> r35 = r19.teamInfo.userInfos;
        Intrinsics.checkNotNullExpressionValue(r35, "notify.teamInfo.userInfos");
        if ((r35 instanceof Collection) == true) goto L88;
    L90:
        Iterator r36 = r35.iterator();
    L92:
        if (r36.hasNext() == false) goto L89;
        Long r37 = ((UserInfo) r36.next()).uid;
        long r110 = com.yy.appbase.account.b.n();
        if (r37 != null) goto L97;
    L99:
        boolean r38 = false;
    L100:
        if (r38 == false) goto L92;
        boolean r39 = true;
    L102:
        TeamInfo r40 = r19.teamInfo;
        Intrinsics.checkNotNullExpressionValue(r40, "notify.teamInfo");
        final com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b r41 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b(r40);
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r42 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r43 = r41.a();
        String r111 = r41.z();
        if (r39 == false) goto L105;
        r16 = 2;
    L105:
        BaseImMsg r44 = r42.G(r43, r111, r16, getChannel().t3().d4());
        if (r44 == null) goto L110;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r45 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r45 == null) goto L110;
        r45.b8(r44);
    L110:
        r41.h(r39);
        Of().set(r2.element, r41);
        if (r4 == 0) goto L113;
        r4.lf(r41, IGameChannelInfoService$InfoState.UPDATE);
    L113:
        If().S3(r2.element);
        If().Q3(r2.element);
        com.yy.base.logger.m.l(this.h, "teamUpdating,datalist:" + Of() + ",position:" + r2.element, new Object[0]);
        if (r41.c() == false) goto L178;
        r27 = new o(r2, this, r41);
        goto L140
    L178:
        return;
    L97:
        if (r37.longValue() != r110) goto L99;
        r38 = true;
    L89:
        r39 = false;
        goto L102
    L88:
        if (r35.isEmpty() == false) goto L90;
    L177:
        return;
    L116:
        com.yy.base.logger.m.d(this.h, "update Content is null!!! notify:" + r19, new Object[0]);
        return;
    L33:
        if (r15 != 3) goto L35;
        TeamInfo r46 = r19.teamInfo;
        if (r46 == null) goto L80;
        String r47 = r46.teamID;
        Intrinsics.checkNotNullExpressionValue(r47, "notify.teamInfo.teamID");
        int r48 = Jf(r47);
        r2.element = r48;
        if (r48 <= (-1)) goto L79;
        x1 r49 = Of().remove(r2.element);
        if (r4 == 0) goto L78;
        TeamInfo r50 = r19.teamInfo;
        Intrinsics.checkNotNullExpressionValue(r50, "notify.teamInfo");
        r4.lf(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b(r50), IGameChannelInfoService$InfoState.DELETE);
    L78:
        If().notifyItemRemoved(r2.element);
        return;
    L79:
        com.yy.base.logger.m.d(this.h, "handleTeamListUpdate():item not existed.", new Object[0]);
        return;
    L80:
        com.yy.base.logger.m.d(this.h, "update Content is null!!! notify:" + r19, new Object[0]);
        return;
    L35:
        if (r15 == 4) goto L37;
        com.yy.base.logger.m.d(this.h, "handleTeamListUpdate():can not handle the updateType.", new Object[0]);
        return;
    L37:
        TeamInfo r51 = r19.teamInfo;
        if (r51 == null) goto L70;
        List<UserInfo> r52 = r51.userInfos;
        Intrinsics.checkNotNullExpressionValue(r52, "notify.teamInfo.userInfos");
        if ((r52 instanceof Collection) == true) goto L42;
    L44:
        Iterator r53 = r52.iterator();
    L46:
        if (r53.hasNext() == false) goto L43;
        Long r54 = ((UserInfo) r53.next()).uid;
        long r55 = com.yy.appbase.account.b.n();
        if (r54 != null) goto L51;
    L53:
        boolean r56 = false;
    L54:
        if (r56 == false) goto L46;
        boolean r57 = true;
    L56:
        String r58 = r19.teamInfo.teamID;
        Intrinsics.checkNotNullExpressionValue(r58, "notify.teamInfo.teamID");
        int r59 = Jf(r58);
        r2.element = r59;
        if (r59 == (-1)) goto L59;
        return;
    L59:
        TeamInfo r60 = r19.teamInfo;
        Intrinsics.checkNotNullExpressionValue(r60, "notify.teamInfo");
        r29 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b(r60);
        r29.h(r57);
        List r61 = Of();
        if (r57 == false) goto L62;
        r61.add(0, r29);
    L63:
        com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.h r62 = If();
        if (r57 == true) goto L67;
        r14 = Of().size() - 1;
    L67:
        r62.O3(r14);
        if (r4 != 0) goto L158;
        return;
    L62:
        r61.add(r29);
        goto L63
    L51:
        if (r54.longValue() != r55) goto L53;
        r56 = true;
    L43:
        r57 = false;
        goto L56
    L42:
        if (r52.isEmpty() == false) goto L44;
    L70:
        com.yy.base.logger.m.d(this.h, "update Content is null!!! notify:" + r19, new Object[0]);
        return;
    L27:
        r15 = a.b[r13.ordinal()];
        goto L28
    L15:
        TeamInfo r63 = r19.teamInfo;
        if (r63 == null) goto L20;
        r10 = r63.gameInfo;
        if (r10 == null) goto L20;
    L7:
        r8 = null;
        goto L9
    }

    private static final void Sf(Ref$IntRef r2, GameLobbyPresenter r3, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r4) {
        Intrinsics.checkNotNullParameter(r2, "$position");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$item");
        if (r2.element >= r3.Of().size()) goto L5;
        r3.Of().remove(r2.element);
    L5:
        r3.Of().add(r4);
        r3.If().P3(r2.element, r3.Of().size() - 1);
    }

    private static final void Tf(Ref$IntRef r2, GameLobbyPresenter r3, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r4) {
        Intrinsics.checkNotNullParameter(r2, "$position");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$item");
        if (r2.element >= r3.Of().size()) goto L5;
        r3.Of().remove(r2.element);
    L5:
        r3.Of().add(0, r4);
        r3.If().P3(r2.element, 0);
    }

    private static final void Uf(GameLobbyPresenter r3, Ref$IntRef r4, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$position");
        Intrinsics.checkNotNullParameter(r5, "$item");
        if ((r3.Of().size() - 1) <= 0) goto L9;
        int r0 = new Random().nextInt(r3.Of().size() - 1) + 1;
        if (r4.element >= r3.Of().size()) goto L7;
        r3.Of().remove(r4.element);
    L7:
        r3.Of().add(r0, r5);
        r3.If().P3(r4.element, r0);
        return;
    }

    private static final void Vf(Ref$IntRef r2, GameLobbyPresenter r3, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b r4) {
        Intrinsics.checkNotNullParameter(r2, "$position");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$item");
        if (r2.element >= r3.Of().size()) goto L5;
        r3.Of().remove(r2.element);
    L5:
        r3.Of().add(0, r4);
        r3.If().P3(r2.element, 0);
    }

    private final boolean Wf() {
        BaseRoomGameContext r0 = getChannel().W2().B6();
        if (r0 == null) goto L5;
        boolean r1 = r0.getGamePlaying();
    L6:
        com.yy.base.logger.m.l(this.h, "isBasicRoomGamePlaying:" + r1, new Object[0]);
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    private static final void Xf(GameLobbyPresenter r2, String r3, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L12;
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L7;
        DefaultWindow r1 = (DefaultWindow) r0;
    L8:
        if (r1 == null) goto L10;
        r1.getPanelLayer().lc();
    L10:
        r2.Yf(r3, r4);
        return;
    L7:
        r1 = null;
        goto L8
    }

    private final void ag(String r3) {
        t.a.d(r3, new j(this, r3));
    }

    private final void bg(final com.yy.hiyo.game.base.bean.GameInfo r21, int r22) {
        if (4 != r21.getGameMode()) goto L5;
        GameLobbyPresenter r4 = (GameLobbyPresenter) getPresenter(GameLobbyPresenter.class);
        String r5 = e();
        String r6 = af();
        String r7 = r21.gid;
        Intrinsics.checkNotNullExpressionValue(r7, "gameInfo.gid");
        r4.Ef(r5, r6, r7, 1, r22, new k(this, r21));
        return;
    L5:
        t r11 = t.a;
        long r12 = com.yy.appbase.account.b.n();
        String r14 = r21.gid;
        Intrinsics.checkNotNullExpressionValue(r14, "gameInfo.gid");
        String r15 = r21.getGname();
        Intrinsics.checkNotNullExpressionValue(r15, "gameInfo.gname");
        String r2 = r21.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.iconUrl");
        r11.b(r12, r14, r15, r2, e(), r22, new GameLobbyPresenter$requestNewMatch$2(this, r21));
    }

    static /* synthetic */ void cg(GameLobbyPresenter r0, com.yy.hiyo.game.base.bean.GameInfo r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        r0.bg(r1, r2);
    }

    private final void gg(com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r5, x r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r5.b().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.b r1 = (com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.b) r7.next();
        r0.add(new a0(r1.a(), r1.b()));
        goto L4
    L6:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.c r8 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.c(Kf(), r0, r6);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r9.addRule(12);
        Gf().setShowAnim(Gf().createBottomShowAnimation());
        Gf().setHideAnim(Gf().createBottomHideAnimation());
        Gf().setContent(r8, r9);
        if ((ef() instanceof DefaultWindow) == false) goto L11;
        AbsChannelWindow r10 = ef();
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r10.getPanelLayer().xc(Gf(), true);
        return;
    }

    private final void hg(MultiModeInfo r9, x r10) {
        ArrayList r0 = new ArrayList();
        List<GameModeInfo> r11 = r9.getModeList();
        Intrinsics.checkNotNullExpressionValue(r11, "multiModeInfo.modeList");
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        GameModeInfo r1 = (GameModeInfo) r12.next();
        int r4 = r1.getId();
        d0 r5 = d0.a;
        String r6 = x0.k(R.string.team_game_room_player_count_tips);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.team_…e_room_player_count_tips)");
        String r2 = String.format(r6, Arrays.copyOf(new Object[]{Integer.valueOf(r1.getPlayerCount())}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
        r0.add(new a0(r4, r2));
        goto L4
    L6:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.c r13 = new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.c(Kf(), r0, r10);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -2);
        r14.addRule(12);
        Gf().setShowAnim(Gf().createBottomShowAnimation());
        Gf().setHideAnim(Gf().createBottomHideAnimation());
        Gf().setContent(r13, r14);
        if ((ef() instanceof DefaultWindow) == false) goto L11;
        AbsChannelWindow r15 = ef();
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r15.getPanelLayer().xc(Gf(), true);
        return;
    }

    private final void ig(List<Long> r4, com.yy.hiyo.game.base.bean.GameInfo r5, com.yy.hiyo.game.service.bean.j r6, boolean r7) {
        r6.addExtendValue("extend_channel_id", ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e());
        r6.addExtendValue("from_game_hall", Boolean.valueOf(!r7));
        r6.addExtendValue("from_game_challenge", Boolean.valueOf(r7));
        r6.addExtendValue("KEY_CHANNEL_INVITE_TOKEN", ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().pwdToken);
        String r1 = r5.gid;
        Intrinsics.checkNotNullExpressionValue(r1, "gameInfo.gid");
        new com.yy.framework.core.ui.dialog.frame.h(Kf()).x(new com.yy.hiyo.channel.component.textgroup.gameplay.match.a(r1, kotlin.collections.r.X0(r4), r7, new l(this, r6, r5)));
        Runnable r8 = this.q;
        if (r8 == null) goto L6;
        r8.run();
        return;
    }

    public static /* synthetic */ void jf(Ref$IntRef r0, GameLobbyPresenter r1, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.b r2) {
        Vf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(GameLobbyPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Xf(r0, r1, r2);
    }

    public static /* synthetic */ void lf(Ref$IntRef r0, GameLobbyPresenter r1, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r2) {
        Tf(r0, r1, r2);
    }

    public static /* synthetic */ void mf(Ref$IntRef r0, GameLobbyPresenter r1, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r2) {
        Sf(r0, r1, r2);
    }

    public static /* synthetic */ void nf(GameLobbyPresenter r0, Ref$IntRef r1, com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r2) {
        Uf(r0, r1, r2);
    }

    public static final /* synthetic */ void pf(GameLobbyPresenter r0) {
        r0.Ff();
    }

    public static final /* synthetic */ com.yy.framework.core.ui.l qf(GameLobbyPresenter r0) {
        return r0.Gf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.h rf(GameLobbyPresenter r0) {
        return r0.If();
    }

    public static final /* synthetic */ int sf(GameLobbyPresenter r0, String r1) {
        return r0.Jf(r1);
    }

    public static final /* synthetic */ FragmentActivity tf(GameLobbyPresenter r0) {
        return r0.Kf();
    }

    public static final /* synthetic */ String uf(GameLobbyPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void vf(GameLobbyPresenter r0, long r1, String r3, Function1 r4) {
        r0.Nf(r1, r3, r4);
    }

    public static final /* synthetic */ List wf(GameLobbyPresenter r0) {
        return r0.Of();
    }

    public static final /* synthetic */ void xf(GameLobbyPresenter r0, GameMatch r1) {
        r0.Pf(r1);
    }

    public static final /* synthetic */ void yf(GameLobbyPresenter r0, LabelTips r1) {
        r0.Qf(r1);
    }

    public static final /* synthetic */ void zf(GameLobbyPresenter r0, TeamListUpdate r1) {
        r0.Rf(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void C4(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "teamId");
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Zf(r2, r3, r4, null);
    }

    public void Ef(@NotNull String r9, @Nullable String r10, @NotNull String r11, int r12, int r13, @NotNull com.yy.hiyo.game.service.protocol.g r14) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r11, "gameId");
        Intrinsics.checkNotNullParameter(r14, "callback");
        com.yy.hiyo.game.service.bean.l r15 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L7;
        com.yy.hiyo.game.base.bean.GameInfo r2 = r1.getGameInfoByGid(r11);
    L8:
        r15.setGameInfo(r2);
        r15.r(r9);
        r15.s(r10);
        r15.x(r13);
        com.yy.appbase.service.c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L13;
        com.yy.hiyo.game.service.f r17 = (com.yy.hiyo.game.service.f) r16.U(com.yy.hiyo.game.service.f.class);
        if (r17 == null) goto L13;
        r17.LD(r2, r15, r14);
    L13:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.b(r15.e(), r9, getChannel().t3().d4(), r11, 1);
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L9;
        com.yy.hiyo.channel.cbase.context.c r4 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r4 == null) goto L9;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r5 = r4.E5();
        if (r5 == null) goto L9;
        r5.G4(this.o);
    L9:
        Hf().a(Lf());
        com.yy.hiyo.proto.r.o().B(Hf());
        com.yy.base.featurelog.d.b(this.h, "register notify", new Object[0]);
    }

    @NotNull
    public View Mf() {
        return If();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void N2(@NotNull String r19, @NotNull String r20, boolean r21, int r22) {
        Intrinsics.checkNotNullParameter(r19, "teamId");
        Intrinsics.checkNotNullParameter(r20, "gameId");
        if (u.a.a(Kf(), r20, Wf()) == false) goto L22;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        IGameService r1 = null;
        if (r0 == null) goto L9;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L9;
        com.yy.hiyo.game.base.bean.GameInfo r9 = r2.getGameInfoByGid(r20);
    L10:
        if (r9 == null) goto L24;
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L14;
        r1 = (IGameService) r3.U(IGameService.class);
    L14:
        Intrinsics.e(r1);
        if (r1.ry(r9) == false) goto L21;
        t.a.e(com.yy.appbase.account.b.n(), r19, e(), new e(this, r19, r21, r9, r20, r22));
        if (r9.getGameMode() != 1) goto L19;
        int r11 = 1;
    L20:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j r10 = com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a;
        String r12 = e();
        int r13 = getChannel().t3().d4();
        String r15 = r9.gid;
        Intrinsics.checkNotNullExpressionValue(r15, "it.gid");
        r10.l(r11, r12, r13, r22, r15, "", -1);
        return;
    L19:
        r11 = 2;
        goto L20
    L21:
        Df(r20);
        return;
    L24:
        return;
    L9:
        r9 = null;
        goto L10
    L22:
        com.yy.base.logger.m.d(this.h, "joinTeam() error,can not play!!!", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void R8(@NotNull com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r3) {
        Intrinsics.checkNotNullParameter(r3, "itemInfo");
        ((ChallengePresenter) getPresenter(ChallengePresenter.class)).sf(r3.a(), "");
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void Se(@NotNull com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity.a r8) {
        Intrinsics.checkNotNullParameter(r8, "itemInfo");
        String r0 = r8.z();
        String r1 = r8.a();
        long r2 = r8.c();
        if (u.a.a(Kf(), r0, Wf()) == false) goto L19;
        com.yy.appbase.service.c0 r9 = ServiceManagerProxy.d();
        IGameService r4 = null;
        if (r9 == null) goto L9;
        com.yy.hiyo.game.service.i r10 = (com.yy.hiyo.game.service.i) r9.U(com.yy.hiyo.game.service.i.class);
        if (r10 == null) goto L9;
        com.yy.hiyo.game.base.bean.GameInfo r11 = r10.getGameInfoByGid(r0);
    L10:
        if (r11 == null) goto L23;
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L14;
        r4 = (IGameService) r5.U(IGameService.class);
    L14:
        Intrinsics.e(r4);
        if (r4.ry(r11) == false) goto L17;
        ((ChallengePresenter) getPresenter(ChallengePresenter.class)).Bf(r1, "", r2);
        return;
    L17:
        Df(r0);
        return;
    L23:
        return;
    L9:
        r11 = null;
        goto L10
    L19:
        if (com.yy.base.g.f == false) goto L21;
        ToastUtils.q(Kf(), "gameinfo is invalid", 0);
    L21:
        com.yy.base.logger.m.d(this.h, "requestChallenge error,gameInfo invalid,gameID:" + r8.z(), new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void V8() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        h0 r1 = (h0) r0.U(h0.class);
        if (r1 == null) goto L7;
        r1.sw(UriProvider.m1(e()), "");
    L7:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.j(e(), getChannel().t3().d4(), 2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void Y3(long r10, @NotNull String r12, @NotNull String r13, int r14, int r15) {
        Intrinsics.checkNotNullParameter(r12, "teamId");
        Intrinsics.checkNotNullParameter(r13, "gameId");
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L7;
        com.yy.hiyo.game.base.bean.GameInfo r2 = r1.getGameInfoByGid(r13);
    L8:
        com.yy.hiyo.game.base.bean.GameInfo r7 = r2;
        com.yy.hiyo.game.service.bean.i r8 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
        r8.addExtendValue("extend_channel_id", e());
        r8.addExtendValue("first_ent_type", 13);
        r8.addExtendValue("second_ent_type", 1);
        Zf(r12, r13, r14, new f(r10, this, r13, r15, r7, r8));
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void Yf(@NotNull String r6, @Nullable com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r7) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        int r2 = 0;
        com.yy.base.featurelog.d.b(this.h, "onSelectedGame:" + r6, new Object[0]);
        u r0 = u.a;
        FragmentActivity r1 = Kf();
        if (r7 == null) goto L5;
    L8:
        boolean r4 = true;
    L10:
        if (r0.a(r1, r6, r4) == true) goto L15;
        com.yy.base.logger.m.d(this.h, "onSelectGame: game is invalid!!!! indieGame:" + r7, new Object[0]);
        if (com.yy.base.g.f == false) goto L56;
        ToastUtils.q(Kf(), "游戏信息无效", 0);
        return;
    L56:
        return;
    L15:
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L20;
        com.yy.hiyo.game.service.i r5 = (com.yy.hiyo.game.service.i) r3.U(com.yy.hiyo.game.service.i.class);
        if (r5 == null) goto L20;
        com.yy.hiyo.game.base.bean.GameInfo r8 = r5.getGameInfoByGid(r6);
    L21:
        if (r8 == null) goto L57;
        if (r7 == null) goto L24;
        boolean r9 = true;
    L25:
        if (r7 != null) goto L27;
    L29:
        boolean r10 = false;
    L30:
        if (r9 == false) goto L39;
        if (r10 == false) goto L33;
        Intrinsics.e(r7);
        gg(r7, new g(this, r7));
        return;
    L33:
        GamePlayTabPresenter r11 = (GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class);
        Intrinsics.e(r7);
        r11.Kf(r7);
        if ((ef() instanceof DefaultWindow) == true) goto L36;
        return;
    L36:
        if (Gf() == null) goto L60;
        AbsChannelWindow r12 = ef();
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r12.getPanelLayer().jc(Gf(), true);
        return;
    L60:
        return;
    L39:
        if (r8.getGameMode() == 4) goto L41;
    L47:
        cg(this, r8, 0, 2, null);
    L48:
        int r13 = r8.getGameMode();
        if (r13 == 1) goto L53;
        if (r13 != 4) goto L54;
        r2 = 2;
    L54:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j r14 = com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a;
        String r15 = e();
        int r16 = getChannel().t3().d4();
        String r17 = r8.gid;
        Intrinsics.checkNotNullExpressionValue(r17, "it.gid");
        r14.g(r2, r15, r16, r17);
        return;
    L53:
        r2 = 1;
        goto L54
    L41:
        if (r8.getMultiModeInfo() == null) goto L47;
        if (r8.getMultiModeInfo().getModeList() == null) goto L47;
        if (r8.getMultiModeInfo().getModeList().size() < 2) goto L47;
        MultiModeInfo r18 = r8.getMultiModeInfo();
        Intrinsics.checkNotNullExpressionValue(r18, "it.multiModeInfo");
        hg(r18, new h(this, r8));
        goto L48
    L27:
        if (r7.c() != true) goto L29;
        r10 = true;
        goto L30
    L24:
        r9 = false;
        goto L25
    L57:
        return;
    L20:
        r8 = null;
        goto L21
    L5:
        if (Wf() == true) goto L8;
        r4 = false;
        goto L10
    }

    public final void Zf(@NotNull String r14, @NotNull String r15, int r16, @Nullable com.yy.appbase.callback.b<QuitTeamRes> r17) {
        Intrinsics.checkNotNullParameter(r14, "teamId");
        Intrinsics.checkNotNullParameter(r15, "gameId");
        t.a.f(com.yy.appbase.account.b.n(), r14, e(), new i(this, r14, r15, r17, r16));
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L7;
        com.yy.hiyo.game.base.bean.GameInfo r2 = r1.getGameInfoByGid(r15);
    L8:
        if (r2 == null) goto L15;
        int r3 = 1;
        if (r2.getGameMode() == 1) goto L13;
        r3 = 2;
    L13:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.i(r3, e(), getChannel().t3().d4(), r15);
        return;
    L15:
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void dg(@Nullable Function0<Unit> r1) {
        this.p = r1;
    }

    public final void eg(@Nullable Runnable r1) {
        this.q = r1;
    }

    public final void fg() {
        Ff();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(Hf());
        if ((ef() instanceof DefaultWindow) == true) goto L5;
    L7:
        Of().clear();
        return;
    L5:
        if (Gf() == null) goto L7;
        AbsChannelWindow r0 = ef();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r0.getPanelLayer().jc(Gf(), true);
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    @Nullable
    public String p3() {
        return e();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a
    public void qc() {
        if (((BottomPresenter) getPresenter(BottomPresenter.class)).vh() == false) goto L6;
        ToastUtils.l(Kf(), R.string.tips_guest_start_pk_game);
        return;
    L6:
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Lf(new p(this));
        ViewGroup r1 = (ViewGroup) ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().findViewById(R.id.partyPanelRoot);
        if (r1 == null) goto L9;
        ((GamePlayTabPresenter) getPresenter(GamePlayTabPresenter.class)).Pf(r1, this.l.jA(e()));
    L9:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.c(e(), getChannel().t3().d4(), 2);
        if (Ze().baseInfo.isFamily() == false) goto L13;
        com.yy.hiyo.channel.plugins.family.base.g.a.G(String.valueOf(getChannel().t3().d4()));
        return;
    }
}
