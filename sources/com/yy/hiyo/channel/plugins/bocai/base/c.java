package com.yy.hiyo.channel.plugins.bocai.base;

import android.widget.FrameLayout;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.seat.WealthSeatPresenter;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c implements d {
    protected com.yy.hiyo.channel.plugins.bocai.ui.view.game.d a;
    protected com.yy.hiyo.channel.plugins.bocai.ui.view.rule.a b;
    protected com.yy.hiyo.channel.plugins.bocai.ui.view.history.d c;
    protected com.yy.hiyo.channel.plugins.bocai.seat.a d;
    protected com.yy.hiyo.channel.cbase.context.c e;
    private WealthSeatPresenter.c f;

    class a implements WealthSeatPresenter.c {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.seat.WealthSeatPresenter.c
        public void a() {
            com.yy.hiyo.channel.plugins.bocai.ui.view.game.d r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.seat.WealthSeatPresenter.c
        public void b(List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r2) {
            com.yy.hiyo.channel.plugins.bocai.ui.view.game.d r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.seat.WealthSeatPresenter.c
        public void c(com.yy.hiyo.channel.plugins.bocai.data.bean.a r2, boolean r3) {
            com.yy.hiyo.channel.plugins.bocai.ui.view.game.d r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }
    }

    public c(WealthSeatPresenter r2) {
        this.f = new a(this);
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void a(List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2, String r3) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.history.d r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void d1(com.yy.hiyo.channel.cbase.context.c r2, com.yy.hiyo.channel.cbase.tools.h r3) {
        com.yy.hiyo.channel.plugins.bocai.seat.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.d1(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void destroy() {
        com.yy.base.featurelog.d.b("FTWealth", "WealthViewManager destroy", new Object[0]);
        com.yy.hiyo.channel.plugins.bocai.seat.a r0 = this.d;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.d r1 = this.a;
        if (r1 == null) goto L9;
        r1.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void k1(List<Long> r2) {
        com.yy.hiyo.channel.plugins.bocai.seat.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.k1(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void l1(int r2) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.l1(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void m1(com.yy.hiyo.channel.cbase.context.c r2, FrameLayout r3, com.yy.hiyo.channel.plugins.voiceroom.b r4) {
        this.e = r2;
        this.a = new com.yy.hiyo.channel.plugins.bocai.ui.view.game.a(r3);
        this.b = new com.yy.hiyo.channel.plugins.bocai.ui.view.rule.c(r2);
        this.c = new com.yy.hiyo.channel.plugins.bocai.ui.view.history.c(r2);
        com.yy.hiyo.channel.plugins.bocai.seat.a r5 = this.d;
        if (r5 == null) goto L6;
        r5.he(r2);
        this.d.lc(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void n1() {
        com.yy.hiyo.channel.plugins.bocai.seat.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.E7(this.f);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void o1(List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r2, String r3, com.yy.hiyo.channel.plugins.bocai.ui.view.history.b.c r4) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.history.d r0 = this.c;
        if (r0 == null) goto L6;
        r0.b(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void p1() {
        com.yy.hiyo.channel.plugins.bocai.ui.view.other.a r0 = new com.yy.hiyo.channel.plugins.bocai.ui.view.other.a();
        this.e.getDialogLinkManager().x(r0);
        b.f(WealthDataService.INSTANCE.getWealthDataModel().i());
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void q1(com.yy.hiyo.channel.cbase.context.c r3) {
        com.yy.hiyo.channel.plugins.bocai.seat.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.Oe(r3, this.f);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public void r1() {
        com.yy.hiyo.channel.plugins.bocai.ui.view.rule.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.show();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.d
    public com.yy.hiyo.channel.plugins.bocai.ui.view.game.d s1() {
        return this.a;
    }
}
