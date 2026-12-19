package com.yy.im.module.room.refactor.game;

import com.live.party.R;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.base.teamgame.TeamModeHelper;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.im.r;
import com.yy.im.chatim.IMContext;
import java.util.List;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements com.yy.hiyo.game.service.callback.k {

    @NotNull
    public static final a e = null;

    @NotNull
    private final IMContext a;
    private final long b;

    @NotNull
    private final com.yy.im.module.room.refactor.callback.a c;

    @NotNull
    private final com.yy.hiyo.game.service.callback.k d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ k c;
        final /* synthetic */ GameInfo d;
        final /* synthetic */ int e;

        b(boolean r1, String r2, k r3, GameInfo r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            if (r5.size() >= 1) goto L6;
            return;
        L6:
            if (this.a == false) goto L49;
            c0 r6 = ServiceManagerProxy.d();
            if (r6 == null) goto L50;
            g0 r7 = (g0) r6.U(g0.class);
            if (r7 != null) goto L12;
            return;
        L12:
            if (r7.u3(com.yy.appbase.account.b.n()) == null) goto L52;
            c0 r8 = ServiceManagerProxy.d();
            boolean r2 = false;
            if (r8 == null) goto L20;
            com.yy.hiyo.game.service.j r9 = (com.yy.hiyo.game.service.j) r8.U(com.yy.hiyo.game.service.j.class);
            if (r9 == null) goto L20;
            if (r9.Ei(this.b) != true) goto L20;
            r2 = true;
        L20:
            if (r2 == false) goto L43;
            k.j(this.c).rd(true);
            if (com.yy.base.logger.m.o() == false) goto L24;
        L26:
            k.j(this.c).Za(this.d, this.b);
            com.yy.hiyo.game.service.bean.l r10 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_IM);
            r10.setGameInfo(this.d);
            r10.x(this.e);
            r10.A(this.b);
            r10.w(com.yy.appbase.account.b.n());
            r10.addExtendValue("coins_game_from_invite", Boolean.TRUE);
            c0 r1 = ServiceManagerProxy.d();
            if (r1 == null) goto L31;
            com.yy.hiyo.game.service.f r3 = (com.yy.hiyo.game.service.f) r1.U(com.yy.hiyo.game.service.f.class);
            if (r3 == null) goto L31;
            r3.jf(this.d, r10);
        L31:
            c0 r11 = ServiceManagerProxy.d();
            if (r11 == null) goto L38;
            com.yy.hiyo.game.service.j r12 = (com.yy.hiyo.game.service.j) r11.U(com.yy.hiyo.game.service.j.class);
            if (r12 == null) goto L38;
            s r13 = r12.I0();
            if (r13 == null) goto L38;
            r13.Rr(k.k(this.c));
        L38:
            c0 r14 = ServiceManagerProxy.d();
            if (r14 == null) goto L43;
            com.yy.hiyo.game.service.j r15 = (com.yy.hiyo.game.service.j) r14.U(com.yy.hiyo.game.service.j.class);
            if (r15 == null) goto L43;
            r15.KD(this.b);
            goto L43
        L24:
            if (com.yy.base.logger.m.o() == true) goto L26;
            com.yy.base.logger.m.o();
        L43:
            c0 r16 = ServiceManagerProxy.d();
            if (r16 == null) goto L53;
            com.yy.hiyo.game.service.j r17 = (com.yy.hiyo.game.service.j) r16.U(com.yy.hiyo.game.service.j.class);
            if (r17 == null) goto L54;
            r17.KD(this.b);
            return;
        L54:
            return;
        L53:
            return;
        L52:
            return;
        L50:
            return;
        }
    }

    static {
        e = new a(null);
    }

    public k(@NotNull IMContext r2, long r3, @NotNull com.yy.im.module.room.refactor.callback.a r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = this;
    }

    public static /* synthetic */ void h(k r0) {
        l(r0);
    }

    public static /* synthetic */ void i(GameMessageModel r0) {
        m(r0);
    }

    public static final /* synthetic */ com.yy.im.module.room.refactor.callback.a j(k r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.callback.k k(k r0) {
        return r0.d;
    }

    private static final void l(k r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ToastUtils.q(r2.a.getContext(), x0.k(R.string.game_invalid), 20);
    }

    private static final void m(GameMessageModel r2) {
        Intrinsics.checkNotNullParameter(r2, "$model");
        com.yy.hiyo.im.base.m r3 = com.yy.hiyo.im.n.a.A(r2);
        if (r3 == null) goto L12;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        r r1 = (r) r0.U(r.class);
        if (r1 == null) goto L14;
        com.yy.hiyo.im.l r4 = r1.wx();
        if (r4 == null) goto L15;
        r4.a(r3, null);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void a(@Nullable String r6, @Nullable String r7, boolean r8, int r9) {
        com.yy.base.logger.m.l("IMTeamGameListener", "onTeamGameImInviteAcceptRes gameId=%s, teamId=%s", new Object[]{r6, r7});
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L38;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r1.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L39;
        GameInfo r3 = r2.getGameInfoByGid(r6);
        if (r3 == null) goto L41;
        final GameMessageModel r4 = new GameMessageModel();
        if (r8 == false) goto L36;
        c0 r10 = ServiceManagerProxy.d();
        UserInfoKS r11 = null;
        if (r10 == null) goto L14;
        g0 r12 = (g0) r10.U(g0.class);
    L15:
        if (r12 == null) goto L17;
        UserInfoKS r0 = r12.u3(com.yy.appbase.account.b.n());
    L18:
        if (r12 == null) goto L20;
        r11 = r12.u3(this.b);
    L20:
        if (r0 == null) goto L22;
        if (r11 == null) goto L22;
    L23:
        this.c.rd(true);
        this.c.Za(r3, r7);
        com.yy.hiyo.game.service.bean.l r13 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_IM);
        r13.setGameInfo(r3);
        r13.A(r7);
        r13.x(r9);
        r13.w(this.b);
        r13.addExtendValue("coins_game_from_invite", Boolean.TRUE);
        c0 r14 = ServiceManagerProxy.d();
        if (r14 == null) goto L28;
        com.yy.hiyo.game.service.f r15 = (com.yy.hiyo.game.service.f) r14.U(com.yy.hiyo.game.service.f.class);
        if (r15 == null) goto L28;
        r15.jf(r3, r13);
    L28:
        c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L35;
        com.yy.hiyo.game.service.j r17 = (com.yy.hiyo.game.service.j) r16.U(com.yy.hiyo.game.service.j.class);
        if (r17 == null) goto L35;
        s r18 = r17.I0();
        if (r18 == null) goto L35;
        r18.Rr(this);
    L35:
        this.c.Aa();
        return;
    L22:
        u.W(new i(this));
        goto L23
    L17:
        r0 = null;
        goto L18
    L14:
        r12 = null;
        goto L15
    L36:
        r4.setPkId(r7);
        r4.setType(2);
        r4.setToUserId(this.b);
        r4.setGameId(r6);
        r4.setGameName(r3.getGname());
        Integer r19 = Integer.valueOf(r3.getModulerVer());
        Intrinsics.checkNotNullExpressionValue(r19, "valueOf(gameInfo.modulerVer)");
        r4.setGameVersion(r19.intValue());
        u.q(new j(r4));
        return;
    L41:
        return;
    L39:
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void b(@Nullable String r3, long r4) {
        com.yy.base.logger.m.l("IMTeamGameListener", "onTeamGameImCancelSuccessRes teamId=%s, targetUid=%d", new Object[]{r3, Long.valueOf(r4)});
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void c(long r7, @Nullable String r9) {
        com.yy.base.logger.m.l("IMTeamGameListener", "onTeamGameImInviteFailRes gameId=%s, code=%d", new Object[]{r9, Long.valueOf(r7)});
        if (r7 != 1011) goto L7;
        this.a.y().Cf(r9);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
        z.i().l(y.a(GameNotificationDef.GAME_FULL));
        return;
    L7:
        if (r7 != 1010) goto L11;
        this.a.y().Cf(r9);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
        z.i().l(y.a(GameNotificationDef.GAME_MAINTAINING));
        return;
    L11:
        if (r7 != 1001) goto L14;
        this.a.y().Cf(r9);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.nogame_matchfail_tip), 1);
        z.i().l(y.a(GameNotificationDef.GAME_MATCH_NOT_HAVE));
        return;
    L14:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L19;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L19;
        GameInfo r2 = r1.getGameInfoByGid(r9);
    L20:
        if (r2 == null) goto L22;
        TeamInviteResCodeHelper.handleResCode(r7, this.a.getContext(), r2);
    L23:
        this.a.y().Cf(r9);
        return;
    L22:
        com.yy.base.logger.m.l("IMTeamGameListener", "gameInfo == null gameId=%s", new Object[]{r9});
    L19:
        r2 = null;
        goto L20
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void d(@Nullable String r3, @Nullable String r4, boolean r5, long r6) {
        com.yy.base.logger.m.l("IMTeamGameListener", "onTeamGameImInviteAcceptFailRes gameId=%s, code=%d", new Object[]{r3, Long.valueOf(r6)});
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L10;
        com.yy.hiyo.game.service.i r8 = (com.yy.hiyo.game.service.i) r7.U(com.yy.hiyo.game.service.i.class);
        if (r8 == null) goto L11;
        GameInfo r9 = r8.getGameInfoByGid(r3);
        if (r9 == null) goto L12;
        this.c.Za(r9, r4);
        TeamInviteResCodeHelper.handleResCode(r6, this.a.getContext(), r9);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void e(@Nullable String r11, @Nullable String r12, int r13, boolean r14) {
        com.yy.base.logger.m.l("IMTeamGameListener", "mIMTeamGameListener onTeamGameImAcceptNotify teamId=%s, gameId=%s", new Object[]{r12, r11});
        if (p1.E(r12) == false) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        g0 r1 = (g0) r0.U(g0.class);
    L9:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L18;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L19;
        GameInfo r6 = r3.getGameInfoByGid(r11);
        if (r6 == null) goto L20;
        if (r1 == null) goto L21;
        r1.EB(this.b, new b(r14, r12, this, r6, r13));
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void f(@Nullable String r19, @Nullable String r20, int r21) {
        com.yy.base.logger.m.l("IMTeamGameListener", "onTeamGameImInviteSuccessRes gameId=%s, teamId", new Object[]{r19, r20});
        if (p1.E(r20) == false) goto L5;
        return;
    L5:
        this.c.dd(r20, r19);
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L20;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L21;
        GameInfo r7 = r3.getGameInfoByGid(r19);
        if (r7 == null) goto L22;
        this.c.Vc(r7, r20, TeamModeHelper.getModeInfoById(r7, r21), -1, j0.h());
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L18;
        com.yy.hiyo.game.service.j r4 = (com.yy.hiyo.game.service.j) r1.U(com.yy.hiyo.game.service.j.class);
        if (r4 == null) goto L18;
        r4.ZF(r7, com.yy.appbase.account.b.n(), this.b, r20, 1, System.currentTimeMillis(), r21, false);
    L18:
        com.yy.base.logger.m.l("IMTeamGameListener", "mIMTeamGameListener onTeamGameImInviteRes teamId=%s", new Object[]{r20});
        return;
    L22:
        return;
    L21:
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.k
    public void g(long r2) {
        com.yy.base.logger.m.l("IMTeamGameListener", "onTeamGameImCancelFailRes code=%d", new Object[]{Long.valueOf(r2)});
    }
}
