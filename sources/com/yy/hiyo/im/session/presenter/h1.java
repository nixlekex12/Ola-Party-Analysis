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
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.ihago.base.api.subaccount.SAType;

/* JADX INFO: loaded from: classes8.dex */
public class h1 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;
    private Map<String, SubAccountDBBean> g;

    class a implements com.yy.appbase.callback.b<List<SubAccountDBBean>> {
        final /* synthetic */ c a;
        final /* synthetic */ h1 b;

        a(h1 r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<SubAccountDBBean> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.base.logger.m.l("OfficialAccountSessionPresenter", "onFail errCode=%s,msg=%s", new Object[]{Integer.valueOf(r2), r3});
        }

        public void a(List<SubAccountDBBean> r1, Object... r2) {
            if (com.yy.base.utils.r.f(r1) == true) goto L8;
            SubAccountDBBean r3 = r1.get(0);
            c r4 = this.a;
            if (r4 == null) goto L9;
            r4.a(r3);
            return;
        L9:
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;
        final /* synthetic */ h1 c;

        b(h1 r1, String r2, c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void a(c r0, SubAccountDBBean r1) {
            c(r0, r1);
        }

        public static /* synthetic */ void b(String r0, c r1, ArrayList r2) {
            d(r0, r1, r2);
        }

        private static /* synthetic */ void c(c r0, SubAccountDBBean r1) {
            if (r0 == null) goto L5;
            r0.a(r1);
            return;
        }

        private static /* synthetic */ void d(String r2, final c r3, ArrayList r4) {
            Iterator r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L10;
            SubAccountDBBean r0 = (SubAccountDBBean) r5.next();
            if (com.yy.base.utils.p1.E(r0.subAccountId) == true) goto L4;
            if (r0.subAccountId.equals(r2) == false) goto L4;
            final SubAccountDBBean r6 = SubAccountDBBean.a(r0);
        L11:
            com.yy.base.taskexecutor.u.W(new j1(r3, r6));
            return;
        L10:
            r6 = null;
            goto L11
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).Pk(SubAccountDBBean.class);
            if (r0 != null) goto L5;
            return;
        L5:
            final String r1 = this.a;
            final c r2 = this.b;
            r0.F(new i1(r1, r2));
        }
    }

    interface c {
        void a(SubAccountDBBean r1);
    }

    public h1() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(13, ImMessageDBBean.class, com.yy.hiyo.im.session.model.v.class);
        this.g = new ConcurrentHashMap();
    }

    private void B(final ChatSession r20) {
        ArrayList r9 = new ArrayList();
        com.yy.framework.core.ui.dialog.popmenu.a r10 = u(new z0(this, r20));
        com.yy.framework.core.ui.dialog.popmenu.a r0 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.button_ignore_unread), 4, new a1(r20));
        if ((r20 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L9;
        r9.add(r10);
        if (r20.E() <= 0) goto L7;
        r9.add(r0);
    L7:
        ArrayList r3 = r9;
    L25:
        A(r3);
        return;
    L9:
        if ((r20 instanceof com.yy.hiyo.im.session.model.v) == false) goto L22;
        final com.yy.hiyo.im.session.model.v r4 = (com.yy.hiyo.im.session.model.v) r20;
        final String r12 = r4.q().getReserve1();
        final int r13 = r4.q().getReserveInt1();
        final String r14 = r4.q().getReserve5();
        com.yy.framework.core.ui.dialog.popmenu.a r15 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.btn_enter_activity), 4, new b1(r20, r4, r14));
        com.yy.framework.core.ui.dialog.popmenu.a r6 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_unfollow), 4, new c1(this, r20, r12, r4, r13, r14));
        com.yy.framework.core.ui.dialog.popmenu.a r1 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_short_qus_fb), new d1(this, r20, r12, r14));
        com.yy.framework.core.ui.dialog.popmenu.a r2 = new com.yy.framework.core.ui.dialog.popmenu.a(Q(r20), new e1(r20, r12, r14));
        SAType r5 = SAType.GAME_ALL;
        if (r13 == r5.getValue()) goto L13;
        r3 = r9;
        r3.add(r15);
    L14:
        r3.add(r10);
        r3.add(r2);
        if (r13 == r5.getValue()) goto L17;
        r3.add(r1);
    L17:
        r3.add(r6);
        if (r20.Q() == false) goto L20;
        int r7 = R.string.btn_msg_cancel_stick_top;
    L21:
        r0 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r7), new f1(r20));
    L24:
        r3.add(r0);
        goto L25
    L20:
        r7 = R.string.btn_msg_stick_top;
        goto L21
    L13:
        r3 = r9;
        goto L14
    L22:
        r3 = r9;
        if (r20.E() > 0) goto L24;
    }

    public static /* synthetic */ void D(SubAccountDBBean r0) {
        W(r0);
    }

    public static /* synthetic */ void E(ChatSession r0, com.yy.hiyo.im.session.model.v r1, String r2) {
        d0(r0, r1, r2);
    }

    public static /* synthetic */ void F(h1 r0, ChatSession r1, String r2, com.yy.hiyo.im.session.model.v r3, int r4, String r5) {
        r0.e0(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void G(ChatSession r0) {
        a0(r0);
    }

    public static /* synthetic */ void H(h1 r0) {
        r0.V();
    }

    public static /* synthetic */ void I(h1 r0, ChatSession r1, String r2, String r3) {
        r0.f0(r1, r2, r3);
    }

    public static /* synthetic */ void J(h1 r0, ChatSession r1) {
        r0.b0(r1);
    }

    public static /* synthetic */ void K(h1 r0, ImMessageDBBean r1, String r2, SubAccountDBBean r3) {
        r0.Y(r1, r2, r3);
    }

    public static /* synthetic */ void L(h1 r0, ArrayList r1) {
        r0.U(r1);
    }

    public static /* synthetic */ void M(h1 r0, ImMessageDBBean r1, String r2, SubAccountDBBean r3) {
        r0.X(r1, r2, r3);
    }

    public static /* synthetic */ void N(ChatSession r0) {
        c0(r0);
    }

    public static /* synthetic */ void O(ChatSession r0, String r1, String r2) {
        Z(r0, r1, r2);
    }

    private void P(ChatSession r3) {
        if ((r3.q() instanceof ImMessageDBBean) == false) goto L6;
        ImMessageDBBean r4 = (ImMessageDBBean) r3.q();
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.n;
        r0.obj = r4.getReserve1();
        com.yy.framework.core.v.r().v(r0);
        return;
    }

    private String Q(ChatSession r1) {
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

    private void R(String r3, c r4) {
        List<String> r5 = Collections.singletonList(r3);
        ((com.yy.hiyo.game.service.p) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.p.class)).ti(r5, new a(this, r4));
    }

    private void S() {
        com.yy.base.taskexecutor.u.q(new v0(this));
    }

    private void T(String r2, c r3) {
        com.yy.base.taskexecutor.u.q(new b(this, r2, r3));
    }

    private /* synthetic */ void U(ArrayList r4) {
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        SubAccountDBBean r0 = (SubAccountDBBean) r5.next();
        if (com.yy.base.utils.p1.E(r0.subAccountId) == true) goto L4;
        this.g.put(r0.subAccountId, SubAccountDBBean.a(r0));
        goto L4
    }

    private /* synthetic */ void V() {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).uc(SubAccountDBBean.class);
        if (r0 == null) goto L6;
        r0.F(new g1(this));
        return;
    }

    private static /* synthetic */ void W(SubAccountDBBean r2) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).uc(SubAccountDBBean.class);
        if (r0 == null) goto L6;
        r0.u(r2);
        return;
    }

    private /* synthetic */ void X(ImMessageDBBean r4, String r5, final SubAccountDBBean r6) {
        if (r6 == null) goto L4;
        com.yy.base.logger.m.l("OfficialAccountSessionPresenter", "from network %s", new Object[]{r6.name});
        r4.setReserve2(r6.name);
        r4.setReserve3(r6.iconUrl);
        j0(r4);
        this.g.put(r5, SubAccountDBBean.a(r6));
    L4:
        com.yy.base.taskexecutor.u.q(new x0(r6));
    }

    private /* synthetic */ void Y(final ImMessageDBBean r3, final String r4, SubAccountDBBean r5) {
        if (r5 == null) goto L4;
        com.yy.base.logger.m.l("OfficialAccountSessionPresenter", "from db %s", new Object[]{r5.name});
        r3.setReserve2(r5.name);
        r3.setReserve3(r5.iconUrl);
        j0(r3);
        return;
    L4:
        R(r4, new w0(this, r3, r4));
    }

    private static /* synthetic */ void Z(ChatSession r5, String r6, String r7) {
        boolean r2 = true;
        if (r5.F() != 0) goto L5;
        com.yy.hiyo.im.session.report.b.a.j(r5, "4");
        r5.y0(1);
        r2 = false;
    L6:
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).k(r5.getSessionId());
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).d0(r5);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        ((com.yy.hiyo.game.service.p) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.p.class)).th(r6, r2);
        com.yy.hiyo.im.session.i.a.f(r7);
        return;
    L5:
        com.yy.hiyo.im.session.report.b.a.j(r5, "5");
        r5.y0(0);
        goto L6
    }

    private static /* synthetic */ void a0(ChatSession r3) {
        boolean r0 = !r3.Q();
        r3.s0(r0);
        r3.l0(System.currentTimeMillis());
        if (r0 == false) goto L5;
        int r1 = 5;
    L6:
        r3.k0(r1);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).m(r3);
        com.yy.hiyo.im.session.report.b r2 = com.yy.hiyo.im.session.report.b.a;
        if (r3.Q() == false) goto L9;
        String r4 = "10";
    L10:
        r2.j(r3, r4);
        return;
    L9:
        r4 = "9";
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    private /* synthetic */ void b0(ChatSession r3) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "1");
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r3.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        i0(r3);
        P(r3);
    }

    private static /* synthetic */ void c0(ChatSession r2) {
        com.yy.hiyo.im.session.report.b.a.j(r2, "2");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, r2.getSessionId()));
    }

    private static /* synthetic */ void d0(ChatSession r2, com.yy.hiyo.im.session.model.v r3, String r4) {
        com.yy.hiyo.im.session.report.b.a.j(r2, "8");
        r2.x0(0);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).k(r2.getSessionId());
        ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(r3.q().getJumpUrl());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        com.yy.hiyo.im.session.i.a.b(r4);
    }

    private /* synthetic */ void e0(ChatSession r4, String r5, com.yy.hiyo.im.session.model.v r6, int r7, String r8) {
        com.yy.hiyo.im.session.report.b.a.j(r4, "7");
        ((com.yy.hiyo.game.service.p) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.p.class)).It(r5, "", null);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r4.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
        com.yy.hiyo.im.base.p.a.c(r5, r6.q().getExtra(), String.valueOf(r7));
        com.yy.hiyo.im.session.i.a.g(r8);
        P(r4);
    }

    private /* synthetic */ void f0(ChatSession r3, String r4, String r5) {
        com.yy.hiyo.im.session.report.b.a.j(r3, "6");
        if (this.g.containsKey(r4) == true) goto L5;
    L7:
        String r6 = "";
    L8:
        Message r7 = new Message();
        Bundle r0 = new Bundle();
        r0.putString("feedback_content", r6);
        r7.what = com.yy.hiyo.mixmodule.base.b.i;
        r7.arg1 = 5;
        r7.arg2 = 11;
        r7.setData(r0);
        com.yy.framework.core.v.r().v(r7);
        com.yy.hiyo.im.session.i.a.c(r5);
        return;
    L5:
        if (this.g.get(r4) == null) goto L7;
        r6 = this.g.get(r4).name;
        goto L8
    }

    private boolean g0(Object r4) {
        if ((r4 instanceof ImMessageDBBean) == false) goto L13;
        ImMessageDBBean r5 = (ImMessageDBBean) r4;
        if (r5.getMsgType() == 45) goto L7;
        return true;
    L7:
        if (r5.getReserveInt1() != SAType.Activity.getValue()) goto L9;
    L11:
        return false;
    L9:
        if (r5.getReserveInt1() == SAType.GAME_ALL.getValue()) goto L11;
        return true;
    L13:
        return true;
    }

    private void h0(ImMessageDBBean r10) {
        if (g0(r10) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r10.getSessionId()) == false) goto L8;
        return;
    L8:
        final ImMessageDBBean r11 = ImMessageDBBean.copy(r10);
        final String r0 = r11.getReserve1();
        int r1 = r11.getReserveInt1();
        com.yy.hiyo.im.base.p r2 = com.yy.hiyo.im.base.p.a;
        if (r1 != 3) goto L11;
        String r3 = r0;
    L12:
        r2.f(r3, r11.getExtra(), String.valueOf(r11.getReserveInt1()), this.b.r(), 0);
        if (this.g.containsKey(r0) == false) goto L20;
        SubAccountDBBean r4 = this.g.get(r0);
        if (r4 == null) goto L22;
        com.yy.base.logger.m.l("OfficialAccountSessionPresenter", "from cache %s", new Object[]{r4.name});
        if (r1 == 3) goto L19;
        r11.setReserve3(r4.iconUrl);
        r11.setReserve2(r4.name);
    L19:
        j0(r11);
        return;
    L22:
        return;
    L20:
        T(r0, new y0(this, r11, r0));
        return;
    L11:
        r3 = r11.getReserve5();
        goto L12
    }

    private void i0(ChatSession r2) {
        if ((r2 instanceof com.yy.hiyo.im.session.model.v) == false) goto L6;
        String r3 = ((com.yy.hiyo.im.session.model.v) r2).q().getReserve5();
        com.yy.hiyo.im.session.i.a.a(r3);
        return;
    }

    private void j0(ImMessageDBBean r3) {
        ChatSession r0 = v(com.yy.hiyo.im.v.a(r3.getSessionId(), r3.getReserve1()));
        boolean r1 = r3.isSendByMe();
        if (r0 != null) goto L7;
        if (r1 == true) goto L8;
        r0 = new com.yy.hiyo.im.session.model.v(r3);
    L6:
        this.b.n(r0);
    L8:
        com.yy.hiyo.im.session.report.b.a.b(r0);
        return;
    L7:
        r0.D0(r3);
        goto L6
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.f, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.g, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.q, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.i, this);
        S();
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
    public void j(ChatSession r19, View r20, int r21, int r22) {
        super.j(r19, r20, r21, r22);
        com.yy.hiyo.im.session.model.v r2 = (com.yy.hiyo.im.session.model.v) r19;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.q() == null) goto L41;
        ImMessageDBBean r3 = r2.q();
        if (r3 != null) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(r3.getJumpUrl()) == true) goto L43;
        boolean r4 = this.b.r();
        int r5 = r2.q().getReserveInt1();
        if (r4 == false) goto L14;
        int r6 = 2;
    L16:
        if (r3.getJumpType() != 2) goto L27;
        if (r5 == 3) goto L19;
    L21:
        if (r5 != 3) goto L23;
        r3.setReserve3("");
        r3.setReserve2(com.yy.base.utils.x0.k(R.string.chat_session_game_all_name));
    L23:
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.im.m.o;
        com.yy.hiyo.im.session.oas.a r7 = com.yy.hiyo.im.session.oas.a.a(r3);
        if (r7 == null) goto L26;
        r1.obj = r7;
        com.yy.framework.core.v.r().v(r1);
    L28:
        int r8 = r3.getReserveInt1();
        String r9 = r3.getReserve1();
        if (r8 == 3) goto L31;
    L33:
        boolean r14 = r4;
        int r15 = r6;
    L34:
        com.yy.hiyo.im.base.p r10 = com.yy.hiyo.im.base.p.a;
        if (r8 == 3) goto L38;
        r9 = r3.getReserve5();
    L38:
        r10.d(r9, r3.getExtra(), String.valueOf(r5), r14, r15, r3.getJumpType(), r19.E());
        this.b.c(r19.getSessionId());
        return;
    L31:
        if (r19.E() <= 0) goto L33;
        r14 = false;
        r15 = 5;
        goto L34
    L26:
        com.yy.base.logger.m.d("OfficialAccountSessionPresenter", "config is null", new Object[0]);
        goto L28
    L19:
        if (r19.E() <= 0) goto L21;
    L27:
        ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(r3.getJumpUrl());
        goto L28
    L14:
        r6 = 1;
        goto L16
    L43:
        return;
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
        ImMessageDBBean r5 = (ImMessageDBBean) r4;
    L24:
        h0(r5);
        return;
    L8:
        if ((r4 instanceof List) == false) goto L32;
        List r6 = (List) r4;
        if (r6.isEmpty() == true) goto L33;
        Iterator r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L39;
        h0((ImMessageDBBean) r7.next());
        goto L13
    L39:
        return;
    L33:
        return;
    L32:
        return;
    L16:
        if (r0 != com.yy.hiyo.im.session.constant.b.f) goto L19;
        return;
    L19:
        if (r0 != com.yy.hiyo.im.session.constant.b.g) goto L22;
        return;
    L22:
        if (r0 != com.yy.hiyo.im.q.q) goto L26;
        r5 = com.yy.hiyo.im.session.base.data.c.a((com.yy.hiyo.im.session.base.data.b) r3.b);
        goto L24
    L26:
        if (r0 != com.yy.hiyo.im.q.i) goto L35;
        ChatSession r8 = v("-6");
        if (r8 == null) goto L36;
        r8.x0(0);
        return;
    L36:
        return;
    }
}
