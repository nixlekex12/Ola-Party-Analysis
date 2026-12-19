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
public class g extends f {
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
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            h r2 = this.a.a;
            if (r2 == null) goto L6;
            r2.d();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ g a;

        b(g r1) {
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
        final /* synthetic */ g b;

        c(g r1, long r2) {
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
        final /* synthetic */ g b;

        d(g r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    public g(h r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public View a(Context r10) {
        if (this.b != null) goto L6;
        this.b = new YYRelativeLayout(r10);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.setLayoutDirection(0);
        r0.setMargins(0, x0.d(R.dimen.hor_game_top_padding), 0, 0);
        this.b.setLayoutParams(r0);
        int r1 = x0.d(R.dimen.game_icon_size);
        int r3 = x0.d(R.dimen.game_back_left_margin);
        int r4 = r1 - w0.d(5.0f);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(r4, r4);
        YYImageView r6 = new YYImageView(r10);
        this.f = r6;
        r6.setId(R.id.top_bar_back);
        this.f.setContentDescription("back");
        r5.setMargins(r3, 0, 0, 0);
        this.f.setImageDrawable(x0.e(R.drawable.nav_back_round_white));
        this.f.setLayoutParams(r5);
        this.b.addView(this.f);
        this.f.setOnClickListener(new a(this));
        YYImageView r7 = new YYImageView(r10);
        this.h = r7;
        r7.setId(R.id.game_center_logo);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r8.addRule(13);
        this.h.setImageDrawable(x0.e(R.drawable.game_small_logo));
        this.h.setLayoutParams(r8);
        this.b.addView(this.h);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -2);
        LeftUserInfoView r11 = new LeftUserInfoView(r10, this.c);
        this.d = r11;
        r11.setNameTextMaxWidth(w0.d(115.0f));
        r9.addRule(1, this.f.getId());
        r9.addRule(15);
        r9.setMargins(0, 0, x0.d(R.dimen.game_left_margin_center), 0);
        this.d.setLayoutParams(r9);
        this.b.addView(this.d);
        int r12 = x0.d(R.dimen.game_mic_right_margin);
        YYImageView r13 = new YYImageView(r10);
        this.g = r13;
        r13.setId(R.id.top_bar_mic);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(r1, r1);
        r14.setMargins(0, 0, r12, 0);
        r14.addRule(11);
        r14.addRule(21);
        r14.addRule(15);
        this.g.setImageDrawable(x0.e(R.drawable.btn_mic_selector));
        this.g.setLayoutParams(r14);
        this.g.setOnClickListener(new b(this));
        this.b.addView(this.g);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, -2);
        RightUserInfoView r15 = new RightUserInfoView(r10, this.c);
        this.e = r15;
        r15.setNameTextMaxWidth(w0.d(115.0f));
        r2.setMargins(x0.d(R.dimen.game_left_margin_center), 0, 0, 0);
        r2.addRule(0, this.g.getId());
        r2.addRule(16, this.g.getId());
        r2.addRule(15);
        this.e.setLayoutParams(r2);
        this.b.addView(this.e);
    L6:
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
