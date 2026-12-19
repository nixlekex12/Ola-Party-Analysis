package com.yy.hiyo.im.session.presenter;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class r0 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;
    private com.yy.hiyo.im.session.localpush.d g;

    class a implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ ChatSession a;
        final /* synthetic */ com.yy.hiyo.im.session.model.t b;
        final /* synthetic */ r0 c;

        a(r0 r1, ChatSession r2, com.yy.hiyo.im.session.model.t r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            com.yy.hiyo.im.session.report.b.a.j(this.a, "2");
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, this.a.getSessionId()));
            r0.F(this.c, this.b);
        }
    }

    public r0() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(11, ImMessageDBBean.class, com.yy.hiyo.im.session.model.t.class);
    }

    private void B(final ChatSession r8) {
        ArrayList r0 = new ArrayList();
        final com.yy.hiyo.im.session.model.t r1 = (com.yy.hiyo.im.session.model.t) r8;
        com.yy.framework.core.ui.dialog.popmenu.a r2 = u(new p0(this, r8, r1));
        com.yy.framework.core.ui.dialog.popmenu.a r3 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.button_ignore_unread), 4, new a(this, r8, r1));
        if (r8.E() <= 0) goto L5;
        r0.add(r3);
    L5:
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_join_game), 4, new q0(this, r8, r1)));
        r0.add(r2);
        A(r0);
    }

    public static /* synthetic */ void D(r0 r0, ChatSession r1, com.yy.hiyo.im.session.model.t r2) {
        r0.K(r1, r2);
    }

    public static /* synthetic */ void E(r0 r0, ChatSession r1, com.yy.hiyo.im.session.model.t r2) {
        r0.J(r1, r2);
    }

    static /* synthetic */ void F(r0 r0, com.yy.hiyo.im.session.model.t r1) {
        r0.H(r1);
    }

    private void G(ChatSession r4, com.yy.hiyo.game.service.bean.a r5) {
        if (11 != r4.g()) goto L7;
        GameContextDef$GameFrom r6 = GameContextDef$GameFrom.GAME_INVITE_JOIN;
    L5:
        r5.addExtendValue("game_from", r6.getId());
        return;
    L7:
        if (8 != r4.g()) goto L10;
        r6 = GameContextDef$GameFrom.OFFICIAL_NO_Game;
        goto L5
    }

    private void H(com.yy.hiyo.im.session.model.t r1) {
    }

    private void I(com.yy.hiyo.im.session.model.t r5) {
        String r1 = r5.q().getReserve1();
        if (com.yy.base.utils.p1.E(r1) == true) goto L11;
        GameInfo r2 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r1);
        if (r2 != null) goto L7;
        return;
    L7:
        if (((IGameService) ServiceManagerProxy.d().U(IGameService.class)).ry(r2) == false) goto L9;
        N(r2, r5);
        return;
    L9:
        com.yy.base.logger.m.l("GamePushSessionPresenter", "joinGame gid: %s but not download!!!", new Object[]{r1});
        ((IGameService) ServiceManagerProxy.d().U(IGameService.class)).Jk(r2);
        return;
    }

    private /* synthetic */ void J(ChatSession r3, com.yy.hiyo.im.session.model.t r4) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "1");
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r3.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        H(r4);
    }

    private /* synthetic */ void K(ChatSession r3, com.yy.hiyo.im.session.model.t r4) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "3");
        I(r4);
    }

    private boolean L(Object r3) {
        if ((r3 instanceof ImMessageDBBean) == true) goto L5;
        return true;
    L5:
        if (((ImMessageDBBean) r3).getMsgType() != 47) goto L10;
        return false;
    L10:
        return true;
    }

    private void M(ImMessageDBBean r9) {
        if (L(r9) == false) goto L5;
        return;
    L5:
        ImMessageDBBean r0 = ImMessageDBBean.copy(r9);
        if (TextUtils.isEmpty(r0.getSessionId()) == false) goto L8;
        return;
    L8:
        String r1 = r9.getReserve1();
        if (com.yy.base.utils.r.e(r1) == false) goto L13;
        com.yy.base.logger.m.d("GamePushSessionPresenter", "onReceiveImMessage but gameId is null!!!!", new Object[0]);
        return;
    L13:
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r1) != null) goto L16;
        com.yy.base.logger.m.d("GamePushSessionPresenter", "onReceiveImMessage gid: %s but gameInfo is null!!!!", new Object[]{r1});
        return;
    L16:
        String r2 = r0.getSessionId();
        com.yy.base.logger.m.l("GamePushSessionPresenter", "onReceiveImMessage sessionId %s", new Object[]{r2});
        ChatSession r3 = v(r2);
        if (r3 != null) goto L19;
        r3 = new com.yy.hiyo.im.session.model.t(r0);
    L20:
        this.b.q(r3);
        if (com.yy.base.g.t == true) goto L23;
    L25:
        com.yy.hiyo.im.session.report.b.a.b(r3);
        return;
    L23:
        if (com.yy.base.utils.p1.K(r9.getReserve4(), false) == false) goto L25;
        r9.setReserve1(String.format("hago://game/jumpGame?gameId=%s", new Object[]{r1}));
        O(r9);
        goto L25
    L19:
        r3.D0(r0);
        goto L20
    }

    private void N(GameInfo r3, com.yy.hiyo.im.session.model.t r4) {
        int r0 = r3.getGameMode();
        if (r0 != 1) goto L5;
    L12:
        Q(r3, r4);
        return;
    L5:
        if (r0 == 7) goto L12;
        if (r0 != 4) goto L9;
        R(r3, r4);
        return;
    L9:
        if (r0 == 5) goto L12;
        P(r3, r4);
    }

    private void O(ImMessageDBBean r4) {
        com.yy.base.logger.m.l("GamePushSessionPresenter", "need showFloatView!!!!", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r1 = new NotifyPushToastInfo();
        r1.setJumpType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.setPushType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.setJumpUri(r4.getReserve1());
        r1.setImgUrl(r4.getImageUrl());
        r1.setPushTittle(r4.getReserve2());
        r1.setPushContent(r4.getContent());
        r1.setButtonText(com.yy.base.utils.x0.k(R.string.im_push_join));
        r1.setSource(r4.getSource());
        Bundle r5 = new Bundle();
        r5.putSerializable("base_toast_info_type", r1);
        r0.setData(r5);
        com.yy.framework.core.v.r().v(r0);
    }

    private void P(GameInfo r4, com.yy.hiyo.im.session.model.t r5) {
        com.yy.hiyo.game.service.bean.j r0 = new com.yy.hiyo.game.service.bean.j(GameContextDef$JoinFrom.FROM_IM_LOCAL_GAME_SESSION);
        r0.addExtendValue("sessionId", r5.q().getSessionId());
        r0.addExtendValue("first_ent_type", 13);
        r0.addExtendValue("second_ent_type", 4);
        G(r5, r0);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).Yx(r4, r0);
    }

    private void Q(GameInfo r4, com.yy.hiyo.im.session.model.t r5) {
        com.yy.hiyo.game.service.bean.i r0 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_IM_LOCAL_GAME_SESSION);
        r0.addExtendValue("sessionId", r5.q().getSessionId());
        r0.addExtendValue("first_ent_type", 13);
        r0.addExtendValue("second_ent_type", 4);
        G(r5, r0);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).R6(r4, r0, null);
    }

    private void R(GameInfo r4, com.yy.hiyo.im.session.model.t r5) {
        com.yy.hiyo.game.service.bean.l r0 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_IM_LOCAL_GAME_SESSION);
        r0.setGameInfo(r4);
        r0.addExtendValue("sessionId", r5.q().getSessionId());
        r0.addExtendValue("first_ent_type", 13);
        r0.addExtendValue("second_ent_type", 4);
        G(r5, r0);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).jf(r4, r0);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        this.g = r2.d();
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.c, this);
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(ChatSession r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(ChatSession r2, View r3, int r4, int r5) {
        super.j(r2, r3, r4, r5);
        r2.x0(0);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).m(r2);
        com.yy.hiyo.im.session.model.t r6 = (com.yy.hiyo.im.session.model.t) r2;
        I(r6);
        if (r6.q().getFromType() != 2) goto L5;
        String r7 = "6";
    L6:
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, r7).p("message_id", r6.q().getReserve3()));
        return;
    L5:
        r7 = "5";
        goto L6
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(ChatSession r1, View r2, int r3, int r4) {
        B(r1);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        int r0 = r3.a;
        if (r0 != com.yy.hiyo.im.q.a) goto L16;
        Object r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == false) goto L8;
    L19:
        M((ImMessageDBBean) r4);
        return;
    L8:
        if ((r4 instanceof List) == false) goto L22;
        List r5 = (List) r4;
        if (r5.isEmpty() == true) goto L23;
        Iterator r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L26;
        M((ImMessageDBBean) r6.next());
        goto L13
    L26:
        return;
    L23:
        return;
    L22:
        return;
    L16:
        if (r0 != com.yy.hiyo.im.session.constant.b.c) goto L24;
        r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == true) goto L19;
        return;
    }
}
