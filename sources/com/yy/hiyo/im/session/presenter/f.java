package com.yy.hiyo.im.session.presenter;

import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f implements com.yy.hiyo.im.session.h, com.yy.framework.core.t {
    protected com.yy.framework.core.ui.dialog.frame.h a;
    protected com.yy.hiyo.im.session.h.a b;
    protected com.yy.appbase.widget.c c;

    public f() {
    }

    private void B(ChatSession r1) {
        List<com.yy.framework.core.ui.dialog.popmenu.a> r2 = t(r1);
        if (r2 != null) goto L5;
        return;
    L5:
        A(r2);
    }

    public static /* synthetic */ void o(d0 r0) {
        z(r0);
    }

    public static /* synthetic */ void p(f r0, ChatSession r1) {
        r0.w(r1);
    }

    public static /* synthetic */ void q(ChatSession r0) {
        y(r0);
    }

    public static /* synthetic */ void r(f r0, ChatSession r1) {
        r0.x(r1);
    }

    private /* synthetic */ void w(ChatSession r2) {
        s(r2);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r2.getSessionId());
    }

    private /* synthetic */ void x(ChatSession r1) {
        s(r1);
    }

    private static /* synthetic */ void y(ChatSession r3) {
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

    private static /* synthetic */ void z(d0 r0) {
        if (r0 == null) goto L5;
        r0.onOk();
        return;
    }

    public void A(List<com.yy.framework.core.ui.dialog.popmenu.a> r2) {
        com.yy.appbase.widget.c r0 = new com.yy.appbase.widget.c(r2);
        this.c = r0;
        this.a.x(r0);
    }

    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        this.b = r2;
        this.a = new com.yy.framework.core.ui.dialog.frame.h(r1.getContext());
        ChatSession.J(c());
    }

    @Override // com.yy.hiyo.im.session.h
    public /* synthetic */ void a() {
        com.yy.hiyo.im.session.g.c(this);
    }

    @Override // com.yy.hiyo.im.session.h
    public /* synthetic */ void b() {
        com.yy.hiyo.im.session.g.b(this);
    }

    @Override // com.yy.hiyo.im.session.h
    public void d(ChatSession r2) {
        if ((r2 instanceof com.yy.hiyo.im.session.model.q) == false) goto L7;
        com.yy.hiyo.im.session.i r0 = com.yy.hiyo.im.session.i.a;
        String r3 = ((com.yy.hiyo.im.session.model.q) r2).q().getReserve1();
    L5:
        r0.d(r3);
        return;
    L7:
        if ((r2 instanceof com.yy.hiyo.im.session.model.v) == false) goto L9;
        r0 = com.yy.hiyo.im.session.i.a;
        r3 = ((com.yy.hiyo.im.session.model.v) r2).q().getReserve5();
        goto L5
    L9:
        com.yy.hiyo.im.session.i.a.d("");
    }

    @Override // com.yy.hiyo.im.session.h
    public boolean g(@NotNull ChatSession r1) {
        return false;
    }

    @Override // com.yy.hiyo.im.session.h
    public int h(ChatSession r1) {
        if (r1 != null) goto L6;
        return 0;
    L6:
        return r1.E();
    }

    @Override // com.yy.hiyo.im.session.h
    public void j(ChatSession r1, View r2, int r3, int r4) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.E() <= 0) goto L40;
        String r5 = "9";
        if ((r1 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L11;
        if (r1.R() == true) goto L11;
        r5 = "1";
    L37:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_pg_red_click").p("message_red_type", r5));
        return;
    L11:
        if ((r1 instanceof com.yy.hiyo.im.session.model.f0) == false) goto L14;
        r5 = "2";
        goto L37
    L14:
        if ((r1 instanceof ChannelEntranceSession) == false) goto L17;
        r5 = "3";
        goto L37
    L17:
        if ((r1 instanceof com.yy.hiyo.im.session.model.j) == false) goto L20;
        r5 = "5";
        goto L37
    L20:
        if ((r1 instanceof com.yy.hiyo.im.session.model.k) == false) goto L28;
        ImMessageDBBean r6 = ((com.yy.hiyo.im.session.model.k) r1).q();
        if (r6 != null) goto L24;
    L26:
        r5 = "6";
        goto L37
    L24:
        if (com.yy.base.utils.p1.S(r6.getReserve5()) == false) goto L26;
    L28:
        if ((r1 instanceof com.yy.hiyo.im.session.model.t) == false) goto L34;
        if (((com.yy.hiyo.im.session.model.t) r1).q().getFromType() != 2) goto L32;
        r5 = "8";
        goto L37
    L32:
        r5 = "7";
        goto L37
    L34:
        if ((r1 instanceof com.yy.hiyo.im.session.model.p) == true) goto L37;
        r5 = "99";
        goto L37
    }

    @Override // com.yy.hiyo.im.session.h
    public /* synthetic */ boolean k(ChatSession r1) {
        return com.yy.hiyo.im.session.g.a(this, r1);
    }

    @Override // com.yy.hiyo.im.session.h
    public /* synthetic */ void l(List r1, List r2) {
        com.yy.hiyo.im.session.g.e(this, r1, r2);
    }

    @Override // com.yy.hiyo.im.session.h
    public void m(ChatSession r1, View r2, int r3, int r4) {
        B(r1);
    }

    @Override // com.yy.hiyo.im.session.h
    public void n(ChatSession r1, UserOnlineDBBean r2) {
    }

    public void notify(com.yy.framework.core.y r1) {
    }

    @Override // com.yy.hiyo.im.session.h
    public /* synthetic */ void onHide() {
        com.yy.hiyo.im.session.g.d(this);
    }

    @Override // com.yy.hiyo.im.session.h
    public /* synthetic */ void onShow() {
        com.yy.hiyo.im.session.g.f(this);
    }

    protected void s(ChatSession r3) {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, r3.getSessionId()));
    }

    @Nullable
    public List<com.yy.framework.core.ui.dialog.popmenu.a> t(final ChatSession r8) {
        ArrayList r0 = new ArrayList();
        com.yy.framework.core.ui.dialog.popmenu.a r1 = u(new b(this, r8));
        com.yy.framework.core.ui.dialog.popmenu.a r2 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_ignore), 4, new c(this, r8));
        if (r8.Q() == false) goto L5;
        int r4 = R.string.btn_msg_cancel_stick_top;
    L6:
        com.yy.framework.core.ui.dialog.popmenu.a r3 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r4), 4, new d(r8));
        boolean r5 = r8 instanceof com.yy.hiyo.im.session.model.e0;
        if (r5 == false) goto L9;
    L21:
        r0.add(r1);
        if (r8.E() <= 0) goto L24;
        r0.add(r2);
    L24:
        if (r5 == false) goto L26;
    L27:
        r0.add(r3);
    L28:
        return r0;
    L26:
        if ((r8 instanceof com.yy.hiyo.im.session.model.p) == false) goto L28;
    L9:
        if ((r8 instanceof ChannelEntranceSession) == true) goto L21;
        if ((r8 instanceof com.yy.hiyo.im.session.model.p) == true) goto L21;
        boolean r6 = r8 instanceof com.yy.hiyo.im.session.model.x;
        int r9 = r8.E();
        if (r6 == false) goto L17;
        if (r9 <= 0) goto L27;
        r0.add(r2);
        goto L27
    L17:
        if (r9 <= 0) goto L19;
        r0.add(r2);
        goto L28
    L19:
        return null;
    L5:
        r4 = R.string.btn_msg_stick_top;
        goto L6
    }

    public com.yy.framework.core.ui.dialog.popmenu.a u(final d0 r4) {
        return new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.button_delete), 4, new e(r4));
    }

    public ChatSession v(String r2) {
        com.yy.hiyo.im.session.h.a r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b(r2);
    }
}
