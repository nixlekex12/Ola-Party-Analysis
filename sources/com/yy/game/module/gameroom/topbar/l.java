package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.p0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class l extends f {
    private RelativeLayout b;
    private h c;
    private BaseInfoView d;
    private BaseInfoView e;
    private YYImageView f;
    private YYImageView g;
    private YYImageView h;
    private boolean i;
    private boolean j;

    class a implements View.OnClickListener {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.a.d();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ l a;

        b(l r1) {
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

    class c implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ l b;

        c(l r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ l b;

        d(l r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    public l(h r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public View a(Context r9) {
        if (this.b != null) goto L22;
        this.b = new YYRelativeLayout(r9);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        new RelativeLayout.LayoutParams(-2, -2);
        this.b.setLayoutParams(r0);
        int r1 = x0.d(R.dimen.game_icon_size);
        int r2 = x0.d(R.dimen.game_back_left_margin);
        int r4 = r1 - w0.d(5.0f);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(r4, r4);
        YYImageView r6 = new YYImageView(r9);
        this.f = r6;
        r6.setId(R.id.top_bar_back);
        this.f.setContentDescription("back");
        if (e0.i() == false) goto L7;
        r5.setMargins(0, 0, r2, 0);
    L8:
        r5.addRule(15);
        r5.addRule(20);
        r5.addRule(9);
        this.f.setImageDrawable(x0.e(R.drawable.nav_back_round_white));
        this.f.setLayoutParams(r5);
        this.b.addView(this.f);
        this.f.setOnClickListener(new a(this));
        int r7 = x0.d(R.dimen.game_left_user_left_margin);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        this.d = new LeftUserInfoView(r9, this.c);
        YYImageView r10 = new YYImageView(r9);
        this.g = r10;
        r10.setId(R.id.top_bar_mic);
        if (e0.i() == false) goto L11;
        YYImageView r11 = this.g;
    L12:
        r8.addRule(1, r11.getId());
        r8.addRule(15);
        r8.setMargins(r7, 0, 0, 0);
        this.d.setLayoutParams(r8);
        this.b.addView(this.d);
        YYImageView r12 = new YYImageView(r9);
        this.h = r12;
        r12.setId(R.id.game_center_logo);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-2, -2);
        r13.addRule(13);
        this.h.setImageDrawable(x0.e(R.drawable.game_small_logo));
        this.h.setLayoutParams(r13);
        this.b.addView(this.h);
        int r14 = x0.d(R.dimen.game_mic_right_margin);
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(r1, r1);
        if (e0.i() == false) goto L15;
        r15.setMargins(r14, 0, 0, 0);
    L16:
        r15.addRule(21);
        r15.addRule(11);
        r15.addRule(15);
        this.g.setImageDrawable(x0.e(R.drawable.btn_mic_selector));
        this.g.setLayoutParams(r15);
        this.b.addView(this.g);
        this.g.setOnClickListener(new b(this));
        int r3 = x0.d(R.dimen.game_right_user_right_margin);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(-2, -2);
        this.e = new RightUserInfoView(r9, this.c);
        r16.setMargins(0, 0, r3, 0);
        if (e0.i() == false) goto L19;
        YYImageView r17 = this.f;
    L20:
        r16.addRule(0, r17.getId());
        r16.addRule(15);
        this.e.setLayoutParams(r16);
        this.b.addView(this.e);
        goto L22
    L19:
        r17 = this.g;
        goto L20
    L15:
        r15.setMargins(0, 0, r14, 0);
        goto L16
    L11:
        r11 = this.f;
        goto L12
    L7:
        r5.setMargins(r2, 0, 0, 0);
    L22:
        return this.b;
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public void b(boolean r2) {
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
    public void c(boolean r2) {
        YYImageView r0 = this.g;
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
        this.g.setActivated(r2);
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void e(boolean r2) {
        BaseInfoView r0 = this.d;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        r0.W();
        return;
    L6:
        r0.U();
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void f(long r4, boolean r6) {
        if (r4 != com.yy.appbase.account.b.n()) goto L9;
        this.i = r6;
        BaseInfoView r5 = this.d;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r6 == true) goto L13;
    L14:
        r5.T();
        return;
    L13:
        r5.V();
        return;
    L9:
        this.j = r6;
        r5 = this.e;
        if (r5 != null) goto L12;
        return;
    L12:
        if (r6 == false) goto L14;
        goto L13
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void g(String r2) {
        BaseInfoView r0 = this.d;
        if (r0 == null) goto L6;
        r0.Z(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void h(UserInfoKS r4) {
        this.d.b0(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        long r0 = r4.uid;
        this.d.setOnClickListener(new c(this, r0));
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void i(String r2) {
        BaseInfoView r0 = this.e;
        if (r0 == null) goto L6;
        r0.Z(r2);
        return;
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void j(UserInfoKS r4) {
        this.e.b0(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        long r0 = r4.uid;
        this.e.setOnClickListener(new d(this, r0));
    }

    @Override // com.yy.game.module.gameroom.topbar.f
    public void k(boolean r2) {
        BaseInfoView r0 = this.e;
        if (r0 == null) goto L12;
        if (r2 == true) goto L6;
    L10:
        r0.U();
        return;
    L6:
        if (this.j == false) goto L10;
        if (this.i == false) goto L10;
        r0.W();
        return;
    }
}
