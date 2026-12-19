package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import com.live.party.R;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.BocaiLoadingBtnView;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends f {
    protected LinearLayout d;
    protected BocaiLoadingBtnView e;
    protected BocaiLoadingBtnView f;
    protected TextView g;
    protected TextSwitcher h;

    public a() {
    }

    private void d() {
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        RelativeLayout r1 = r0.getRootPanelView();
        LayoutInflater.from(r1.getContext()).inflate(R.layout.layout_bocai_prepare_panel_channel, r1);
        this.h = (TextSwitcher) r1.findViewById(R.id.switcher_rule);
        this.d = (LinearLayout) r1.findViewById(R.id.ll_btn_container);
        this.e = (BocaiLoadingBtnView) r1.findViewById(R.id.btn_ready);
        this.f = (BocaiLoadingBtnView) r1.findViewById(R.id.btn_start);
        this.g = (TextView) r1.findViewById(R.id.tv_tips);
        this.a.getPanelBgView().setImageResource(R.drawable.bg_bocai_prepare_panel);
        e();
    }

    private void g() {
        if (this.a != null) goto L5;
        return;
    L5:
        f();
        this.a.getPanelBgView().setImageResource(0);
        RelativeLayout r0 = this.a.getRootPanelView();
        r0.removeView(this.h);
        r0.removeView(this.g);
        r0.removeView(this.d);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.f, com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h
    public void a(com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r1) {
        g();
        super.a(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.f, com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h
    public void b(com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r1) {
        super.b(r1);
        d();
    }

    protected abstract void e();

    protected abstract void f();
}
