package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class n1 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;

    public n1() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(3, ImMessageDBBean.class, com.yy.hiyo.im.session.model.w.class);
    }

    public static /* synthetic */ void D(n1 r0, ChatSession r1) {
        r0.H(r1);
    }

    public static /* synthetic */ void E(n1 r0, ChatSession r1) {
        r0.G(r1);
    }

    public static /* synthetic */ void F(ChatSession r0) {
        I(r0);
    }

    private /* synthetic */ void G(ChatSession r2) {
        s(r2);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r2.getSessionId());
    }

    private /* synthetic */ void H(ChatSession r1) {
        s(r1);
    }

    private static /* synthetic */ void I(ChatSession r3) {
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
    public void j(ChatSession r4, View r5, int r6, int r7) {
        super.j(r4, r5, r6, r7);
        long r8 = r4.getUid();
        if (r8 > 0) goto L6;
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r4.getSessionId());
        return;
    L6:
        com.yy.appbase.im.b r9 = new com.yy.appbase.im.b(r8, 4);
        if (ServiceManagerProxy.getService(com.yy.hiyo.im.r.class) == null) goto L10;
        ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).cJ(r9);
        return;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(final ChatSession r4, View r5, int r6, int r7) {
        ArrayList r8 = new ArrayList();
        u(new k1(this, r4));
        com.yy.framework.core.ui.dialog.popmenu.a r9 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_ignore), 4, new l1(this, r4));
        if (r4.Q() == false) goto L5;
        int r0 = R.string.btn_msg_cancel_stick_top;
    L6:
        com.yy.framework.core.ui.dialog.popmenu.a r10 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r0), 4, new m1(r4));
        if (r4.E() <= 0) goto L9;
        r8.add(r9);
    L9:
        r8.add(r10);
        A(r8);
        return;
    L5:
        r0 = R.string.btn_msg_stick_top;
        goto L6
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r1) {
    }
}
