package com.yy.hiyo.channel.plugins.bocai.ui.view.game;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.BocaiGamePanel;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {
    private b a;
    private c b;
    private FrameLayout c;
    private BocaiGamePanel d;

    public a(FrameLayout r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void a() {
        BocaiGamePanel r0 = this.d;
        if (r0 == null) goto L6;
        r0.i0();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void b(com.yy.hiyo.channel.plugins.bocai.data.bean.a r2, boolean r3) {
        BocaiGamePanel r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.h0(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void c(List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r2) {
        BocaiGamePanel r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.g0(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void d(c r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void destroy() {
        BocaiGamePanel r0 = this.d;
        if (r0 == null) goto L9;
        FrameLayout r1 = this.c;
        if (r1 == null) goto L7;
        r1.removeView(r0);
    L7:
        this.d.destroy();
        this.d = null;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void e(b r1) {
        this.a = r1;
    }

    public void f() {
        BocaiGamePanel r0 = this.d;
        if (r0 == null) goto L9;
        FrameLayout r1 = this.c;
        if (r1 == null) goto L7;
        r1.removeView(r0);
    L7:
        this.d.destroy();
        this.d = null;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void l1(int r1) {
        f();
        show(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.d
    public void show(int r5) {
        if (this.c != null) goto L6;
        return;
    L6:
        if (this.d != null) goto L13;
        BocaiGamePanel r0 = new BocaiGamePanel(this.c.getContext());
        this.d = r0;
        r0.setStatusListener(this.b);
        this.d.setContainerListener(this.a);
        if (this.d.getParent() != null) goto L10;
    L12:
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, w0.d(140.0f));
        int r2 = w0.d(10.0f);
        r1.leftMargin = r2;
        r1.rightMargin = r2;
        r1.setMarginStart(r2);
        r1.setMarginEnd(r2);
        this.c.addView(this.d, r1);
        goto L13
    L10:
        if ((this.d.getParent() instanceof ViewGroup) == false) goto L12;
        ((ViewGroup) this.d.getParent()).removeView(this.d);
    L13:
        WealthDataService r3 = WealthDataService.INSTANCE;
        com.yy.hiyo.channel.plugins.bocai.data.bean.d r4 = r3.getWealthDataModel().b();
        if (r4 != null) goto L16;
        this.d.setDimondConfig(0);
    L18:
        if (r5 == 2) goto L20;
        boolean r6 = r3.getWealthDataModel().o();
        this.d.setCloseVisibility(r6);
    L21:
        this.d.j0(r5);
        return;
    L20:
        this.d.setCloseVisibility(false);
        goto L21
    L16:
        this.d.setDimondConfig(r4.d());
        goto L18
    }
}
