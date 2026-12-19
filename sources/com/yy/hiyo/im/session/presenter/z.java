package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class z extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;
    private com.yy.framework.core.m g;

    public z() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(6, ChannelNoticeMessage.class, com.yy.hiyo.im.session.model.j.class);
    }

    public static /* synthetic */ void D(ChatSession r0) {
        G(r0);
    }

    public static /* synthetic */ void E(ChatSession r0) {
        H(r0);
    }

    private void F(Object r6) {
        com.yy.hiyo.im.session.h.a r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r6 instanceof ChannelNoticeMessage) == false) goto L17;
        ChannelNoticeMessage r7 = (ChannelNoticeMessage) r6;
        ChatSession r1 = r0.b("-5");
        int r2 = r7.getExtCounts();
        if (r2 != 0) goto L10;
        r2 = r2 + 1;
    L10:
        com.yy.base.utils.d1.u("delete_channel_notice" + com.yy.appbase.account.b.n(), false);
        if (r1 == null) goto L13;
        r7.setExtCounts(r2 + r1.E());
        r1.D0(r7);
    L14:
        this.b.q(r1);
        com.yy.hiyo.im.session.report.b.a.b(r1);
        return;
    L13:
        com.yy.base.logger.m.l("ChannelNoticePresenter", "appendOrUpdateCell create", new Object[0]);
        r7.setExtCounts(r2);
        r1 = new com.yy.hiyo.im.session.model.j(r7);
        goto L14
    }

    private static /* synthetic */ void G(ChatSession r3) {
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

    private static /* synthetic */ void H(ChatSession r2) {
        com.yy.hiyo.im.session.report.b.a.j(r2, "1");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.appbase.notify.a.K));
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r2.getSessionId());
        com.yy.base.utils.d1.u("delete_channel_notice" + com.yy.appbase.account.b.n(), true);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        this.g = r1;
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.f879J, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.K, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.L, this);
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@NotNull ChatSession r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(ChatSession r1, View r2, int r3, int r4) {
        super.j(r1, r2, r3, r4);
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_CHANNEL_NOTICE_PAGE_NEW);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.appbase.notify.a.K));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notice_quick_click"));
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(final ChatSession r3, View r4, int r5, int r6) {
        ArrayList r7 = new ArrayList();
        if (r3.Q() == false) goto L5;
        int r8 = R.string.btn_msg_cancel_stick_top;
    L6:
        com.yy.framework.core.ui.dialog.popmenu.a r9 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r8), 4, new x(r3));
        r7.add(u(new y(r3)));
        r7.add(r9);
        A(r7);
        return;
    L5:
        r8 = R.string.btn_msg_stick_top;
        goto L6
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r7) {
        int r0 = r7.a;
        if (r0 != com.yy.appbase.notify.a.f879J) goto L6;
        F(r7.b);
        return;
    L6:
        if (r0 != com.yy.appbase.notify.a.K) goto L13;
        ChatSession r8 = v("-5");
        if ((r8 instanceof com.yy.hiyo.im.session.model.j) == true) goto L10;
        return;
    L10:
        if (this.b == null) goto L30;
        com.yy.base.featurelog.d.b("FTChannelNotice", "eixt unreadCount:%s", new Object[]{Integer.valueOf(r8.E())});
        r8.x0(0);
        this.b.q(r8);
        return;
    L30:
        return;
    L13:
        if (r0 == com.yy.appbase.notify.a.L) goto L15;
        return;
    L15:
        if (this.b != null) goto L17;
        return;
    L17:
        ChannelNoticeMessage r9 = (ChannelNoticeMessage) r7.b;
        ChatSession r1 = v("-5");
        if (r1 == null) goto L20;
        r1.D0(r9);
    L25:
        if (r1 == null) goto L33;
        this.b.q(r1);
        return;
    L33:
        return;
    L20:
        if (r9.getExtCounts() <= 0) goto L22;
    L23:
        com.yy.base.logger.m.l("ChannelNoticePresenter", "CHANNEL_NOTICE_FETCH_MSG create", new Object[0]);
        r1 = new com.yy.hiyo.im.session.model.j(r9);
        goto L25
    L22:
        if (com.yy.base.utils.d1.g("delete_channel_notice" + com.yy.appbase.account.b.n(), false) == true) goto L25;
        goto L23
    }
}
