package com.yy.hiyo.im.session.presenter;

import android.text.TextUtils;
import android.view.View;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class l extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;
    private BbsNoticeDBBean g;

    class a implements Runnable {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatSession r0 = this.a.v("-7");
            if ((r0 instanceof com.yy.hiyo.im.session.model.c) == false) goto L7;
            if (r0 == null) goto L8;
            r0.x0(Math.max(0, r0.E() - 1));
            this.a.b.s(r0);
            return;
        L8:
            return;
        }
    }

    public l() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(10, com.yy.hiyo.im.session.bean.a.class, com.yy.hiyo.im.session.model.c.class);
    }

    public static /* synthetic */ void D(l r0, BbsNoticeDBBean r1) {
        r0.M(r1);
    }

    public static /* synthetic */ void E() {
        J();
    }

    public static /* synthetic */ void F(l r0, BbsNoticeDBBean r1) {
        r0.I(r1);
    }

    public static /* synthetic */ void G(l r0, BbsNoticeDBBean r1, com.yy.appbase.data.j r2, ArrayList r3) {
        r0.L(r1, r2, r3);
    }

    public static /* synthetic */ void H(l r0, ImMessageDBBean r1, ImMessageDBBean r2) {
        r0.K(r1, r2);
    }

    private /* synthetic */ void I(BbsNoticeDBBean r2) {
        Q(r2);
        if (r2.R() == true) goto L6;
        com.yy.framework.core.y r0 = com.yy.framework.core.y.a(com.yy.appbase.notify.a.n0);
        r0.b = r2;
        com.yy.framework.core.z.i().l(r0);
        return;
    }

    private static /* synthetic */ void J() {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.appbase.notify.a.u0));
    }

    private /* synthetic */ void K(ImMessageDBBean r6, ImMessageDBBean r7) {
        final BbsNoticeDBBean r8 = com.yy.hiyo.bbs.base.b.a(r6);
        BbsNoticeDBBean r0 = this.g;
        if (r0 != null) goto L5;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "receive_push").p("push_source", String.valueOf(r7.getSource())));
        com.yy.appbase.data.j r9 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).Pk(BbsNoticeDBBean.class);
        if (r9 == null) goto L16;
        r9.u(r8);
    L17:
        com.yy.base.taskexecutor.u.W(new i(this, r8));
        com.yy.base.taskexecutor.u.X(new j(), 500);
        return;
    L16:
        com.yy.base.logger.m.d("BbsNoticeSessionPresenter", "onReceiveImMessage messageBox==null", new Object[0]);
        goto L17
    L5:
        if (r0.y().equals(r8.y()) == false) goto L13;
        if (this.g.w().equals(r8.w()) == false) goto L13;
        if (this.g.I() != r8.I()) goto L13;
        if (this.g.x() != r8.x()) goto L13;
        r8.y0(true);
        this.g = null;
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "mPushBbsNoticeDBBean ", new Object[0]);
        goto L13
    }

    private /* synthetic */ void L(BbsNoticeDBBean r8, com.yy.appbase.data.j r9, ArrayList r10) {
        if (com.yy.base.utils.r.f(r10) == true) goto L35;
        BbsNoticeDBBean r0 = null;
        Iterator r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L18;
        BbsNoticeDBBean r1 = (BbsNoticeDBBean) r11.next();
        if (com.yy.base.utils.r.o(new Object[]{r1, r1.y(), r1.w()}) == false) goto L6;
        if (r1.y().equals(r8.y()) == false) goto L6;
        if (r1.w().equals(r8.w()) == false) goto L6;
        if (r1.I() != r8.I()) goto L6;
        if (r1.x() != r8.x()) goto L6;
        r0 = BbsNoticeDBBean.a(r1);
    L18:
        if (r0 != null) goto L20;
        return;
    L20:
        if (r0.R() == true) goto L37;
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "setReaded updateBean.getPostId=%s", new Object[]{r8.w()});
        r0.y0(true);
        r9.U(r0, false);
        com.yy.base.taskexecutor.u.W(new a(this));
        return;
    L37:
        return;
    }

    private /* synthetic */ void M(final BbsNoticeDBBean r3) {
        final com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).Pk(BbsNoticeDBBean.class);
        r0.F(new k(this, r3, r0));
    }

    private boolean N(Object r3) {
        if ((r3 instanceof ImMessageDBBean) == true) goto L5;
        return true;
    L5:
        if (((ImMessageDBBean) r3).getMsgType() != 42) goto L10;
        return false;
    L10:
        return true;
    }

    private void O(final ImMessageDBBean r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (N(r4) == false) goto L8;
        return;
    L8:
        if (com.yy.base.g.f == false) goto L10;
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "msg=%s", new Object[]{r4});
    L10:
        final ImMessageDBBean r0 = ImMessageDBBean.copy(r4);
        if (TextUtils.isEmpty(r0.getContent()) == false) goto L13;
        return;
    L13:
        com.yy.base.taskexecutor.u.q(new g(this, r0, r4));
    }

    private void P(final BbsNoticeDBBean r4) {
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "setReaded bean.getPostId=%s", new Object[]{r4.w()});
        this.g = BbsNoticeDBBean.a(r4);
        com.yy.base.taskexecutor.u.q(new h(this, r4));
    }

    private void Q(BbsNoticeDBBean r7) {
        com.yy.hiyo.im.session.bean.a r0 = com.yy.hiyo.im.session.bean.a.a(r7);
        ChatSession r1 = v("-7");
        if (r1 != null) goto L8;
        r1 = new com.yy.hiyo.im.session.model.c(r0);
        if (r7.R() == false) goto L7;
        r1.x0(0);
    L12:
        this.b.s(r1);
        com.yy.hiyo.im.session.report.b.a.b(r1);
        return;
    L7:
        r1.x0(1);
        goto L12
    L8:
        com.yy.hiyo.im.session.bean.a r3 = (com.yy.hiyo.im.session.bean.a) r1.q();
        r3.f(r0.b());
        r3.h(r0.d());
        r3.g(r0.c());
        r3.i(r0.e());
        if (r7.R() == true) goto L11;
        r1.x0(r1.E() + 1);
    L11:
        r1.D0(r3);
        goto L12
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.i0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.j0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.k0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.l0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.m0, this);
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
    public void j(ChatSession r1, View r2, int r3, int r4) {
        super.j(r1, r2, r3, r4);
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST);
        com.yy.hiyo.im.session.bean.a r5 = (com.yy.hiyo.im.session.bean.a) r1.q();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_click").p("notice_type", String.valueOf(r5.e())));
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r7) {
        int r0 = r7.a;
        if (r0 != com.yy.hiyo.im.q.a) goto L16;
        Object r8 = r7.b;
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "receive single msg", new Object[0]);
        if ((r8 instanceof ImMessageDBBean) == false) goto L8;
        O((ImMessageDBBean) r8);
        return;
    L8:
        if ((r8 instanceof List) == false) goto L60;
        List r9 = (List) r8;
        if (r9.isEmpty() == true) goto L61;
        Iterator r10 = r9.iterator();
    L13:
        if (r10.hasNext() == false) goto L75;
        O((ImMessageDBBean) r10.next());
        goto L13
    L75:
        return;
    L61:
        return;
    L60:
        return;
    L16:
        if (r0 != com.yy.appbase.notify.a.i0) goto L27;
        ChatSession r11 = v("-7");
        if ((r11 instanceof com.yy.hiyo.im.session.model.c) == true) goto L20;
        return;
    L20:
        if (this.b == null) goto L63;
        int r1 = r11.E();
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "BBS_NOTICE_READ_MSG getUnReadCounts=%s", new Object[]{Integer.valueOf(r1)});
        int r2 = r1 - 1;
        if (r2 < 0) goto L33;
        r11.x0(r2);
    L25:
        this.b.q(r11);
        return;
    L33:
        r11.x0(0);
        goto L25
    L63:
        return;
    L27:
        if (r0 != com.yy.appbase.notify.a.j0) goto L35;
        r11 = v("-7");
        if ((r11 instanceof com.yy.hiyo.im.session.model.c) == true) goto L31;
        return;
    L31:
        if (this.b == null) goto L66;
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "BBS_NOTICE_READ_ALL_MSG getUnReadCounts=%s", new Object[]{Integer.valueOf(r11.E())});
        goto L33
    L66:
        return;
    L35:
        if (r0 != com.yy.appbase.notify.a.k0) goto L40;
        Object r12 = r7.b;
        if ((r12 instanceof BbsNoticeDBBean) == false) goto L67;
        P((BbsNoticeDBBean) r12);
        return;
    L67:
        return;
    L40:
        if (r0 != com.yy.appbase.notify.a.l0) goto L49;
        Object r13 = r7.b;
        if ((r13 instanceof BbsNoticeDBBean) == false) goto L69;
        BbsNoticeDBBean r14 = (BbsNoticeDBBean) r13;
        com.yy.appbase.data.j r3 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).Pk(BbsNoticeDBBean.class);
        if (r3 == null) goto L46;
        r3.u(r14);
    L47:
        Q(r14);
        return;
    L46:
        com.yy.base.logger.m.d("BbsNoticeSessionPresenter", "unlock_post_ability_msg messageBox==null", new Object[0]);
        goto L47
    L69:
        return;
    L49:
        if (r0 != com.yy.appbase.notify.a.m0) goto L71;
        Object r15 = r7.b;
        if ((r15 instanceof Integer) == false) goto L72;
        int r16 = ((Integer) r15).intValue();
        if ((v("-7") instanceof com.yy.hiyo.im.session.model.c) == true) goto L55;
        return;
    L55:
        if (this.b == null) goto L74;
        com.yy.base.logger.m.l("BbsNoticeSessionPresenter", "unread_count count=%s", new Object[]{Integer.valueOf(r16)});
        return;
    L74:
        return;
    L72:
        return;
    }
}
