package com.yy.game.gamemodule.teamgame.teammatch.module;

import android.content.Context;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.util.v;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.game.gamemodule.teamgame.modecenter.model.ModeCenterAction;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s;
import com.yy.game.gamemodule.teamgame.teammatch.services.k;
import com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.base.teamgame.utils.GameModeSP;
import com.yy.hiyo.game.framework.bean.GamePlayCountBean;
import com.yy.hiyo.game.framework.bean.MultiModePlayBean;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.l;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.game.gamemodule.teamgame.teammatch.module.d implements com.yy.game.gamemodule.teamgame.teammatch.services.e {
    int O;
    private boolean P;
    private ModeCenterAction Q;

    class a implements r {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r
        public void a(String r2, String r3, long r4) {
            this.a.CP(r2, r3, r4);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r
        public void b(String r7, int r8, String r9, String r10) {
            c r0 = this.a;
            r0.DP(r7, r8, r9, r10, r0.p);
        }
    }

    class b implements j {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j
        public void a(TeamInfo r3) {
            GameInfo r0 = ((i) this.a.getServiceManager().U(i.class)).getGameInfoByGid(r3.getGameId());
            this.a.AP(r3, r0);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j
        public void b(String r9, String r10, long r11, long r13, int r15) {
            this.a.zP(r9, r10, r11, r13, r15);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.c$c, reason: collision with other inner class name */
    class C0939c implements s {
        final /* synthetic */ c a;

        C0939c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s
        public void a(String r3, long r4) {
            this.a.WO();
            if (p1.k(r3, this.a.c) == true) goto L5;
            return;
        L5:
            if (r4 != 2012) goto L9;
            m.d("teamGame", "组队改变失败，不支持", new Object[0]);
            this.a.gQ();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s
        public void b(String r1) {
            this.a.WO();
        }
    }

    class d implements com.yy.game.gamemodule.teamgame.teammatch.services.d {
        final /* synthetic */ int a;
        final /* synthetic */ c b;

        d(c r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.d
        public void a(String r3) {
            this.b.FP(r3, this.a);
            c.ZP(this.b);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.d
        public void b(long r2) {
            this.b.EP(r2);
        }
    }

    class e implements com.yy.game.gamemodule.teamgame.teammatch.ui.popview.c.b {
        final /* synthetic */ GameModeInfo a;
        final /* synthetic */ c b;

        e(c r1, GameModeInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.popview.c.b
        public void a(GameModeInfo r5) {
            if (r5 != null) goto L5;
            return;
        L5:
            if (this.b.b != null) goto L7;
            return;
        L7:
            GameModeInfo r0 = this.a;
            if (r0 == null) goto L13;
            if (r0.getId() != r5.getId()) goto L13;
            return;
        L13:
            if (r5.getStatus() != 1) goto L17;
            h.c(x0.k(R.string.game_maintening), 0);
            return;
        L17:
            if (r5.getStatus() != 2) goto L21;
            h.c(x0.k(R.string.tips_game_full), 0);
            return;
        L21:
            if (v.c("switch_mode_limit_key", 3000) == true) goto L25;
            ToastUtils.q(c.aQ(this.b), x0.k(R.string.short_tips_change_mode_too_frequently), 0);
            return;
        L25:
            if (this.b.f.size() <= r5.getPlayerCount()) goto L28;
            h.c(x0.k(R.string.short_tips_switch_mode_too_many_member), 0);
            return;
        L28:
            c r1 = this.b;
            r1.cQ(r1.c, r5);
        }
    }

    class f implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f
        public void a(TeamInfo r5) {
            c r0 = this.a;
            if (r0.b != null) goto L6;
            return;
        L6:
            if (r5 != null) goto L9;
            m.d("MultiModeMatchWindowController", "getPlayingTeamInfo teamino=null", new Object[0]);
            return;
        L9:
            k r1 = r0.a;
            if (r1 != null) goto L12;
            return;
        L12:
            if (r1.a() != null) goto L14;
            return;
        L14:
            if (this.a.a.a().l() != null) goto L16;
            return;
        L16:
            if (r5.getGameId().equals(this.a.a.a().l().getGid()) == true) goto L18;
            this.a.eP(r5);
        L18:
            m.l("MultiModeMatchWindowController", "getPlayingTeamInfo teamino=%s", new Object[]{r5});
            this.a.c = r5.getTeamId();
            if (this.a.O == r5.getTeamTemplate()) goto L21;
            this.a.jQ(r5.getTeamTemplate());
        L21:
            this.a.LP(r5);
            if (g.f == false) goto L32;
            boolean r6 = d1.g("gameautofirstpagerandom", false);
            boolean r2 = d1.g("gameautofirstpage", false);
            boolean r3 = d1.g("gameautoopen", false);
            if (r2 == true) goto L27;
            if (r3 == true) goto L27;
            if (r6 == true) goto L27;
            return;
        L27:
            m.l("qiantao", "retry game", new Object[0]);
            this.a.NO();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f
        public void b(long r6) {
            if (this.a.b != null) goto L5;
            return;
        L5:
            m.l("MultiModeMatchWindowController", "onTeamInfoGetFailed teamino=%d", new Object[]{Long.valueOf(r6)});
            if (r6 != 10000) goto L9;
            ToastUtils.q(c.bQ(this.a), x0.k(R.string.team_info_get_fail), 0);
            this.a.TO(true);
            return;
        }
    }

    public c(com.yy.framework.core.m r1, k r2, com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r3) {
        super(r1, r2, r3);
        this.O = -1;
    }

    static /* synthetic */ void ZP(c r0) {
        r0.hQ();
    }

    static /* synthetic */ Context aQ(c r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context bQ(c r0) {
        return r0.mContext;
    }

    private boolean dQ() {
        if (d1.g("game_mode_select_guide_show", true) == false) goto L8;
        AbsTeamMatchWindow r2 = this.b;
        if (r2 == null) goto L8;
        r2.Yc();
        d1.u("game_mode_select_guide_show", false);
        return true;
    L8:
        return false;
    }

    private void eQ() {
        k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b() == null) goto L24;
        boolean r1 = false;
        if (this.a.b().wp(this.c) != null) goto L11;
        m.d("MultiModeMatchWindowController", "checkModeClickStatus mTeamId = %s mteamInfo = null", new Object[]{this.c});
        return;
    L11:
        int r2 = this.a.b().wp(this.c).getStatus();
        if (r2 == 1) goto L16;
        if (r2 == 4) goto L16;
    L18:
        AbsTeamMatchWindow r3 = this.b;
        if (r3 == null) goto L23;
        r3.setModeClickable(r1);
        return;
    L23:
        return;
    L16:
        if (this.P == false) goto L18;
        r1 = true;
        goto L18
    }

    private synchronized void fQ(GameInfo r8, UserInfoKS r9, int r10) {
        monitor-enter(this);
        if (r8 != null) goto L10;
        m.l("MultiModeMatchWindowController", "createRoom:gameinfo = null", new Object[0]);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        if (r9 != null) goto L14;
        m.l("MultiModeMatchWindowController", "createRoom:userInfo = null", new Object[0]);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L14:
        m.l("MultiModeMatchWindowController", "createRoom:gameinfo = %s,userinfo = %s", new Object[]{r8.toString(), r9.toString()});     // Catch: Throwable -> L8
        k r1 = this.a;     // Catch: Throwable -> L8
        if (r1 != null) goto L17;
    L22:
        m.l("MultiModeMatchWindowController", "createRoom teamRoomService = null", new Object[0]);     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L17:
        if (r1.b() == null) goto L22;
        this.a.b().qF(r8, r10, this.r, r9, new d(this, r10));     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void hQ() {
        ModeCenterAction r0 = this.Q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() != 2) goto L8;
        hP(this.Q.c());
    L16:
        this.Q = null;
        return;
    L8:
        if (this.Q.a() != 1) goto L11;
        iP(this.Q.d());
        goto L16
    L11:
        if (this.Q.a() != 3) goto L14;
        SP(false);
        goto L16
    L14:
        if (this.Q.a() != 4) goto L16;
        mP(this.Q.b());
        goto L16
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    protected void GP() {
        super.GP();
        eQ();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void HP() {
        GameInfo r0 = this.a.a().l();
        if (this.b == null) goto L11;
        if (r0 == null) goto L12;
        GameModeInfo r1 = this.a.a().C2();
        if (r1 == null) goto L9;
        this.g = r1.getPlayerCount();
        this.b.Jc(r0.getGname(), r1.getName(), r1.getPlayerCount());
        XP(this.f);
    L9:
        String r2 = this.a.a().wK(r0.gid);
        boolean r3 = this.a.a().An(r0.gid);
        this.b.Ic(r2, r3, this.a.a().DB());
        return;
    L12:
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void LP(TeamInfo r4) {
        if (r4 != null) goto L5;
        m.l("MultiModeMatchWindowController", "roomDataBinding teamino =null", new Object[0]);
        return;
    L5:
        this.L.d(r4);
        k r0 = this.a;
        if (r0 != null) goto L8;
    L12:
        k r5 = this.a;
        if (r5 != null) goto L15;
        return;
    L15:
        if (r5.d() == null) goto L19;
        TeamGameBarrageController.DefaultBarrages r6 = this.a.d().f();
        com.yy.base.event.kvo.a.h(r6, this, "defaultBarragesChange");
        com.yy.base.event.kvo.a.a(r6, this, "defaultBarragesChange");
        TeamGameBarrageController.BarrageData r7 = this.a.d().c();
        com.yy.base.event.kvo.a.h(r7, this, "reveiveBarrageMsg");
        com.yy.base.event.kvo.a.a(r7, this, "reveiveBarrageMsg");
        return;
    L19:
        return;
    L8:
        if (r0.a() == null) goto L12;
        if (this.a.a().l() == null) goto L12;
        this.L.d(this.a.a().X4(this.a.a().l().gid, r4.getTeamTemplate()));
        goto L12
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void NP(String r2) {
        if (p1.G(r2) == true) goto L5;
    L9:
        this.L.b(GamePlayCountBean.class.getName());
        k r3 = this.a;
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.d() == null) goto L16;
        com.yy.base.event.kvo.a.h(this.a.d().f(), this, "defaultBarragesChange");
        com.yy.base.event.kvo.a.h(this.a.d().c(), this, "reveiveBarrageMsg");
        return;
    L16:
        return;
    L5:
        if (this.a.b() == null) goto L9;
        if (this.a.b().wp(r2) == null) goto L9;
        this.L.b(TeamInfo.class.getName());
        goto L9
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    protected void RO() {
        if (SO() == true) goto L6;
        dQ();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void SP(boolean r8) {
        if (sP() == true) goto L5;
        return;
    L5:
        GameInfo r3 = this.a.a().l();
        if (r3 != null) goto L8;
        return;
    L8:
        this.a.b().mo709if(this.c, r3, this.O, r8, this.r);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d, com.yy.game.gamemodule.teamgame.teammatch.module.b
    public void TD() {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.Cc();
    L5:
        k r1 = this.a;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.b() != null) goto L10;
        return;
    L10:
        if (this.a.b().wp(this.c) != null) goto L13;
        return;
    L13:
        if (this.P == true) goto L15;
        return;
    L15:
        int r2 = this.a.b().wp(this.c).getStatus();
        if (r2 != 1) goto L18;
    L20:
        GameInfo r3 = this.a.a().l();
        if (r3 != null) goto L23;
        return;
    L23:
        MultiModeInfo r4 = r3.getMultiModeInfo();
        if (r4 != null) goto L26;
        return;
    L26:
        GameModeInfo r5 = this.a.a().C2();
        com.yy.game.gamemodule.teamgame.teammatch.ui.popview.c r6 = new com.yy.game.gamemodule.teamgame.teammatch.ui.popview.c(this.mContext);
        r6.h(r4.getModeList(), this.f.size());
        r6.i(new e(this, r5));
        r6.f(this.b);
        return;
    L18:
        if (r2 == 4) goto L20;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void WP() {
        if (this.a.a() != null) goto L5;
        return;
    L5:
        if (this.a.a().l() == null) goto L9;
        this.a.a().To(this.a.a().l().gid, this.O);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d, com.yy.game.gamemodule.teamgame.teammatch.module.b
    public String Yq() {
        return "";
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.e
    public void bi(TeamInfo r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (this.O == r4.getTeamTemplate()) goto L11;
        jQ(r4.getTeamTemplate());
        GameModeInfo r5 = this.a.a().C2();
        if (this.P == true) goto L12;
        if (r5 == null) goto L13;
        h.e(x0.l(R.string.short_tips_mode_changed, new Object[]{r5.getName()}), 0);
        return;
    L13:
        return;
    L12:
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void cP() {
        m.l("MultiModeMatchWindowController", "getPlayingTeamInfo", new Object[0]);
        k r1 = this.a;
        if (r1 != null) goto L5;
    L9:
        m.l("MultiModeMatchWindowController", "获取游戏房间信息null", new Object[0]);
        return;
    L5:
        if (r1.b() == null) goto L9;
        this.a.b().gI(new f(this));
    }

    public void cQ(String r3, GameModeInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        k r0 = this.a;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.b() == null) goto L11;
        QP();
        this.a.b().xj(r3, r4.getId(), new C0939c(this));
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    @KvoMethodAnnotation(name = "mDefBarrages", sourceClass = TeamGameBarrageController.DefaultBarrages.class, thread = 1)
    public void defaultBarragesChange(com.yy.base.event.kvo.b r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        List<String> r5 = (List) r4.o();
        m.l("MultiModeMatchWindowController", "update default barrages : %s", new Object[]{r5});
        if (r5 == null) goto L9;
        this.b.setDefaultBarrages(r5);
        return;
    }

    public void gQ() {
        h.c(x0.k(R.string.short_tips_mode_not_support), 0);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    @KvoMethodAnnotation(name = "captainUid", sourceClass = TeamInfo.class, thread = 1)
    void homeOwnerChange(com.yy.base.event.kvo.b r7) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r7.o() != null) goto L9;
        return;
    L9:
        if (((Long) r7.o()).longValue() != com.yy.appbase.account.b.n()) goto L11;
        boolean r0 = true;
    L12:
        m.l("MultiModeMatchWindowController", "home owner changed %b", new Object[]{Boolean.valueOf(r0)});
        AbsTeamMatchWindow r8 = this.b;
        if (r8 == null) goto L15;
        r8.setHomeOwner(r0);
    L15:
        this.P = r0;
        eQ();
        return;
    L11:
        r0 = false;
        goto L12
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    protected void iP(int r8) {
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.Bc();
    L5:
        k r1 = this.a;
        if (r1 != null) goto L8;
    L10:
        com.yy.yylite.commonbase.hiido.a r2 = TP("share");
        int r3 = 0;
        if (r8 != 1) goto L13;
        r2.p("channel_id", "Facebook");
        r3 = 1;
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        if (this.a.a() != null) goto L26;
        return;
    L26:
        if (this.a.a().l() != null) goto L28;
        return;
    L28:
        if (this.a.a().l().getGid() == null) goto L33;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "8").p("share_channel", String.valueOf(r3)).p("gid", this.a.a().l().getGid()));
        return;
    L33:
        return;
    L13:
        if (r8 != 2) goto L16;
        r2.p("channel_id", "Line");
        r3 = 2;
        goto L23
    L16:
        if (r8 != 4) goto L18;
        r2.p("channel_id", "Messenger");
        r3 = 7;
        goto L23
    L18:
        if (r8 != 3) goto L21;
        r2.p("channel_id", "Whatsapp");
        r3 = 3;
        goto L23
    L21:
        if (r8 != 5) goto L23;
        r3 = 6;
        goto L23
    L8:
        if (r1.c() == null) goto L10;
        this.a.c().k(this.mContext, r8, this.a.a().l(), this.c, this.O);
        goto L10
    }

    public void iQ(String r10, long r11, int r13) {
        k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() != null) goto L7;
        return;
    L7:
        if (this.a.a().l() != null) goto L9;
        return;
    L9:
        if (this.a.b() == null) goto L16;
        GameInfo r2 = this.a.a().l();
        this.a.b().sa(r2, r13, r10, this.d, r11, new b(this));
        return;
    }

    synchronized void jQ(int r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (sP() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        dP().a().Sd(r3);     // Catch: Throwable -> L14
        dP().c().c(dP().a().D5());     // Catch: Throwable -> L14
        this.O = r3;     // Catch: Throwable -> L14
        HP();     // Catch: Throwable -> L14
        k r0 = this.a;     // Catch: Throwable -> L14
        if (r0 != null) goto L10;
    L12:
        monitor-exit(this);
        return;
    L10:
        if (r0.a().l() == null) goto L12;
        GameModeSP.setGameSelectedMode(this.a.a().l().gid, r3);     // Catch: Throwable -> L14
        goto L12
    }

    public void kQ(String r9, int r10, int r11) {
        m.l("MultiModeMatchWindowController", "playAgain，roomId=%s,seatNumber=%d,multiMode=%d", new Object[]{r9, Integer.valueOf(r11), Integer.valueOf(r10)});
        k r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() != null) goto L7;
        return;
    L7:
        if (this.a.a().l() != null) goto L9;
        return;
    L9:
        if (this.a.b() == null) goto L16;
        this.a.b().Fi(this.a.a().l(), r10, this.d, r9, r11, new a(this));
        return;
    }

    @KvoMethodAnnotation(name = "totalCount", sourceClass = MultiModePlayBean.class, thread = 1)
    public void modePlayCountChange(com.yy.base.event.kvo.b r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        int r5 = ((Integer) r4.n(0)).intValue();
        m.l("MultiModeMatchWindowController", "play count changed : %d", new Object[]{Integer.valueOf(r5)});
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L9;
        r0.setPlayCount(r5);
        return;
    }

    @KvoMethodAnnotation(name = "winCount", sourceClass = MultiModePlayBean.class, thread = 1)
    public void modeWinCountChange(com.yy.base.event.kvo.b r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        int r5 = ((Integer) r4.n(0)).intValue();
        m.l("MultiModeMatchWindowController", "win count changed : %d", new Object[]{Integer.valueOf(r5)});
        AbsTeamMatchWindow r0 = this.b;
        if (r0 == null) goto L9;
        r0.setWinCount(r5);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void oP(l r4) {
        if (p1.E(this.c) == true) goto L5;
        iQ(this.c, r4.e(), r4.f());
        return;
    L5:
        if (r4.getFrom() != GameContextDef$JoinFrom.FROM_PLAY_AGAIN) goto L7;
        kQ(r4.g(), r4.f(), r4.h());
        return;
    L7:
        fQ(this.a.a().l(), this.d, this.O);
    }

    @KvoMethodAnnotation(name = "teamTemplate", sourceClass = TeamInfo.class, thread = 1)
    void onTeamTemplateChange(com.yy.base.event.kvo.b r3) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r3.o() != null) goto L8;
        return;
    L8:
        com.yy.hiyo.game.framework.k.h("teamGame", "房间模式已更新为%s", new Object[]{Integer.valueOf(((Integer) r3.o()).intValue())});
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        k r2 = this.a;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.b() == null) goto L9;
        this.a.b().xL(this);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        k r2 = this.a;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.b() == null) goto L9;
        this.a.b().xL(this);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public boolean qP(l r2) {
        if (r2.f() >= 0) goto L7;
        return false;
    L7:
        if (r2.c() != null) goto L9;
    L11:
        this.O = r2.f();
        return super.qP(r2);
    L9:
        if ((r2.c() instanceof ModeCenterAction) == false) goto L11;
        this.Q = (ModeCenterAction) r2.c();
        goto L11
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    public void rP(String r8, GameInfo r9, InviteFriendData r10) {
        if (TextUtils.isEmpty(r8) == true) goto L6;
        this.a.c().j(((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).I0(), r8, r9, r10, this.O);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    @KvoMethodAnnotation(name = "canPlay", sourceClass = TeamInfo.class, thread = 1)
    void roomCanPlayChange(com.yy.base.event.kvo.b r3) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r3.o() != null) goto L10;
        m.l("MultiModeMatchWindowController", "roomCanPlayChange=null", new Object[0]);
        return;
    L10:
        if (((Boolean) r3.o()).booleanValue() == false) goto L12;
        this.b.dd();
        return;
    L12:
        this.b.Tc();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    @KvoMethodAnnotation(name = "teamUserInfoList", sourceClass = TeamInfo.class, thread = 1)
    void roomPlayerChange(com.yy.base.event.kvo.b r10) {
        if (this.b != null) goto L6;
        m.l("MultiModeMatchWindowController", "roomPlayerChange but window null", new Object[0]);
        return;
    L6:
        List<TeamUserInfo> r11 = (List) r10.o();
        m.l("MultiModeMatchWindowController", "team user list changed : %s", new Object[]{r11});
        if (r11 != null) goto L10;
        return;
    L10:
        if (r11.size() <= 0) goto L12;
        vP(r11);
    L12:
        nP();
        ArrayList r1 = new ArrayList();
        r1.addAll(r11);
        List<TeamUserInfo> r2 = this.q;
        if (r2 != null) goto L15;
    L25:
        int r0 = r11.size();
        Iterator r3 = r1.iterator();
    L27:
        if (r3.hasNext() == false) goto L29;
        TeamUserInfo r4 = (TeamUserInfo) r3.next();
        com.yy.yylite.commonbase.hiido.a r5 = TP("new_mumber");
        r5.p("mumber_num", "" + r0);
        r5.p("opponent_uid", "" + r4.getUid());
        com.yy.yylite.commonbase.hiido.i.O(r5);
        goto L27
    L29:
        this.q = r11;
        return;
    L15:
        if (r2.size() <= 0) goto L25;
        int r6 = r1.size() - 1;
    L17:
        if (r6 < 0) goto L25;
        TeamUserInfo r7 = (TeamUserInfo) r1.get(r6);
        Iterator<TeamUserInfo> r8 = this.q.iterator();
    L20:
        if (r8.hasNext() == false) goto L24;
        if (r7.getUid() != r8.next().getUid()) goto L20;
        r1.remove(r6);
    L24:
        r6 = r6 - 1;
        goto L17
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.d
    @KvoMethodAnnotation(name = "status", sourceClass = TeamInfo.class, thread = 1)
    void roomStatChange(com.yy.base.event.kvo.b r18) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r18.o() != null) goto L8;
        return;
    L8:
        if (r18.p() == null) goto L85;
        int r1 = ((Integer) r18.o()).intValue();
        int r2 = ((Integer) r18.p()).intValue();
        int r6 = 0;
        boolean r7 = true;
        m.l("MultiModeMatchWindowController", "room status changed, current = %d, old = %d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r2)});
        if (r1 != 1) goto L20;
        this.b.bd();
        if (r2 != 2) goto L19;
        TeamInviteServicesController.InviteFriendContainer r3 = this.a.c().d();
        if (r3 == null) goto L19;
        if (r3.hasOnlineCanInviteFriends == false) goto L19;
    L18:
        this.b.Sc();
    L19:
        XP(this.f);
    L64:
        if (5 == r1) goto L68;
        if (2 == r1) goto L68;
        r7 = false;
    L68:
        QO(r7);
        if (r1 == 2) goto L71;
        if (r1 == 5) goto L71;
    L82:
        eQ();
        this.A = r1;
        return;
    L71:
        this.l = System.currentTimeMillis();
        com.yy.yylite.commonbase.hiido.a r4 = TP("match");
        k r5 = this.a;
        if (r5 != null) goto L74;
    L81:
        com.yy.yylite.commonbase.hiido.i.O(r4);
        goto L82
    L74:
        if (r5.b() == null) goto L81;
        TeamInfo r8 = this.a.b().wp(this.c);
        if (r8 == null) goto L81;
        if (r8.getTeamUserInfoList() == null) goto L80;
        r6 = r8.getTeamUserInfoList().size();
    L80:
        r4.p("member_num", String.valueOf(r6));
        r4.p("opponent_uid", UP(r8).toString());
        goto L81
    L20:
        if (r1 != 2) goto L23;
    L21:
        this.b.Ec();
        this.b.ad();
        XP(this.f);
        KP();
        goto L64
    L23:
        if (r1 != 4) goto L31;
        this.b.cd();
        if (r2 != 5) goto L19;
        TeamInviteServicesController.InviteFriendContainer r9 = this.a.c().d();
        if (r9 == null) goto L19;
        if (r9.hasOnlineCanInviteFriends == false) goto L19;
    L31:
        if (r1 == 5) goto L21;
        if (r1 != 6) goto L37;
        this.b.dd();
        goto L64
    L37:
        if (r1 != 7) goto L62;
        int r10 = this.A;
        if (r10 != 7) goto L41;
        return;
    L41:
        if (r10 == 2) goto L45;
        if (r10 == 5) goto L45;
        long r11 = this.z;
        this.b.Uc();
    L46:
        k r12 = this.a;
        if (r12 == null) goto L64;
        if (r12.b() == null) goto L64;
        TeamInfo r13 = this.a.b().wp(this.c);
        k r14 = this.a;
        if (r14 != null) goto L53;
    L58:
        if (r13 == null) goto L60;
        u.X(new com.yy.game.gamemodule.teamgame.teammatch.module.d.d0(this, r13.getRoomId(), r13.getUrl(), r13.getTeamUserInfoList()), r11);
        goto L64
    L60:
        h.g(x0.k(R.string.game_info_get_fail), 0);
        TO(true);
        m.l("MultiModeMatchWindowController", "TeamStatus.SUCCESS,mTeamId=%s,TeamInfo = null", new Object[]{this.c});
        goto L64
    L53:
        if (r14.a() == null) goto L58;
        if (this.a.a().l() == null) goto L58;
        if (r13 == null) goto L58;
        com.yy.hiyo.game.framework.report.h.m(GameModel.newBuilder().gameInfo(this.a.a().l()).roomid(r13.getRoomId()).build(), (int) (System.currentTimeMillis() - this.l), this.j, GameStateDef$GAME_FINISH_REASON.FINISH.value(), 1, r13.isGoldGame());
    L45:
        r11 = this.y;
        BP();
        goto L46
    L62:
        if (r1 != 8) goto L64;
        ToastUtils.q(this.mContext, x0.k(R.string.error_team_invalid), 0);
        TO(true);
        goto L64
    }
}
