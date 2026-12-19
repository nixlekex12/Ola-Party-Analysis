package com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page;

import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.ui.view.game.view.BocaiLoadingBtnView;

/* JADX INFO: loaded from: classes7.dex */
public class e extends com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a {
    private CountDownTimer i;
    private b j;

    class a extends CountDownTimer {
        final /* synthetic */ e a;

        a(e r1, long r2, long r4) {
            this.a = r1;
            super(r2, r4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            e.k(this.a, null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r4) {
            TextView r0 = this.a.g;
            if (r0 == null) goto L6;
            r0.setText(x0.l(R.string.short_tips_bocai_ready_countdown, new Object[]{Integer.valueOf((int) (r4 / 1000))}));
            return;
        }
    }

    public interface b {
        void a();

        void b();
    }

    public e() {
    }

    public static /* synthetic */ void h(e r0, Boolean r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void i(e r0, Boolean r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void j(e r0, View r1) {
        r0.l(r1);
    }

    static /* synthetic */ CountDownTimer k(e r0, CountDownTimer r1) {
        r0.i = r1;
        return r1;
    }

    private /* synthetic */ void l(View r2) {
        if (this.j != null) goto L5;
        return;
    L5:
        WealthDataService r3 = WealthDataService.INSTANCE;
        Boolean r0 = r3.getWealthDataModel().f().f();
        if (r0 != null) goto L8;
    L10:
        Boolean r4 = r3.getWealthDataModel().k().f();
        if (r4 != null) goto L13;
    L15:
        this.j.a();
        return;
    L13:
        if (r4.booleanValue() == false) goto L15;
        this.j.b();
        return;
    L8:
        if (r0.booleanValue() == false) goto L10;
    }

    private /* synthetic */ void m(Boolean r2) {
        if (r2 != null) goto L4;
    L8:
        BocaiLoadingBtnView r3 = this.e;
        if (r3 == null) goto L14;
        int r0 = R.string.btn_bocai_ready;
    L11:
        r3.setText(r0);
        return;
    L14:
        return;
    L4:
        if (r2.booleanValue() == false) goto L8;
        r3 = this.e;
        if (r3 == null) goto L13;
        r0 = R.string.btn_bocai_cancel_ready;
        goto L11
    }

    private /* synthetic */ void n(Boolean r2) {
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

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a
    protected void e() {
        this.f.setVisibility(8);
        this.g.setTypeface(Typeface.defaultFromStyle(1));
        this.g.setTextSize(1, 15.0f);
        this.e.setOnClickListener(new com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.b(this));
        WealthDataService r0 = WealthDataService.INSTANCE;
        r0.getWealthDataModel().k().j(this.b, new c(this));
        r0.getWealthDataModel().f().j(this.b, new d(this));
        CountDownTimer r1 = this.i;
        if (r1 == null) goto L5;
        r1.cancel();
        this.i = null;
    L5:
        this.i = new a(this, 5200, 1000).start();
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.panel.page.a
    protected void f() {
        CountDownTimer r0 = this.i;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public void o(b r1) {
        this.j = r1;
    }
}
