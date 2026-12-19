package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageSwitcher;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.ResultGiftListView;
import com.yy.weight.span.ChainSpan;

/* JADX INFO: loaded from: classes7.dex */
public class u extends f {
    protected FrameLayout d;
    protected ImageSwitcher e;
    protected TextView f;
    protected TextView g;
    protected RelativeLayout h;
    protected TextView i;
    protected TextView j;
    protected TextView k;
    protected ResultGiftListView l;

    public u() {
    }

    public static /* synthetic */ void d(u r0, Spannable r1) {
        r0.f(r1);
    }

    private void e() {
        com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        RelativeLayout r1 = r0.getRootPanelView();
        LayoutInflater.from(r1.getContext()).inflate(R.layout.layout_bocai_result_panel_channel, r1);
        this.d = (FrameLayout) r1.findViewById(R.id.fl_avatar_container);
        this.e = (ImageSwitcher) r1.findViewById(R.id.switcher_avatar);
        this.g = (TextView) r1.findViewById(R.id.tv_avatar_leave_tips);
        this.f = (TextView) r1.findViewById(R.id.tv_nick);
        this.h = (RelativeLayout) r1.findViewById(R.id.rl_result_container);
        this.i = (TextView) r1.findViewById(R.id.tv_jackpot);
        this.j = (TextView) r1.findViewById(R.id.tv_gift_value);
        this.k = (TextView) r1.findViewById(R.id.tv_waitting_tips);
        this.l = (ResultGiftListView) r1.findViewById(R.id.view_result_gift_list);
        double r2 = w0.j(r1.getContext()) - w0.d(40.0f);
        this.f.setMaxWidth((int) (0.22d * r2));
        int r3 = (int) (r2 * 0.33d);
        this.j.setMaxWidth(r3);
        this.i.setMaxWidth(r3);
        g();
    }

    private /* synthetic */ void f(Spannable r2) {
        TextView r0 = this.j;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    private void i() {
        if (this.a != null) goto L5;
        return;
    L5:
        h();
        RelativeLayout r0 = this.a.getRootPanelView();
        r0.removeView(this.d);
        r0.removeView(this.f);
        r0.removeView(this.h);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.f, com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h
    public void a(com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r1) {
        i();
        super.a(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.f, com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.h
    public void b(com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.f r1) {
        super.b(r1);
        e();
    }

    protected void g() {
        this.e.setImageResource(R.drawable.ic_bocai_default_avatar);
        this.g.setVisibility(8);
        this.f.setText(R.string.short_title_bocai_readying);
        j(0);
        this.k.setText(R.string.short_title_bocai_wait_result);
        this.l.setVisibility(8);
    }

    protected void h() {
    }

    protected void j(int r6) {
        ChainSpan.L().append(x0.k(R.string.short_title_bocai_total_gift_value)).append(" ").w(String.valueOf(r6), new Object[]{new ForegroundColorSpan(com.yy.base.utils.i.e("#FAFF00"))}).append(" ").o(R.drawable.icon_diamond, com.yy.weight.span.d.a(w0.d(10.0f), w0.d(10.0f))).y(new t(this)).build();
    }
}
