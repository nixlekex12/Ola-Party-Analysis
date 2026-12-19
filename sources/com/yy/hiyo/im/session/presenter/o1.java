package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.im.session.model.ChatSession;

/* JADX INFO: loaded from: classes8.dex */
public class o1 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;

    public o1() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(15, ImMessageDBBean.class, com.yy.hiyo.im.session.model.x.class);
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

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r1) {
    }
}
