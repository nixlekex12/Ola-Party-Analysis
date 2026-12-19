package com.yy.hiyo.im.session.presenter;

import android.view.View;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.session.ImModuleData;
import com.yy.hiyo.im.session.model.ChatSession;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class t1 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;
    private com.yy.hiyo.game.service.protocol.d g;

    class a implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ t1 a;

        a(t1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2, int r3) {
            if (r3 != 0) goto L5;
            r1.getGameMode();
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2) {
        }
    }

    public t1() {
        this.d = new com.yy.hiyo.im.session.bean.f(1, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(4, com.yy.hiyo.im.session.model.g0.class, com.yy.hiyo.im.session.model.f0.class);
        this.g = new a(this);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.h, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.i, this);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).sx(this.g);
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@NotNull ChatSession r3) {
        if ((r3 instanceof com.yy.hiyo.im.session.model.e0) == true) goto L5;
        return 0;
    L5:
        return ((com.yy.hiyo.im.session.model.e0) r3).Q0();
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(ChatSession r1, View r2, int r3, int r4) {
        super.j(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        int r4 = r3.a;
        if (r4 != com.yy.hiyo.im.session.constant.b.h) goto L8;
        com.yy.base.event.kvo.e r5 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r5 instanceof ImModuleData) == false) goto L16;
        ((ImModuleData) r5).mStrangerSessionUnread.setSuperUnread(false);
        return;
    L16:
        return;
    L8:
        if (r4 != com.yy.hiyo.im.session.constant.b.i) goto L18;
        ChatSession r6 = v("-3");
        if ((r6 instanceof com.yy.hiyo.im.session.model.f0) == false) goto L19;
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r0 instanceof ImModuleData) == false) goto L14;
        r6.x0(((ImModuleData) r0).mStrangerSessionUnread.getCount());
    L14:
        this.b.q(r6);
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    protected void s(ChatSession r2) {
        this.b.c(r2.getSessionId());
    }
}
