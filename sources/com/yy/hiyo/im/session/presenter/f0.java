package com.yy.hiyo.im.session.presenter;

import com.yy.hiyo.im.session.model.ChatSession;

/* JADX INFO: loaded from: classes8.dex */
public class f0 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;

    public f0() {
        this.d = new com.yy.hiyo.im.session.bean.f(1, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(8, com.yy.hiyo.im.session.model.s.class, com.yy.hiyo.im.session.model.r.class);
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

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r1) {
    }
}
