package com.yy.hiyo.im.session.presenter;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.SubAccountDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.session.ImModuleData;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.base.api.subaccount.GetMySubAccountsResp;
import net.ihago.base.api.subaccount.SAInfoStatus;
import net.ihago.base.api.subaccount.SAType;
import net.ihago.base.api.subaccount.SubAccountInfo;

/* JADX INFO: loaded from: classes8.dex */
public class o0 extends f implements com.yy.hiyo.game.service.callback.f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;

    class a implements Runnable {
        final /* synthetic */ o0 a;

        a(o0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.L(this.a);
        }
    }

    class b implements com.yy.appbase.callback.b<GetMySubAccountsResp> {
        final /* synthetic */ o0 a;

        b(o0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetMySubAccountsResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(GetMySubAccountsResp r1, Object... r2) {
            o0.M(this.a, r1.infos);
        }
    }

    public o0() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(7, ImMessageDBBean.class, com.yy.hiyo.im.session.model.q.class);
    }

    private void B(final ChatSession r15) {
        ArrayList r0 = new ArrayList();
        com.yy.framework.core.ui.dialog.popmenu.a r1 = u(new i0(this, r15));
        com.yy.framework.core.ui.dialog.popmenu.a r2 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.button_ignore_unread), 4, new j0(r15));
        if ((r15 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L8;
        r0.add(r1);
        if (r15.E() <= 0) goto L13;
    L6:
        r0.add(r2);
    L13:
        A(r0);
        return;
    L8:
        if ((r15 instanceof com.yy.hiyo.im.session.model.q) == false) goto L11;
        final com.yy.hiyo.im.session.model.q r11 = (com.yy.hiyo.im.session.model.q) r15;
        final String r3 = r11.q().getReserve1();
        final String r9 = r11.q().getReserve2();
        com.yy.framework.core.ui.dialog.popmenu.a r4 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_join_game), 4, new k0(this, r15, r3));
        com.yy.framework.core.ui.dialog.popmenu.a r5 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_unfollow), 4, new l0(this, r15, r9, r3, r11));
        com.yy.framework.core.ui.dialog.popmenu.a r6 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_qus_fb), 4, new m0(r15, r3));
        com.yy.framework.core.ui.dialog.popmenu.a r7 = new com.yy.framework.core.ui.dialog.popmenu.a(S(r15), 4, new n0(r15, r3));
        r0.add(r4);
        r0.add(r1);
        r0.add(r7);
        r0.add(r6);
        r0.add(r5);
        goto L13
    L11:
        if (r15.E() > 0) goto L6;
    }

    public static /* synthetic */ void D(ChatSession r0, String r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void E(o0 r0, ChatSession r1, String r2, String r3, com.yy.hiyo.im.session.model.q r4) {
        r0.X(r1, r2, r3, r4);
    }

    public static /* synthetic */ void F(o0 r0) {
        r0.e0();
    }

    public static /* synthetic */ void G(o0 r0, com.yy.hiyo.game.service.p r1) {
        r0.a0(r1);
    }

    public static /* synthetic */ void H(o0 r0, ChatSession r1, String r2) {
        r0.W(r1, r2);
    }

    public static /* synthetic */ void I(ChatSession r0, String r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void J(o0 r0, ChatSession r1) {
        r0.U(r1);
    }

    public static /* synthetic */ void K(ChatSession r0) {
        V(r0);
    }

    static /* synthetic */ void L(o0 r0) {
        r0.e0();
    }

    static /* synthetic */ void M(o0 r0, List r1) {
        r0.Q(r1);
    }

    private void N(ChatSession r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.model.q) == false) goto L8;
        String r4 = ((com.yy.hiyo.im.session.model.q) r3).q().getReserve1();
        if (com.yy.base.utils.p1.E(r4) == true) goto L9;
        GameInfo r5 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4);
        com.yy.framework.core.v.r().e(com.yy.framework.core.d.MSG_CLEAR_AUTO_DOWNLOAD_GAMEID, r5);
        return;
    L9:
        return;
    }

    private void O(String r5) {
        if (com.yy.base.utils.p1.E(r5) == true) goto L8;
        com.yy.base.logger.m.l("GamePublicSessionPresenter", "deleteChatSession sessionId=%s", new Object[]{r5});
        ChatSession r6 = v(r5);
        if (r6 == null) goto L9;
        this.b.l(r6, true);
        return;
    L9:
        return;
    }

    private void P(ChatSession r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.model.q) == false) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.n;
        r0.obj = ((com.yy.hiyo.im.session.model.q) r3).q().getReserve2();
        com.yy.framework.core.v.r().v(r0);
        return;
    }

    private void Q(List<SubAccountInfo> r5) {
        if (com.yy.base.utils.r.f(r5) == true) goto L17;
        com.yy.base.logger.m.l("GamePublicSessionPresenter", "deleteUnsubscribeSession size=%s", new Object[]{Integer.valueOf(r5.size())});
        Iterator<SubAccountInfo> r0 = r5.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        SubAccountInfo r1 = r0.next();
        if (r1.status.intValue() != SAInfoStatus.OFFLINE.getValue()) goto L6;
        R(r1);
        goto L6
    L10:
        this.b.f(SubAccountDBBean.c(r5));
        return;
    }

    private void R(SubAccountInfo r3) {
        if (r3.sub_account_type.intValue() != SAType.GAME.getValue()) goto L5;
        String r0 = com.yy.hiyo.im.v.c(r3.owner_id);
        String r4 = com.yy.hiyo.im.v.d(r3.sub_account_id);
    L6:
        O(r0);
        O(r4);
        return;
    L5:
        r0 = com.yy.hiyo.im.v.d(r3.sub_account_id);
        r4 = "";
        goto L6
    }

    private String S(ChatSession r1) {
        if (r1.F() != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        int r3 = R.string.tips_short_close_msg_notify;
    L10:
        return com.yy.base.utils.x0.k(r3);
    L8:
        r3 = R.string.tips_short_open_msg_notify;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    private void T(com.yy.hiyo.im.session.model.q r5) {
        String r0 = r5.q().getReserve1();
        String r6 = r5.q().getTag();
        if (com.yy.base.utils.p1.E(r0) == true) goto L16;
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r0);
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.downloadInfo.isDownloading() == false) goto L9;
        r1.downloadInfo.pause();
        return;
    L9:
        Message r2 = Message.obtain();
        Bundle r3 = new Bundle();
        if (TextUtils.isEmpty(r6) == true) goto L12;
        r3.putString("extend", r6);
    L12:
        r3.putBoolean("jumpHome", false);
        r3.putString("gameSource", "ludo");
        r3.putString("first_ent_type", "13");
        r3.putString("second_ent_type", "4");
        r2.setData(r3);
        r2.obj = r0;
        com.yy.hiyo.gamelist.base.service.a r7 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r7 == null) goto L19;
        r7.vL(r2);
        return;
    L19:
        return;
    }

    private /* synthetic */ void U(ChatSession r3) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "1");
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r3.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        N(r3);
        d0(r3);
        P(r3);
    }

    private static /* synthetic */ void V(ChatSession r3) {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, r3.getSessionId()));
        com.yy.hiyo.im.session.report.b.a.j(r3, "2");
    }

    private /* synthetic */ void W(ChatSession r3, String r4) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "3");
        T((com.yy.hiyo.im.session.model.q) r3);
        com.yy.hiyo.im.session.i.a.b(r4);
    }

    private /* synthetic */ void X(ChatSession r3, String r4, String r5, com.yy.hiyo.im.session.model.q r6) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "7");
        ((com.yy.hiyo.game.service.p) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.p.class)).It(r4, r5, null);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r3.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        N(r3);
        com.yy.hiyo.im.base.p.a.c(r5, r6.q().getReserve3(), "1");
        com.yy.hiyo.im.session.i.a.g(r5);
        P(r3);
    }

    private static /* synthetic */ void Y(ChatSession r4, String r5) {
        com.yy.hiyo.im.session.report.b.a.j(r4, "6");
        com.yy.framework.core.v.r().d(com.yy.hiyo.mixmodule.base.b.i, 2, 11, null);
        com.yy.hiyo.im.session.i.a.c(r5);
    }

    private static /* synthetic */ void Z(ChatSession r3, String r4) {
        if (r3.F() != 0) goto L5;
        com.yy.hiyo.im.session.report.b.a.j(r3, "4");
        r3.y0(1);
    L6:
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).k(r3.getSessionId());
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).d0(r3);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        com.yy.hiyo.im.session.i.a.f(r4);
        return;
    L5:
        r3.y0(0);
        com.yy.hiyo.im.session.report.b.a.j(r3, "5");
        goto L6
    }

    private /* synthetic */ void a0(com.yy.hiyo.game.service.p r1) {
        r1.Qx(this);
    }

    private boolean b0(Object r4) {
        if ((r4 instanceof ImMessageDBBean) == false) goto L13;
        ImMessageDBBean r5 = (ImMessageDBBean) r4;
        if (r5.getMsgType() != 37) goto L7;
    L11:
        return false;
    L7:
        if (r5.getMsgType() == 45) goto L9;
        return true;
    L9:
        if (r5.getReserveInt1() == SAType.GAME.getValue()) goto L11;
        return true;
    L13:
        return true;
    }

    private void c0(ImMessageDBBean r8) {
        if (b0(r8) == false) goto L5;
        return;
    L5:
        ImMessageDBBean r9 = ImMessageDBBean.copy(f0(r8));
        if (TextUtils.isEmpty(r9.getSessionId()) == false) goto L8;
        return;
    L8:
        com.yy.hiyo.im.base.p.a.f(r9.getReserve1(), r9.getReserve3(), "1", this.b.r(), 0);
        ChatSession r0 = v(com.yy.hiyo.im.v.a(r9.getSessionId(), r9.getReserve1()));
        if (r0 == null) goto L11;
        this.b.l(r0, true);
    L11:
        ChatSession r1 = v(com.yy.hiyo.im.v.a(r9.getSessionId(), r9.getReserve2()));
        boolean r2 = r9.isSendByMe();
        if (r1 != null) goto L16;
        if (r2 == true) goto L17;
        r1 = new com.yy.hiyo.im.session.model.q(r9);
    L15:
        this.b.o(r1);
    L17:
        com.yy.hiyo.im.session.report.b.a.b(r1);
        return;
    L16:
        r1.D0(r9);
        goto L15
    }

    private void d0(ChatSession r2) {
        if ((r2 instanceof com.yy.hiyo.im.session.model.q) == false) goto L6;
        com.yy.hiyo.im.session.i.a.a(((com.yy.hiyo.im.session.model.q) r2).q().getReserve1());
        return;
    }

    private void e0() {
        ((com.yy.hiyo.game.service.p) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.p.class)).Zp(new b(this));
    }

    private ImMessageDBBean f0(ImMessageDBBean r6) {
        if (r6 != null) goto L4;
        return r6;
    L4:
        if (r6.getMsgType() == 45) goto L6;
        return r6;
    L6:
        if (r6.getReserveInt1() != SAType.GAME.getValue()) goto L11;
        String r0 = r6.getReserve5();
        String r1 = r6.getReserve1();
        String r2 = r6.getExtra();
        String r3 = r6.getReserve4();
        String r4 = r6.getReserve3();
        ImMessageDBBean r7 = ImMessageDBBean.copy(r6);
        r7.setReserve1(r0);
        r7.setReserve2(r1);
        r7.setReserve3(r2);
        r7.setContent(r3);
        r7.setReserve4(r4);
        return r7;
    L11:
        return r6;
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r3, com.yy.hiyo.im.session.h.a r4) {
        super.C(r3, r4);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.k, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.l, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.q, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.i, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        com.yy.base.taskexecutor.u.X(new g0(this), 10000);
        ServiceManagerProxy.d().d(com.yy.hiyo.game.service.p.class, new h0(this));
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.game.service.callback.f
    public void e(String r6, String r7) {
        if (com.yy.base.utils.p1.E(r7) == true) goto L8;
        String r0 = com.yy.hiyo.im.v.c(r7);
        com.yy.base.logger.m.l("GamePublicSessionPresenter", "onUnsubscribe gameId=%s, sessionId=%s", new Object[]{r7, r0});
        ChatSession r8 = v(r0);
        if (r8 == null) goto L8;
        this.b.l(r8, true);
        N(r8);
        P(r8);
    L8:
        if (com.yy.base.utils.p1.E(r6) == true) goto L13;
        String r9 = com.yy.hiyo.im.v.d(r6);
        com.yy.base.logger.m.l("GamePublicSessionPresenter", "onUnsubscribe sessionId=%s", new Object[]{r9});
        ChatSession r10 = v(r9);
        if (r10 == null) goto L14;
        this.b.l(r10, true);
        N(r10);
        P(r10);
        return;
    L14:
        return;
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
    public void j(ChatSession r9, View r10, int r11, int r12) {
        super.j(r9, r10, r11, r12);
        com.yy.hiyo.im.session.model.q r13 = (com.yy.hiyo.im.session.model.q) r9;
        ImMessageDBBean r14 = r13.q();
        if (r14 != null) goto L5;
        return;
    L5:
        boolean r4 = this.b.r();
        if (r4 == false) goto L8;
        int r5 = 2;
    L9:
        com.yy.hiyo.im.base.p.a.d(r14.getReserve1(), r14.getReserve3(), "1", r4, r5, r14.getJumpType(), r9.E());
        if (r14.getJumpType() != 2) goto L15;
        Message r15 = Message.obtain();
        r15.what = com.yy.hiyo.im.m.o;
        com.yy.hiyo.im.session.oas.a r16 = com.yy.hiyo.im.session.oas.a.b(r14);
        if (r16 == null) goto L14;
        r15.obj = r16;
        com.yy.framework.core.v.r().v(r15);
        return;
    L14:
        com.yy.base.logger.m.d("GamePublicSessionPresenter", "config is null", new Object[0]);
        return;
    L15:
        T(r13);
        return;
    L8:
        r5 = 1;
        goto L9
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(ChatSession r1, View r2, int r3, int r4) {
        B(r1);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r6) {
        int r1 = r6.a;
        if (r1 != com.yy.hiyo.im.q.a) goto L16;
        Object r7 = r6.b;
        if ((r7 instanceof ImMessageDBBean) == false) goto L8;
        ImMessageDBBean r8 = (ImMessageDBBean) r7;
    L31:
        c0(r8);
        return;
    L8:
        if ((r7 instanceof List) == false) goto L44;
        List r9 = (List) r7;
        if (r9.isEmpty() == true) goto L45;
        Iterator r10 = r9.iterator();
    L13:
        if (r10.hasNext() == false) goto L55;
        c0((ImMessageDBBean) r10.next());
        goto L13
    L55:
        return;
    L45:
        return;
    L44:
        return;
    L16:
        if (r1 != com.yy.hiyo.im.session.constant.b.k) goto L21;
        com.yy.base.event.kvo.e r11 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r11 instanceof ImModuleData) == false) goto L46;
        ((ImModuleData) r11).mGamePublicSessionUnread.setSuperUnread(false);
        return;
    L46:
        return;
    L21:
        if (r1 != com.yy.hiyo.im.session.constant.b.l) goto L29;
        ChatSession r12 = v("-6");
        if ((r12 instanceof com.yy.hiyo.im.session.model.r) == false) goto L48;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r0 instanceof ImModuleData) == false) goto L27;
        r12.x0(((ImModuleData) r0).mGamePublicSessionUnread.getCount());
    L27:
        this.b.q(r12);
        return;
    L48:
        return;
    L29:
        if (r1 != com.yy.hiyo.im.q.q) goto L33;
        r8 = com.yy.hiyo.im.session.base.data.c.a((com.yy.hiyo.im.session.base.data.b) r6.b);
        goto L31
    L33:
        if (r1 != com.yy.hiyo.im.q.i) goto L38;
        ChatSession r13 = v("-6");
        if (r13 == null) goto L51;
        r13.x0(0);
        return;
    L51:
        return;
    L38:
        if (r1 == com.yy.framework.core.e.s) goto L40;
        return;
    L40:
        if (com.yy.appbase.account.b.n() <= 0) goto L54;
        com.yy.base.taskexecutor.u.X(new a(this), 5000);
        return;
    }
}
