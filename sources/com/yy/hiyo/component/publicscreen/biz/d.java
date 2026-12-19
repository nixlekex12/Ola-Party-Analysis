package com.yy.hiyo.component.publicscreen.biz;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteCancelMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteState;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends k {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.callback.a a;

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a c;

    @Nullable
    private String d;

    @NotNull
    private final b f;

    public static final class a implements com.yy.hiyo.game.service.callback.k {
        final /* synthetic */ OutsideGameInviteMsg a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;

        a(OutsideGameInviteMsg r1, String r2, d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void a(@Nullable String r1, @Nullable String r2, boolean r3, int r4) {
            m.l("GameInviteMsgController", "clickOutGameInvite onTeamGameImInviteAcceptRes gameId: %s", new Object[]{r1});
            l r5 = new l(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
            r5.setGameInfo(this.a.getGameInfo());
            r5.x(this.a.getTemplate());
            r5.A(this.a.getInviteId());
            r5.w(this.a.getFrom());
            r5.addExtendValue("extend_channel_id", this.b);
            ((com.yy.hiyo.game.service.f) this.c.getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(this.a.getGameInfo(), r5);
            ((com.yy.hiyo.game.service.j) this.c.getServiceManager().U(com.yy.hiyo.game.service.j.class)).Ya().OJ(this.a.getInviteId(), this.b);
            d r6 = this.c;
            String r7 = this.a.getGid();
            Intrinsics.checkNotNullExpressionValue(r7, "msg.gid");
            d.zO(r6, "1", r7, this.b);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void b(@Nullable String r1, long r2) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void c(long r1, @Nullable String r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void d(@Nullable String r4, @NotNull String r5, boolean r6, long r7) {
            Intrinsics.checkNotNullParameter(r5, "teamId");
            com.yy.hiyo.channel.utils.a.a.add(r5);
            m.l("GameInviteMsgController", "clickOutGameInvite onTeamGameImInviteAcceptFailRes id: %s code: %s teamId; %s", new Object[]{r4, Long.valueOf(r7), r5});
            GameInfo r8 = ((com.yy.hiyo.game.service.i) this.c.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4);
            if (r8 != null) goto L5;
            return;
        L5:
            this.a.setUseful(false);
            this.a.setErrorCode(r7);
            TeamInviteResCodeHelper.handleResCode(r7, d.wO(this.c), r8);
            d r9 = this.c;
            String r10 = String.valueOf(r7);
            String r11 = this.a.getGid();
            Intrinsics.checkNotNullExpressionValue(r11, "msg.gid");
            d.zO(r9, r10, r11, this.b);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void e(@Nullable String r1, @Nullable String r2, int r3, boolean r4) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void f(@Nullable String r1, @Nullable String r2, int r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void g(long r1) {
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d
        public void a(@Nullable IMPKAcceptResBean r10) {
            if (r10 != null) goto L6;
            m.d("GameInviteMsgController", "onAcceptSuccess imGameResBean null!!!", new Object[0]);
            return;
        L6:
            m.l("GameInviteMsgController", "onAcceptSuccess gameId:%s, pkId:%s, targetUId:%d", new Object[]{r10.getGameId(), r10.getPkId(), Long.valueOf(r10.getInviteUid())});
            GameInfo r0 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r10.getGameId());
            com.yy.hiyo.game.service.bean.pkgame.a r1 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
            r1.setGameUrl(r10.getResource().getUrl());
            r1.setGameInfo(r0);
            r1.setPlayerSessionId(r10.getResource().getRoomid());
            r1.updateUserInfo(com.yy.appbase.account.b.n(), ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()));
            long r4 = r10.getInviteUid();
            com.yy.appbase.kvomodule.d r2 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
            Intrinsics.e(r2);
            r1.updateUserInfo(r4, ((com.yy.appbase.kvomodule.module.c) r2).p(r10.getInviteUid(), null));
            r1.addExtendValue("extend_channel_id", d.xO(this.a).e());
            r1.addExtendValue("KEY_CHANNEL_INVITE_TOKEN", d.xO(this.a).v().pwdToken);
            ((com.yy.hiyo.game.service.f) this.a.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r0, r1);
            this.a.JO(1);
            d.uO(this.a, r10.getPkId());
            d r11 = this.a;
            d.uO(r11, d.yO(r11));
            d.AO(this.a, null);
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d
        public void b(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "pkID");
            m.l("GameInviteMsgController", "onAcceptFail code:%d, pkid:%s", new Object[]{Long.valueOf(r2), r4});
            d.uO(this.a, r4);
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d
        public void c(@Nullable IMGamePkAcceptNotifyBean r10) {
            if (r10 != null) goto L6;
            m.d("GameInviteMsgController", "onAcceptNotify imGamePkAcceptNotifyBean null!!!", new Object[0]);
            return;
        L6:
            m.l("GameInviteMsgController", "onAcceptNotify gameId:%s, pkId:%s, targetUId:%d", new Object[]{r10.getGameId(), r10.getPkId(), Long.valueOf(r10.getAcceptUid())});
            GameInfo r0 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r10.getGameId());
            com.yy.hiyo.game.service.bean.pkgame.a r1 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_HAGO_GROUP);
            r1.setGameUrl(r10.getResource().getUrl());
            r1.setGameInfo(r0);
            r1.setPlayerSessionId(r10.getResource().getRoomid());
            r1.updateUserInfo(com.yy.appbase.account.b.n(), ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()));
            long r4 = r10.getAcceptUid();
            com.yy.appbase.kvomodule.d r2 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
            Intrinsics.e(r2);
            r1.updateUserInfo(r4, ((com.yy.appbase.kvomodule.module.c) r2).p(r10.getAcceptUid(), null));
            r1.addExtendValue("extend_channel_id", d.xO(this.a).e());
            r1.addExtendValue("KEY_CHANNEL_INVITE_TOKEN", d.xO(this.a).v().pwdToken);
            ((com.yy.hiyo.game.service.f) this.a.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r0, r1);
            this.a.JO(2);
            d.uO(this.a, r10.getPkId());
            d r11 = this.a;
            d.uO(r11, d.yO(r11));
            d.AO(this.a, null);
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d
        public void d(long r2) {
            m.d("GameInviteMsgController", "onSendInviteFail code:%d", new Object[]{Long.valueOf(r2)});
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d
        public void e(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "pkId");
            m.l("GameInviteMsgController", "onInviteTimeOutNotify pkid:%s", new Object[]{r4});
            d.uO(this.a, r4);
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a.d
        public void f(@Nullable IMGameResBean r7) {
            boolean r2 = false;
            if (r7 != null) goto L6;
            m.d("GameInviteMsgController", "onSendInviteSuccess but imGameResBean null!!!", new Object[0]);
            return;
        L6:
            d.AO(this.a, r7.getPkId());
            m.l("GameInviteMsgController", "send invite success, pkid:%s", new Object[]{d.yO(this.a)});
            GameInfo r1 = ((com.yy.hiyo.game.service.i) this.a.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.getGameId());
            if (r1 == null) goto L11;
            r2 = ((IGameService) this.a.getServiceManager().U(IGameService.class)).ry(r1);
            if (r2 == true) goto L11;
            ((IGameService) this.a.getServiceManager().U(IGameService.class)).Jk(r1);
        L11:
            if (r2 == false) goto L13;
            int r0 = 3;
        L14:
            String r3 = d.xO(this.a).e();
            String r8 = r7.getPkId();
            Intrinsics.e(r1);
            GameInviteMsg r9 = com.yy.hiyo.component.publicscreen.j.y(r0, r3, r8, r1, d.xO(this.a).t3().d4());
            com.yy.hiyo.component.publicscreen.callback.a r4 = d.vO(this.a);
            Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.MessageBody.MSG);
            r4.a(r9, true);
            return;
        L13:
            r0 = 2;
            goto L14
        }
    }

    public d(@Nullable com.yy.framework.core.m r2, @NotNull com.yy.hiyo.component.publicscreen.callback.a r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r3, "mCallback");
        Intrinsics.checkNotNullParameter(r4, "mGroup");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = new com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a(getEnvironment());
        this.f = new b(this);
    }

    public static final /* synthetic */ void AO(d r0, String r1) {
        r0.d = r1;
    }

    private final void BO(final String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        this.a.I0(new c(r3));
    }

    private static final boolean CO(String r0, BaseImMsg r1, int r2) {
        if ((r1 instanceof GameInviteMsg) == false) goto L8;
        GameInviteMsg r3 = (GameInviteMsg) r1;
        if (Intrinsics.c(r0, r3.getPkId()) == false) goto L10;
        r3.getGameInviteState().setState(4);
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    private final void IO(String r5, String r6, String r7) {
        c0 r0 = getServiceManager();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L11;
        j r2 = r1.tm(r7);
        if (r2 == null) goto L11;
        d1 r3 = r2.t3();
        if (r3 == null) goto L11;
        Integer r4 = Integer.valueOf(r3.H1(com.yy.appbase.account.b.n()));
    L12:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_invite_card_click").p("room_id", r7).p("gid", "base").p("user_role", String.valueOf(r4)).p("game_id", r6).p("join_game_status", r5));
        return;
    L11:
        r4 = null;
        goto L12
    }

    public static /* synthetic */ boolean tO(String r0, BaseImMsg r1, int r2) {
        return CO(r0, r1, r2);
    }

    public static final /* synthetic */ void uO(d r0, String r1) {
        r0.BO(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.callback.a vO(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ Context wO(d r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ j xO(d r0) {
        return r0.b;
    }

    public static final /* synthetic */ String yO(d r0) {
        return r0.d;
    }

    public static final /* synthetic */ void zO(d r0, String r1, String r2, String r3) {
        r0.IO(r1, r2, r3);
    }

    public final void DO() {
        BO(this.d);
    }

    public final void EO() {
        this.c.BO();
    }

    public final void FO(@NotNull GameInviteMsg r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
        GameInviteState r1 = r12.getGameInviteState();
        int r2 = r1.getState();
        m.l("GameInviteMsgController", "click invite game,state:%d, cid:%s, pkId:%s, from:%d", new Object[]{Integer.valueOf(r2), r1.getGameId(), r12.getPkId(), Long.valueOf(r12.getFrom())});
        if (r2 == 1) goto L13;
        if (r2 == 3) goto L12;
        if (r2 == 4) goto L8;
        return;
    L8:
        if (r12.getGameInviteState().getCancelType() != 2) goto L10;
        Context r13 = this.mContext;
        int r0 = R.string.tips_group_game_invite_has_used;
    L11:
        ToastUtils.m(r13, r0, 0);
        return;
    L10:
        r13 = this.mContext;
        r0 = R.string.tips_group_game_invite_invalid;
        goto L11
    L12:
        JO(1);
        r1.setState(4);
        return;
    L13:
        String r3 = r12.getGameInviteState().getGameId();
        GameInfo r4 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3);
        if (r4 != null) goto L17;
        r1.setState(4);
        m.d("GameInviteMsgController", "gameInfoByGid null, can not enter!!!", new Object[0]);
        return;
    L17:
        boolean r5 = ((IGameService) getServiceManager().U(IGameService.class)).ry(r4);
        m.l("GameInviteMsgController", "COUNT_DOWN game valid:%b", new Object[]{Boolean.valueOf(r5)});
        if (r5 == false) goto L20;
        this.c.tO(r12.getPkId(), r3);
        return;
    L20:
        r1.setState(2);
        r1.setPendingState(1);
        ((IGameService) getServiceManager().U(IGameService.class)).Wf(r4, GameDownloadInfo.DownloadType.no_pause);
    }

    public final void GO(@NotNull OutsideGameInviteMsg r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.Notification.CHANNEL_ID);
        if (r12.isUseful() == true) goto L13;
        if (r12.getErrorCode() > 0) goto L7;
    L10:
        ToastUtils.m(this.mContext, R.string.tips_group_game_invite_invalid, 0);
        return;
    L7:
        if (r12.getGameInfo() == null) goto L10;
        TeamInviteResCodeHelper.handleResCode(r12.getErrorCode(), this.mContext, r12.getGameInfo());
        return;
    L13:
        if (r12.getGameInfo() != null) goto L16;
        m.d("GameInviteMsgController", "clickOutGameInvite gameInfoByGid null, can not enter gid: %s", new Object[]{r12.getGid()});
        return;
    L16:
        boolean r1 = ((IGameService) getServiceManager().U(IGameService.class)).ry(r12.getGameInfo());
        m.l("GameInviteMsgController", "clickOutGameInvite gameId: %s, inviteId: %s  gameValid: %s", new Object[]{r12.getGid(), r12.getInviteId(), Boolean.valueOf(r1)});
        if (r1 == true) goto L20;
        ((IGameService) getServiceManager().U(IGameService.class)).Wf(r12.getGameInfo(), GameDownloadInfo.DownloadType.no_pause);
        return;
    L20:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L25;
        g0 r2 = (g0) r0.U(g0.class);
        if (r2 == null) goto L25;
        UserInfoKS r3 = r2.u3(com.yy.appbase.account.b.n());
    L26:
        if (r3 != null) goto L30;
        m.l("GameInviteMsgController", "clickOutGameInvite userInfo is null", new Object[0]);
        return;
    L30:
        if (IMPKAcceptReqBean.checkBean(IMPKAcceptReqBean.newBuilder().pk_id(r12.getInviteId()).accept(true).isGoldGame(r12.getGameInfo().isGoldMode()).my_sex(r3.sex).my_nick(r3.nick).my_pic_url(r3.avatar).gameVersion(r12.getGameInfo().getModulerVer()).build()) == true) goto L33;
        m.l("GameInviteMsgController", "clickOutGameInvite checkBean failed", new Object[0]);
        return;
    L33:
        com.yy.hiyo.game.service.j r4 = (com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class);
        if (r4 != null) goto L38;
        m.l("GameInviteMsgController", "clickOutGameInvite gameInviteService is null", new Object[0]);
        return;
    L38:
        if (r12.getGameInfo().getGameMode() != 4) goto L41;
        r4.I0().y6(r12.getGid(), r12.getTemplate(), r12.getInviteId(), true, r12.getFrom(), new a(r12, r13, this));
        return;
    L41:
        return;
    L25:
        r3 = null;
        goto L26
    }

    public final void HO(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        if (p1.G(this.d) == false) goto L5;
        m.l("GameInviteMsgController", "cancel last pkid:%s", new Object[]{this.d});
        JO(1);
        String r0 = this.d;
        Intrinsics.e(r0);
        BO(r0);
        this.d = null;
    L6:
        j r1 = this.b;
        if (r1 != null) goto L9;
        return;
    L9:
        RoomTrack.INSTANCE.changeGameClick(r1.e(), r6, "");
        this.c.JO(r6, this.b.e());
        return;
    L5:
        m.l("GameInviteMsgController", "cancel last pkid:", new Object[0]);
        goto L6
    }

    public final void JO(int r4) {
        this.c.BO();
        if (p1.G(this.d) == false) goto L6;
        GameInviteCancelMsg r5 = com.yy.hiyo.component.publicscreen.j.x(this.b.e(), this.b.t3().d4(), this.d, r4);
        com.yy.hiyo.component.publicscreen.callback.a r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r5, "cancelMsg");
        r0.a(r5, false);
        return;
    }

    public final void KO() {
        this.c.IO(this.f);
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        super.destroy();
        JO(1);
        this.c.MO(this.f);
    }
}
