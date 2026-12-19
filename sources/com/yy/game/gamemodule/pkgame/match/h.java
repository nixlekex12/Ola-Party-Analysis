package com.yy.game.gamemodule.pkgame.match;

import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.game.module.matchgame.ui.Match2V2GameWindow;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameMatchNotifyRes;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GameMatch2v2NotifyRes;
import com.yy.hiyo.game.framework.bean.q;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.i;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class h extends g implements q {
    Match2V2GameWindow y;
    UserInfoKS z;

    class a extends u.i {
        final /* synthetic */ com.yy.yylite.commonbase.hiido.a a;
        final /* synthetic */ h b;

        a(h r1, com.yy.yylite.commonbase.hiido.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("TwoVsTwoMatcher", com.yy.base.utils.json.a.o(this.a), new Object[0]);
        }
    }

    class b implements Runnable {
        final /* synthetic */ GameMatch2v2NotifyRes a;
        final /* synthetic */ h b;

        b(h r1, GameMatch2v2NotifyRes r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.game.service.bean.d r0 = new com.yy.hiyo.game.service.bean.d(this.b.g.getFrom());
            r0.o(this.b.g);
            if ((this.b.g instanceof com.yy.hiyo.game.service.bean.d) == false) goto L5;
            r0.w(((com.yy.hiyo.game.service.bean.d) this.b.g).s());
            r0.t(((com.yy.hiyo.game.service.bean.d) this.b.g).p());
        L5:
            r0.u(this.a.getMyTeamMap());
            r0.v(this.a.getOtherTeamMap());
            h r1 = this.b;
            r1.vO(r1.h, r0, 0);
            h r2 = this.b;
            r2.BO(r2.h, r0);
        }
    }

    public h(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.d r2) {
        super(r1, r2);
    }

    private void BP() {
        d1.u("game_2v2_have_played" + com.yy.appbase.account.b.n(), true);
    }

    private void zP(UserInfoKS r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r5.uid);
        r1.putInt("bundle_im_from", 10);
        r1.putInt("im_page_scene", 1);
        r0.setData(r1);
        sendMessageSync(r0);
        yO(false);
    }

    public void AP(GameMatch2v2NotifyRes r8) {
        if (this.b == null) goto L26;
        if (r8 == null) goto L27;
        wP();
        this.y.mb();
        ArrayList r0 = new ArrayList();
        Iterator<UserInfoKS> r1 = r8.getOtherTeamMap().values().iterator();
    L8:
        if (r1.hasNext() == false) goto L11;
        r0.add(r1.next());
        goto L8
    L11:
        if (this.z != null) goto L18;
        this.y.t8(GameDef.MatchStatus.MATCHING_SUCCESS, r8.getMatchTips());
        Iterator<UserInfoKS> r9 = r8.getMyTeamMap().values().iterator();
    L14:
        if (r9.hasNext() == false) goto L18;
        UserInfoKS r2 = r9.next();
        if (r2.uid == com.yy.appbase.account.b.n()) goto L14;
        this.y.W8(r2);
    L18:
        this.y.l3(r0);
        this.y.T3();
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).play("pkMatchingSuccessVoice");
        return;
    L27:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.match.d
    public boolean Bq() {
        if (d1.g("game_2v2_have_played" + com.yy.appbase.account.b.n(), false) == false) goto L5;
    L8:
        return false;
    L5:
        if (this.g.mFrom != GameContextDef$JoinFrom.FROM_HOME) goto L8;
        return true;
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g
    public void TO() {
        UserInfoKS r0 = this.z;
        if (r0 != null) goto L5;
        super.TO();
        return;
    L5:
        zP(r0);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.match.d
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.match.c Wd(GameInfo r1) {
        return yP(r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.match.d
    public void Xl() {
        BP();
        super.Xl();
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g
    synchronized void ZO() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (Bq() == true) goto L6;
        super.ZO();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g
    protected void hP(GameInfo r1, UserInfoKS r2, i r3) {
        Match2V2GameWindow r4 = this.y;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.xc(r1);
        this.y.Fc(r1);
        this.y.Ta(r3.c());
        if ((r3 instanceof com.yy.hiyo.game.service.bean.d) == false) goto L13;
        com.yy.hiyo.game.service.bean.d r5 = (com.yy.hiyo.game.service.bean.d) r3;
        if (p1.G(r5.s()) == false) goto L13;
        UserInfoKS r6 = r5.p();
        if (r6 == null) goto L13;
        this.y.W8(r6);
        this.z = r5.p();
    L13:
        if (this.z != null) goto L15;
        Match2V2GameWindow r7 = this.y;
        boolean r8 = false;
    L16:
        r7.Z0(r8);
        return;
    L15:
        r7 = this.y;
        r8 = true;
        goto L16
    }

    @Override // com.yy.hiyo.game.framework.bean.q
    public void oO(String r3) {
        if ((this.g instanceof com.yy.hiyo.game.service.bean.d) == true) goto L5;
        return;
    L5:
        if (r3.equals(((com.yy.hiyo.game.service.bean.d) this.g).s()) == false) goto L9;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.friend_cancel_match), 0);
        TO();
        vO(this.h, this.g, 2);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (r2 != this.y) goto L6;
        this.y = null;
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g
    public void pP(GameInfo r3, i r4) {
        if (this.y != null) goto L5;
        this.y = new Match2V2GameWindow(this.mContext, this, AbstractWindow.WindowLayerType.USE_ALL_LAYER, r3);
    L5:
        AO(this.y);
    }

    @Override // com.yy.hiyo.game.framework.bean.q
    public synchronized void pr(GameMatch2v2NotifyRes r7) {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (xO(this.h, this.g, r7.getGameId(), r7.getResource().getRoomid()) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        m.l("TwoVsTwoMatcher", "收到2v2游戏匹配成功通知 %s", new Object[]{r7.toString()});     // Catch: Throwable -> L26
        this.g.m(r7.getResource().getUrl());     // Catch: Throwable -> L26
        this.g.l(r7.getResource().getRoomid());     // Catch: Throwable -> L26
        if (this.h == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023775").p("function_id", "success_match").p("match_time", String.valueOf(System.currentTimeMillis() - this.f)).p("gid", this.h.getGid());     // Catch: Throwable -> L26
        if (this.g.c() != null) goto L12;
    L22:
        u.q(new a(this, r0));     // Catch: Throwable -> L26
        com.yy.yylite.commonbase.hiido.i.O(r0);     // Catch: Throwable -> L26
        goto L23
    L12:
        if (this.g.c().sex != 0) goto L14;
        String r2 = "F";
    L15:
        r0.p("mgender", r2);     // Catch: Throwable -> L26
        UserInfoKS r1 = this.z;     // Catch: Throwable -> L26
        if (r1 == null) goto L22;
        if (r1.sex != 0) goto L20;
        String r3 = "F";
    L21:
        r0.p("tgender", r3);     // Catch: Throwable -> L26
        goto L22
    L20:
        r3 = "M";
        goto L21
    L14:
        r2 = "M";
    L23:
        u.X(new b(this, r7), 2360);     // Catch: Throwable -> L26
        AP(r7);     // Catch: Throwable -> L26
        monitor-exit(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.bean.r
    public synchronized void uh(GameMatchNotifyRes r1) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g
    public void vP(i r8) {
        if ((r8 instanceof com.yy.hiyo.game.service.bean.d) == false) goto L5;
        GameDataModel.instance.gameMatchReq(r8.c(), this.h, this.k, ((com.yy.hiyo.game.service.bean.d) r8).s(), r8);
        return;
    L5:
        GameDataModel.instance.gameMatchReq(r8.c(), this.h, this.k, r8);
    }

    public com.yy.game.module.matchgame.a yP(GameInfo r3) {
        return new com.yy.game.module.matchgame.ui.i(this.mContext, this, false);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a
    public void zO() {
        super.zO();
        this.z = null;
    }
}
