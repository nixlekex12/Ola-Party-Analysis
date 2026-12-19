package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel;

import android.content.Context;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.g;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.p;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.r;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class BocaiGamePanel extends YYRelativeLayout implements f {
    private FrameLayout a;
    private TextView b;
    private ImageView c;
    private ImageView d;
    private ImageView f;
    private ImageView g;
    private h h;
    private com.yy.hiyo.channel.plugins.bocai.ui.view.game.b i;
    private com.yy.hiyo.channel.plugins.bocai.ui.view.game.c j;
    private int k;

    class a implements p.a {
        final /* synthetic */ BocaiGamePanel a;

        a(BocaiGamePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.p.a
        public void I() {
            if (BocaiGamePanel.W(this.a) == null) goto L6;
            BocaiGamePanel.W(this.a).I();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.p.a
        public void a() {
            if (BocaiGamePanel.W(this.a) == null) goto L6;
            BocaiGamePanel.W(this.a).a();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.p.a
        public void b() {
            if (BocaiGamePanel.W(this.a) == null) goto L6;
            BocaiGamePanel.W(this.a).b();
            return;
        }
    }

    class b implements com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.e.b {
        final /* synthetic */ BocaiGamePanel a;

        b(BocaiGamePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.e.b
        public void a() {
            if (BocaiGamePanel.W(this.a) == null) goto L6;
            BocaiGamePanel.W(this.a).a();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.e.b
        public void b() {
            if (BocaiGamePanel.W(this.a) == null) goto L6;
            BocaiGamePanel.W(this.a).b();
            return;
        }
    }

    class c implements h0 {
        final /* synthetic */ BocaiGamePanel a;

        c(BocaiGamePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("FTWealthBocaiGamePanel", "取消 关闭游戏", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.l("FTWealthBocaiGamePanel", "确认 关闭游戏", new Object[0]);
            if (BocaiGamePanel.X(this.a) == null) goto L6;
            BocaiGamePanel.X(this.a).c();
            return;
        }
    }

    public BocaiGamePanel(Context r1) {
        super(r1);
        Z();
    }

    public BocaiGamePanel(Context r1, AttributeSet r2) {
        super(r1, r2);
        Z();
    }

    public BocaiGamePanel(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        Z();
    }

    public static /* synthetic */ void S(BocaiGamePanel r0, View r1) {
        r0.c0(r1);
    }

    public static /* synthetic */ void T(BocaiGamePanel r0, View r1) {
        r0.d0(r1);
    }

    public static /* synthetic */ void U(BocaiGamePanel r0, View r1) {
        r0.b0(r1);
    }

    public static /* synthetic */ void V(BocaiGamePanel r0, Spannable r1) {
        r0.f0(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.bocai.ui.view.game.c W(BocaiGamePanel r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.bocai.ui.view.game.b X(BocaiGamePanel r0) {
        return r0.i;
    }

    private void Y() {
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0.e().c(true).e(x0.k(R.string.short_tips_close_prepare)).d(new c(this)).a());
    }

    private void Z() {
        View.inflate(getContext(), R.layout.layout_bocai_base_game_panel_channel, this);
        this.a = (FrameLayout) findViewById(R.id.fl_bg_container);
        this.c = (ImageView) findViewById(R.id.iv_close);
        this.d = (ImageView) findViewById(R.id.iv_rule);
        this.f = (ImageView) findViewById(R.id.iv_record);
        this.g = (ImageView) findViewById(R.id.iv_panel_bg);
        this.b = (TextView) findViewById(R.id.tv_game_info);
        this.f.setOnClickListener(new com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.b(this));
        this.d.setOnClickListener(new com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.c(this));
        this.c.setOnClickListener(new d(this));
    }

    private /* synthetic */ void b0(View r1) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.b r2 = this.i;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    private /* synthetic */ void c0(View r1) {
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.b r2 = this.i;
        if (r2 == null) goto L6;
        r2.l();
        return;
    }

    private /* synthetic */ void d0(View r1) {
        Y();
    }

    private /* synthetic */ void f0(Spannable r2) {
        TextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void destroy() {
        h r0 = this.h;
        if (r0 == null) goto L6;
        r0.a(this);
        this.h = null;
        return;
    }

    public void g0(List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r6) {
        if (this.k == 2) goto L6;
        return;
    L6:
        if ((this.h instanceof r) == false) goto L14;
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L11;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r1 = r7.next();
        r0.add(new com.yy.hiyo.channel.plugins.bocai.data.bean.c(r1, WealthDataService.INSTANCE.getWealthDataModel().n(r1.f())));
        goto L9
    L11:
        ((r) this.h).w(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f
    public FrameLayout getBgContainer() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f
    public ImageView getPanelBgView() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f
    public RelativeLayout getRootPanelView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void h0(com.yy.hiyo.channel.plugins.bocai.data.bean.a r4, boolean r5) {
        if (this.k == 2) goto L5;
        return;
    L5:
        if (r4 != null) goto L9;
        com.yy.base.featurelog.d.b("FTWealth", "showGameResult null", new Object[0]);
        return;
    L9:
        if ((this.h instanceof r) == false) goto L11;
        boolean r0 = WealthDataService.INSTANCE.getWealthDataModel().n(r4.f());
        ((r) this.h).q(new com.yy.hiyo.channel.plugins.bocai.data.bean.c(r4, r0));
    L11:
        if (r5 == false) goto L14;
        u.X(new e(this), 1500);
        return;
    }

    public void i0() {
        if (this.k == 2) goto L5;
        return;
    L5:
        h r0 = this.h;
        if ((r0 instanceof r) == false) goto L9;
        ((r) r0).x();
        return;
    }

    public void j0(int r6) {
        if (r6 != this.k) goto L6;
        m.l("FTWealthBocaiGamePanel", "updateStatus, same status, status=%d", new Object[]{Integer.valueOf(r6)});
        return;
    L6:
        m.l("FTWealthBocaiGamePanel", "updateStatus, status=%d", new Object[]{Integer.valueOf(r6)});
        h r0 = this.h;
        if (r0 == null) goto L9;
        r0.a(this);
        this.h = null;
    L9:
        if (r6 != 1) goto L13;
        p r1 = new p();
        r1.y(new a(this));
        h r2 = r1;
    L11:
        this.h = r2;
    L24:
        h r3 = this.h;
        if (r3 == null) goto L27;
        r3.b(this);
    L27:
        this.k = r6;
        return;
    L13:
        if (r6 != 3) goto L16;
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.e r4 = new com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.e();
        r4.o(new b(this));
        r2 = r4;
        goto L11
    L16:
        if (r6 != 4) goto L19;
        r2 = new com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.u();
        goto L11
    L19:
        if (r6 != 2) goto L22;
        r r5 = new r();
        r5.v(WealthDataService.INSTANCE.getWealthDataModel().c().size());
        r2 = r5;
        goto L11
    L22:
        if (r6 != 5) goto L24;
        r2 = new g();
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setCloseVisibility(boolean r2) {
        if (r2 == false) goto L4;
        ImageView r3 = this.c;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.c;
        r0 = 8;
        goto L5
    }

    public void setContainerListener(com.yy.hiyo.channel.plugins.bocai.ui.view.game.b r1) {
        this.i = r1;
    }

    public void setDimondConfig(int r5) {
        ChainSpan.L().append(x0.k(R.string.short_title_bocai_name)).append(" ").w(String.valueOf(r5), new Object[]{new ForegroundColorSpan(i.e("#F8E71C"))}).o(R.drawable.icon_diamond_36, com.yy.weight.span.d.a(w0.d(12.0f), w0.d(12.0f))).y(new com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.a(this)).build();
    }

    public void setStatusListener(com.yy.hiyo.channel.plugins.bocai.ui.view.game.c r1) {
        this.j = r1;
    }
}
