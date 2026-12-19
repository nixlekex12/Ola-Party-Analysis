package com.yy.hiyo.im.session.presenter;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.yy.hiyo.im.session.model.ChatSession;

/* JADX INFO: loaded from: classes8.dex */
public class m extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;
    private boolean g;

    public m() {
        this.d = new com.yy.hiyo.im.session.bean.f(1, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(18, com.yy.hiyo.im.session.bean.b.class, com.yy.hiyo.im.session.model.d.class);
        this.g = false;
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        if (com.yy.base.g.p == true) goto L7;
        this.g = true;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.i, this);
        return;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void a() {
        this.g = false;
        if (v("-11") == null) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_same_city_enter_show"));
        return;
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
        if ((r2 instanceof com.yy.hiyo.im.session.model.d) == true) goto L5;
    L7:
        super.j(r2, r3, r4, r5);
        return;
    L5:
        if ((r2.q() instanceof com.yy.hiyo.im.session.bean.b) == false) goto L7;
        com.yy.hiyo.im.session.bean.b r6 = (com.yy.hiyo.im.session.bean.b) r2.q();
        Message r7 = Message.obtain();
        Bundle r8 = new Bundle();
        r8.putString("city", r6.a);
        r8.putBoolean("isFromList", false);
        r8.putInt("source", 1);
        r7.setData(r8);
        r7.what = com.yy.appbase.a.C0726a.j;
        com.yy.framework.core.v.r().v(r7);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "IM_same_city_enter_show"));
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a == com.yy.framework.core.e.i) goto L6;
        return;
    L6:
        if (this.g == false) goto L11;
        this.g = false;
        return;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void onShow() {
    }
}
