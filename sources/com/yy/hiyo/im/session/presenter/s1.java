package com.yy.hiyo.im.session.presenter;

import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import ikxd.msg.MsgTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class s1 extends f {
    private final com.yy.hiyo.im.session.bean.f d;
    private final com.yy.hiyo.im.session.bean.e f;
    private boolean g;

    public s1() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(0, ImMessageDBBean.class, com.yy.hiyo.im.session.model.e0.class);
        this.g = false;
    }

    public static /* synthetic */ void D(List r0, com.yy.appbase.service.g0 r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void E(s1 r0, ChatSession r1) {
        r0.I(r1);
    }

    public static /* synthetic */ void F(List r0, com.yy.appbase.service.c0 r1) {
        K(r0, r1);
    }

    private long G(ImMessageDBBean r3) {
        if (r3.isSendByMe() == false) goto L6;
        return r3.getToUserId();
    L6:
        return r3.getUid();
    }

    private boolean H(ChatSession r4) {
        return ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).zE(r4.getUid()).isFollow();
    }

    private /* synthetic */ void I(ChatSession r3) {
        boolean r0 = !r3.z();
        r3.p0(r0);
        if (r0 == false) goto L5;
        r3.y0(1);
        com.yy.hiyo.im.session.report.b r1 = com.yy.hiyo.im.session.report.b.a;
        String r2 = "11";
    L6:
        r1.j(r3, r2);
        this.b.h(r3);
        return;
    L5:
        r3.y0(0);
        r1 = com.yy.hiyo.im.session.report.b.a;
        r2 = "12";
        goto L6
    }

    private static /* synthetic */ void J(List r1, com.yy.appbase.service.g0 r2) {
        r2.O6(r1, null);
    }

    private static /* synthetic */ void K(final List r2, com.yy.appbase.service.c0 r3) {
        r3.d(com.yy.appbase.service.g0.class, new r1(r2));
    }

    private boolean L(Object r9) {
        if (r9 != null) goto L6;
        return true;
    L6:
        if ((r9 instanceof ImMessageDBBean) == false) goto L47;
        ImMessageDBBean r10 = (ImMessageDBBean) r9;
        boolean r1 = r10.isSendByMe();
        if (r1 == false) goto L10;
        long r3 = r10.getToUserId();
    L12:
        if (r10.getMsgType() != 5) goto L15;
        if (r1 == false) goto L15;
    L16:
        return true;
    L15:
        if (r3 == 15) goto L16;
        if (r10.getMsgType() != 37) goto L20;
        return true;
    L20:
        if (r10.getMsgType() != 42) goto L22;
        return true;
    L22:
        if (r10.getMsgType() != 45) goto L24;
        return true;
    L24:
        if (r10.getMsgType() != 47) goto L26;
        return true;
    L26:
        if (r10.getMsgType() != 48) goto L28;
        return true;
    L28:
        if (r10.getMsgType() != 70) goto L30;
        return true;
    L30:
        if (r10.getMsgType() != 77) goto L32;
        return true;
    L32:
        if (r10.getMsgType() != 95) goto L34;
        return true;
    L34:
        if (r10.getMsgType() != 93) goto L36;
        return true;
    L36:
        if (r10.getMsgType() == 76) goto L57;
        List<Integer> r11 = r10.getTags();
        if (r1 == true) goto L41;
    L45:
        return false;
    L41:
        if (com.yy.base.utils.r.f(r11) == true) goto L45;
        if (r11.contains(Integer.valueOf(MsgTag.kMsgTagMessageBottleServer.getValue())) == false) goto L45;
        return true;
    L57:
        return true;
    L10:
        r3 = r10.getUid();
        goto L12
    L47:
        return false;
    }

    private void M(ImMessageDBBean r13) {
        if (L(r13) == false) goto L5;
        return;
    L5:
        ImMessageDBBean r0 = ImMessageDBBean.copy(r13);
        if (TextUtils.isEmpty(r0.getSessionId()) == false) goto L9;
        return;
    L9:
        if (r0.getContentType() == 6) goto L11;
    L21:
        String r1 = r0.getSessionId();
        ChatSession r2 = v(r1);
        boolean r3 = r0.isSendByMe();
        boolean r4 = false;
        if (r2 != null) goto L73;
        if (r3 == false) goto L25;
        long r5 = r0.getToUserId();
    L27:
        if (r5 != 10) goto L29;
    L71:
        ChatSession r6 = new com.yy.hiyo.im.session.model.w(r0);
        com.yy.hiyo.im.session.i1.a(r6, this.g);
    L72:
        this.b.q(r6);
        r2 = r6;
    L78:
        if ((r2 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L82;
        com.yy.hiyo.im.session.h.a r7 = this.b;
        if (r7 == null) goto L82;
        com.yy.hiyo.im.session.model.e0 r8 = (com.yy.hiyo.im.session.model.e0) r2;
        r8.I0(r7.j());
        this.b.p(r2);
        r8.W0(r13.getStrategyType());
        r8.V0(r13.getNewGuideStrategyType());
    L82:
        com.yy.hiyo.im.session.report.b.a.b(r2);
        return;
    L29:
        if (r5 == 14) goto L71;
        if (r5 == 16) goto L71;
        if (r5 == 17) goto L71;
        if (r5 == 19) goto L71;
        if (r5 != 13) goto L41;
        r6 = new com.yy.hiyo.im.session.model.x(r0);
        goto L72
    L41:
        if (r0.getMsgType() == 80) goto L43;
    L46:
        r2 = new com.yy.hiyo.im.session.model.e0(r0);
        com.yy.hiyo.im.session.i1.a(r2, this.g);
        boolean r9 = H(r2);
        if (r13.getReserveInt1() <= 0) goto L49;
        boolean r10 = true;
    L50:
        if (r3 == true) goto L54;
        if (r9 == true) goto L54;
        if (r10 == true) goto L54;
        boolean r11 = true;
    L55:
        com.yy.appbase.unifyconfig.config.v r12 = (com.yy.appbase.unifyconfig.config.v) UnifyConfig.INSTANCE.getConfigData(BssCode.COUNT_OF_ARCHIVING_STRANGER_SESSION);
        if (r11 == false) goto L65;
        if (r12 == null) goto L65;
        if (com.yy.base.utils.s1.r(com.yy.base.utils.d1.n("time_of_receiving_stranger_session", 0), System.currentTimeMillis()) == false) goto L61;
        com.yy.base.utils.d1.w("count_of_receiving_stranger_session_today", 1);
    L62:
        int r14 = com.yy.base.utils.d1.l("count_of_receiving_stranger_session_today", 0);
        com.yy.base.logger.m.l("SingleChatSessionPresenter", "count of receiving session today " + r14 + " sessionId " + r1, new Object[0]);
        StringBuilder r15 = new StringBuilder();
        r15.append("archive stranger config count: ");
        r15.append(r12.a());
        com.yy.base.logger.m.l("SingleChatSessionPresenter", r15.toString(), new Object[0]);
        if (r14 > r12.a()) goto L65;
        r2.i0(true);
    L66:
        if (r4 == false) goto L68;
    L67:
        this.b.i(r2);
        goto L78
    L68:
        if (r10 == false) goto L70;
        r2.i0(true);
    L70:
        this.b.q(r2);
        goto L78
    L61:
        com.yy.base.utils.d1.w("count_of_receiving_stranger_session_today", com.yy.base.utils.d1.l("count_of_receiving_stranger_session_today", 0) + 1);
    L65:
        r4 = r11;
    L54:
        r11 = false;
        goto L55
    L49:
        r10 = false;
        goto L50
    L43:
        if (r0.isSameCity() == false) goto L46;
        com.yy.base.logger.m.l("SingleChatSessionPresenter", "游戏结果，用户逃跑", new Object[0]);
        return;
    L25:
        r5 = r0.getUid();
        goto L27
    L73:
        r2.D0(r0);
        com.yy.hiyo.im.session.i1.a(r2, this.g);
        if (r2.R() == false) goto L70;
        if (r3 == false) goto L67;
        this.b.l(r2, false);
        this.b.q(r2);
        this.b.q(v("-3"));
        goto L78
    L11:
        if ((r0.getExtObj() instanceof GameMessageModel) == false) goto L21;
        GameMessageModel r16 = (GameMessageModel) r13.getExtObj();
        if (TextUtils.isEmpty(r16.getGameName()) == false) goto L21;
        GameInfo r17 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r16.getGameId());
        if (r17 != null) goto L17;
        return;
    L17:
        if (TextUtils.isEmpty(r17.getGname()) == true) goto L84;
        r16.setGameName(r17.getGname());
        r13.setExtObj(r16);
        goto L21
    }

    private void N(ImMessageDBBean r1) {
        O(Collections.singletonList(r1));
    }

    private void O(List<ImMessageDBBean> r8) {
        final ArrayList r0 = new ArrayList();
        Iterator<ImMessageDBBean> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        ImMessageDBBean r1 = r9.next();
        long r2 = G(r1);
        if (r2 <= 0) goto L4;
        if (r0.contains(Long.valueOf(r2)) == true) goto L4;
        r0.add(Long.valueOf(r1.getUid()));
        goto L4
    L11:
        if (r0.isEmpty() == true) goto L21;
        ServiceManagerProxy.b(new p1(r0));
        return;
    }

    private void P(ImMessageDBBean r10) {
        ChatSession r0 = v(r10.getSessionId());
        if (r0 == null) goto L29;
        ImMessageDBBean r1 = (ImMessageDBBean) r0.q();
        if (r1.isSendByMe() == false) goto L11;
        if (r1.getClientSendTime() != r10.getClientSendTime()) goto L9;
    L8:
        boolean r11 = true;
    L13:
        if (r11 == true) goto L15;
        return;
    L15:
        if (r1.isSendByMe() == false) goto L18;
        String r12 = com.yy.base.utils.x0.k(R.string.im_revoked_msg_by_me);
    L17:
        r1.setContent(r12);
        r0.t0(r1.getContent());
        com.yy.hiyo.im.session.h.a r13 = this.b;
        if (r13 == null) goto L31;
        r13.q(r0);
        return;
    L31:
        return;
    L18:
        com.yy.appbase.service.g0 r14 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        UserInfoKS r2 = null;
        if (r14 == null) goto L21;
        r2 = r14.u3(r1.getUid());
    L21:
        if (r2 == null) goto L23;
        String r15 = r2.nick;
    L24:
        r12 = com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.im_revoked_msg_by_other), new Object[]{r15});
        goto L17
    L23:
        r15 = "";
    L9:
        r11 = false;
        goto L13
    L11:
        if (r1.getSendTime() != r10.getSendTime()) goto L9;
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(GameNotificationDef.GAME_ACCEPT_INVITE, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.i, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.g, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.h, this);
        com.yy.framework.core.z.i().p(GameNotificationDef.GAME_RESULT_LIKE, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.e, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.r, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.s, this);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void a() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void b() {
        if (this.g == true) goto L5;
        return;
    L5:
        this.g = false;
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(ChatSession r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.model.e0) == true) goto L5;
        return 0;
    L5:
        return ((com.yy.hiyo.im.session.model.e0) r3).Q0();
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public boolean g(ChatSession r3) {
        if (r3 == null) goto L8;
        if ("1".equals(r3.y()) == false) goto L8;
        return true;
    L8:
        return super.g(r3);
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(ChatSession r4, View r5, int r6, int r7) {
        super.j(r4, r5, r6, r7);
        long r8 = r4.getUid();
        if (r8 > 0) goto L6;
        com.yy.base.logger.m.l("SingleChatSessionPresenter", "handleClickItem uid is <=0 chat:%s", new Object[]{r4});
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r4.getSessionId());
        return;
    L6:
        com.yy.appbase.im.b r9 = new com.yy.appbase.im.b(r8, 4);
        if (ServiceManagerProxy.getService(com.yy.hiyo.im.r.class) == null) goto L10;
        ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).cJ(r9);
        return;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public boolean k(ChatSession r4) {
        if ((r4 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L6;
        long r0 = ((com.yy.hiyo.im.session.model.e0) r4).Q0();
        return ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).Wk(r0).getBlacked();
    L6:
        return false;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(final ChatSession r3, View r4, int r5, int r6) {
        List<com.yy.framework.core.ui.dialog.popmenu.a> r7 = t(r3);
        if (r7 != null) goto L6;
        return;
    L6:
        if ((r3 instanceof com.yy.hiyo.im.session.model.e0) == true) goto L8;
    L12:
        A(r7);
        return;
    L8:
        if (r3.z() == false) goto L10;
        int r8 = R.string.im_close_disturb_mode;
    L11:
        r7.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r8), 4, new q1(this, r3)));
        goto L12
    L10:
        r8 = R.string.im_open_disturb_mode;
        goto L11
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void n(ChatSession r1, UserOnlineDBBean r2) {
        super.n(r1, r2);
        r1.A0(r2);
        r1.notifyChange();
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r6) {
        int r0 = r6.a;
        if (r0 != com.yy.hiyo.im.q.a) goto L17;
        Object r7 = r6.b;
        if ((r7 instanceof ImMessageDBBean) == false) goto L8;
        ImMessageDBBean r8 = (ImMessageDBBean) r7;
        M(r8);
        N(r8);
        return;
    L8:
        if ((r7 instanceof List) == false) goto L71;
        List<ImMessageDBBean> r9 = (List) r7;
        if (r9.isEmpty() == true) goto L15;
        Iterator<ImMessageDBBean> r1 = r9.iterator();
    L13:
        if (r1.hasNext() == false) goto L15;
        M(r1.next());
    L15:
        O(r9);
        return;
    L71:
        return;
    L17:
        if (r0 != GameNotificationDef.GAME_ACCEPT_INVITE) goto L25;
        ChatSession r10 = v(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), ((Long) r6.b).longValue()));
        if (this.b == null) goto L73;
        if (r10 != null) goto L22;
        return;
    L22:
        if (r10.R() == false) goto L75;
    L23:
        this.b.l(r10, false);
        this.b.q(r10);
        return;
    L75:
        return;
    L73:
        return;
    L25:
        if (r0 != com.yy.hiyo.im.q.i) goto L32;
        Object r11 = r6.b;
        if ((r11 instanceof String) == false) goto L77;
        com.yy.hiyo.im.session.h.a r2 = this.b;
        if (r2 == null) goto L78;
        r2.c((String) r11);
        return;
    L78:
        return;
    L77:
        return;
    L32:
        if (r0 != com.yy.hiyo.im.q.g) goto L39;
        Object r12 = r6.b;
        if ((r12 instanceof Long) == true) goto L36;
        return;
    L36:
        if (this.b == null) goto L81;
        long r3 = ((Long) r12).longValue();
        ChatSessionViewModel.D = r3;
        this.b.c(com.yy.hiyo.im.v.e(r3, com.yy.appbase.account.b.n()));
        return;
    L81:
        return;
    L39:
        if (r0 != com.yy.hiyo.im.q.h) goto L42;
        ChatSessionViewModel.D = 0;
        return;
    L42:
        if (r0 != GameNotificationDef.GAME_RESULT_LIKE) goto L44;
    L60:
        Object r13 = r6.b;
        if ((r13 instanceof Long) == true) goto L63;
        return;
    L63:
        if (this.b == null) goto L92;
        long r4 = ((Long) r13).longValue();
        r10 = v(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), r4));
        if (r10 != null) goto L67;
        return;
    L67:
        if (r10.R() == true) goto L23;
        return;
    L92:
        return;
    L44:
        if (r0 == com.yy.hiyo.im.q.e) goto L60;
        if (r0 != com.yy.hiyo.im.q.r) goto L54;
        Object r14 = r6.b;
        if ((r14 instanceof ImMessageDBBean) == false) goto L84;
        ImMessageDBBean r15 = (ImMessageDBBean) r14;
        if (r15.getMsgType() != 62) goto L85;
        P(r15);
        return;
    L85:
        return;
    L84:
        return;
    L54:
        if (r0 != com.yy.hiyo.im.q.s) goto L87;
        Object r16 = r6.b;
        if ((r16 instanceof Long) == false) goto L88;
        long r5 = ((Long) r16).longValue();
        ChatSession r17 = v(com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), r5));
        if (r17 == null) goto L89;
        r17.I();
        return;
    L89:
        return;
    L88:
        return;
    }
}
