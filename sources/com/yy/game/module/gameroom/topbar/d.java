package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.p0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class d extends f {
    private RelativeLayout b;
    private BaseInfoView c;
    private BaseInfoView d;
    private YYImageView e;
    private YYImageView f;

    class a implements View.OnClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.a.d();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (p0.a() == false) goto L5;
            return;
        L5:
            this.a.a.t2();
            if (r2.isSelected() == false) goto L9;
            r2.setSelected(false);
            return;
        }
    }

    public d(h r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public View a(Context r6) {
        if (this.b != null) goto L6;
        this.b = new YYRelativeLayout(r6);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        this.b.setLayoutParams(r0);
        int r1 = x0.d(R.dimen.game_icon_size);
        int r2 = w0.d(5.0f);
        int r3 = x0.d(R.dimen.game_back_left_margin);
        int r4 = r1 - r2;
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(r4, r4);
        YYImageView r7 = new YYImageView(r6);
        this.e = r7;
        r7.setId(R.id.top_bar_back);
        this.e.setContentDescription("back");
        r5.setMarginStart(r3);
        r5.addRule(15);
        r5.addRule(20);
        r5.addRule(9);
        this.e.setImageDrawable(x0.e(R.drawable.nav_back_round_white));
        this.e.setLayoutParams(r5);
        this.b.addView(this.e);
        this.e.setOnClickListener(new a(this));
        int r8 = x0.d(R.dimen.game_mic_right_margin);
        YYImageView r9 = new YYImageView(r6);
        this.f = r9;
        r9.setId(R.id.top_bar_mic);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(r1, r1);
        r10.setMarginEnd(r8);
        r10.addRule(11);
        r10.addRule(21);
        r10.addRule(15);
        this.f.setImageDrawable(x0.e(R.drawable.btn_mic_selector));
        this.f.setLayoutParams(r10);
        this.b.addView(this.f);
        this.f.setOnClickListener(new b(this));
    L6:
        return this.b;
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public void b(boolean r2) {
        YYImageView r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public void c(boolean r2) {
        YYImageView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public void d(boolean r2) {
        this.f.setActivated(r2);
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void e(boolean r2) {
        BaseInfoView r0 = this.c;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        r0.W();
        return;
    L6:
        r0.U();
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void f(long r1, boolean r3) {
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void g(String r2) {
        BaseInfoView r0 = this.c;
        if (r0 == null) goto L6;
        r0.Z(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void h(UserInfoKS r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void i(String r2) {
        BaseInfoView r0 = this.d;
        if (r0 == null) goto L6;
        r0.Z(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void j(UserInfoKS r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void k(boolean r2) {
        BaseInfoView r0 = this.d;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        r0.W();
        return;
    L6:
        r0.U();
        return;
    }
}
