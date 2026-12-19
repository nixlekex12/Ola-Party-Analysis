package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.p0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class c extends e {
    private RelativeLayout b;
    private YYImageView c;
    private YYImageView d;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.a.d();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ c a;

        b(c r1) {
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

    public c(h r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public View a(Context r7) {
        if (this.b != null) goto L6;
        this.b = new YYRelativeLayout(r7);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.setMargins(0, x0.d(R.dimen.ver_game_top_padding), 0, 0);
        this.b.setLayoutParams(r0);
        int r1 = x0.d(R.dimen.game_icon_size);
        int r2 = x0.d(R.dimen.game_back_left_margin);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(r1, r1);
        YYImageView r4 = new YYImageView(r7);
        this.c = r4;
        r4.setId(R.id.top_bar_back);
        this.c.setContentDescription("back");
        r3.setMargins(r2, 0, 0, 0);
        r3.addRule(15);
        this.c.setImageDrawable(x0.e(R.drawable.nav_back_round_white));
        this.c.setLayoutParams(r3);
        this.b.addView(this.c);
        this.c.setOnClickListener(new a(this));
        int r5 = x0.d(R.dimen.game_mic_right_margin);
        YYImageView r6 = new YYImageView(r7);
        this.d = r6;
        r6.setId(R.id.top_bar_mic);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(r1, r1);
        r8.setMargins(0, 0, r5, 0);
        r8.addRule(11);
        r8.addRule(15);
        this.d.setImageDrawable(x0.e(R.drawable.btn_mic_selector));
        this.d.setLayoutParams(r8);
        this.b.addView(this.d);
        this.d.setOnClickListener(new b(this));
    L6:
        return this.b;
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public void d(boolean r2) {
        this.d.setActivated(r2);
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void e(UserInfoKS r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void f(UserInfoKS r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void g(boolean r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void h(boolean r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void i(UserInfoKS r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void j(boolean r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void k(UserInfoKS r1) {
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void l(boolean r1) {
    }
}
