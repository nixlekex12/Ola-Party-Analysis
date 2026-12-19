package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.BocaiLoadingBtnView;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class p extends com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a {
    private a i;
    private Runnable j;
    private int k;
    private List<String> l;

    public interface a {
        void I();

        void a();

        void b();
    }

    public p() {
        this.l = new LinkedList();
    }

    public static /* synthetic */ void h(p r0, Boolean r1) {
        r0.s(r1);
    }

    public static /* synthetic */ void i(p r0, View r1) {
        r0.v(r1);
    }

    public static /* synthetic */ void j(p r0, Boolean r1) {
        r0.r(r1);
    }

    public static /* synthetic */ void k(p r0, Boolean r1) {
        r0.q(r1);
    }

    public static /* synthetic */ void l(p r0, Boolean r1) {
        r0.t(r1);
    }

    public static /* synthetic */ void m(p r0) {
        r0.w();
    }

    public static /* synthetic */ void n(p r0, View r1) {
        r0.u(r1);
    }

    private void o() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        r0.getWealthDataModel().k().j(this.b, new k(this));
        r0.getWealthDataModel().f().j(this.b, new l(this));
        if (r0.getWealthDataModel().o() == false) goto L6;
        r0.getWealthDataModel().a().j(this.b, new m(this));
        r0.getWealthDataModel().l().j(this.b, new n(this));
        return;
    }

    private void p() {
        this.l.clear();
        this.l.addAll(z(x0.l(R.string.tips_bocai_rule_flipper, new Object[]{Integer.valueOf(WealthDataService.INSTANCE.getWealthDataModel().e())})));
        this.k = 0;
        x();
    }

    private /* synthetic */ void q(Boolean r2) {
        if (r2 != null) goto L4;
    L6:
        BocaiLoadingBtnView r3 = this.e;
        int r0 = R.string.btn_bocai_ready;
    L7:
        r3.setText(r0);
        return;
    L4:
        if (r2.booleanValue() == false) goto L6;
        r3 = this.e;
        r0 = R.string.btn_bocai_cancel_ready;
        goto L7
    }

    private /* synthetic */ void r(Boolean r2) {
        if (r2 != null) goto L4;
    L6:
        BocaiLoadingBtnView r3 = this.e;
        boolean r0 = false;
    L7:
        r3.setLoading(r0);
        return;
    L4:
        if (r2.booleanValue() == false) goto L6;
        r3 = this.e;
        r0 = true;
        goto L7
    }

    private /* synthetic */ void s(Boolean r2) {
        if ((this.f.getBackground() instanceof GradientDrawable) == false) goto L10;
        if (r2 != null) goto L6;
    L8:
        this.f.setBackgroundResource(R.drawable.shape_bocai_start_btn_diable);
        this.f.setTextColor(Color.parseColor("#4CFFFFFF"));
        return;
    L6:
        if (r2.booleanValue() == false) goto L8;
        this.f.setTextColor(-1);
        this.f.setBackgroundResource(R.drawable.shape_bocai_start_btn);
        return;
    }

    private /* synthetic */ void t(Boolean r2) {
        if (r2 != null) goto L4;
    L6:
        BocaiLoadingBtnView r3 = this.f;
        boolean r0 = false;
    L7:
        r3.setLoading(r0);
        return;
    L4:
        if (r2.booleanValue() == false) goto L6;
        r3 = this.f;
        r0 = true;
        goto L7
    }

    private /* synthetic */ void u(View r2) {
        if (this.i != null) goto L5;
        return;
    L5:
        WealthDataService r3 = WealthDataService.INSTANCE;
        Boolean r0 = r3.getWealthDataModel().f().f();
        if (r0 != null) goto L8;
    L10:
        Boolean r4 = r3.getWealthDataModel().k().f();
        if (r4 != null) goto L13;
    L15:
        this.i.a();
        return;
    L13:
        if (r4.booleanValue() == false) goto L15;
        this.i.b();
        return;
    L8:
        if (r0.booleanValue() == false) goto L10;
    }

    private /* synthetic */ void v(View r3) {
        if (this.i != null) goto L5;
        return;
    L5:
        WealthDataService r0 = WealthDataService.INSTANCE;
        Boolean r1 = r0.getWealthDataModel().l().f();
        if (r1 != null) goto L8;
    L10:
        Boolean r2 = r0.getWealthDataModel().a().f();
        if (r2 != null) goto L13;
    L15:
        ToastUtils.l(r3.getContext(), R.string.tips_bocai_not_enough_player);
        return;
    L13:
        if (r2.booleanValue() == false) goto L15;
        this.i.I();
        return;
    L8:
        if (r1.booleanValue() == false) goto L10;
    }

    private /* synthetic */ void w() {
        x();
    }

    private void x() {
        if (this.l.size() != 0) goto L5;
        return;
    L5:
        int r0 = this.k;
        if (r0 >= 0) goto L8;
        return;
    L8:
        if (r0 < this.l.size()) goto L11;
        return;
    L11:
        if (this.h != null) goto L13;
        return;
    L13:
        String r1 = this.l.get(this.k);
        this.h.setText(r1);
        this.k = (this.k + 1) % this.l.size();
        Runnable r2 = this.j;
        if (r2 == null) goto L16;
        com.yy.base.taskexecutor.u.Y(r2);
    L16:
        Runnable r3 = new o(this);
        this.j = r3;
        com.yy.base.taskexecutor.u.X(r3, 3000);
    }

    private List<String> z(String r14) {
        LinkedList r0 = new LinkedList();
        int r2 = 0;
        if ((this.h.getChildAt(0) instanceof TextView) == true) goto L5;
        return r0;
    L5:
        TextView r1 = (TextView) this.h.getChildAt(0);
        int r8 = w0.j(this.h.getContext()) - w0.d(60.0f);
        StaticLayout r3 = new StaticLayout(r14, r1.getPaint(), r8, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    L7:
        if (r2 >= r3.getLineCount()) goto L9;
        r0.add(r14.substring(r3.getLineStart(r2), r3.getLineEnd(r2)));
        r2 = r2 + 1;
        goto L7
    L9:
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a
    protected void e() {
        boolean r0 = WealthDataService.INSTANCE.getWealthDataModel().o();
        int r2 = 8;
        this.g.setVisibility(8);
        this.h.setVisibility(0);
        this.e.setVisibility(0);
        this.e.setOnClickListener(new i(this));
        BocaiLoadingBtnView r1 = this.f;
        if (r0 == false) goto L5;
        r2 = 0;
    L5:
        r1.setVisibility(r2);
        if (r0 == false) goto L8;
        this.f.setOnClickListener(new j(this));
    L8:
        p();
        o();
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a
    protected void f() {
        Runnable r0 = this.j;
        if (r0 == null) goto L5;
        com.yy.base.taskexecutor.u.Y(r0);
    L5:
        this.j = null;
    }

    public void y(a r1) {
        this.i = r1;
    }
}
