package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.transition.AutoTransition;
import androidx.transition.x;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class GameCoinResultAvatarView extends GameResultAvatarView {
    YYTextView A;
    YYConstraintLayout B;
    YYTextView z;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ GameCoinResultAvatarView c;

        a(GameCoinResultAvatarView r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            this.c.l.setText(this.a);
            GameCoinResultAvatarView.v0(this.c, this.b);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ String a;
        final /* synthetic */ GameCoinResultAvatarView b;

        b(GameCoinResultAvatarView r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            this.b.l.setText(this.a + r4.getAnimatedValue().toString());
        }
    }

    public GameCoinResultAvatarView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    static /* synthetic */ void v0(GameCoinResultAvatarView r0, int r1) {
        r0.w0(r1);
    }

    private void w0(int r4) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class) == null) goto L8;
        String r5 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).aG(r4);
        if (p1.G(r5) == false) goto L9;
        this.z.setText(r5);
        AutoTransition r6 = new AutoTransition();
        r6.r(300);
        x.a(this, r6);
        androidx.constraintlayout.widget.b r7 = new androidx.constraintlayout.widget.b();
        r7.l(this.B);
        r7.j(R.id.tv_coins_change_num, 4);
        r7.j(R.id.tv_coins_change_num, 3);
        r7.n(R.id.tv_coins_change_num, 3, R.id.tv_coins_fake, 3);
        r7.L(R.id.tv_coin_worth, 0);
        r7.d(this.B);
        return;
    L9:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    protected void W() {
        super.W();
        this.z = (YYTextView) findViewById(R.id.tv_coin_worth);
        this.B = (YYConstraintLayout) findViewById(R.id.layout_coin_change);
        YYTextView r0 = (YYTextView) findViewById(R.id.tv_coins_fake);
        this.A = r0;
        FontUtils.FontType r1 = FontUtils.FontType.WenYueXinQingNianTi;
        r0.setTypeface(FontUtils.b(r1));
        this.z.setTypeface(FontUtils.b(r1));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    protected int getLayoutId() {
        return R.layout.game_coin_result_content_new;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    protected void j0(String r7) {
        String r2 = r7.substring(0, 2);
        int r3 = Math.abs(p1.V(r7));
        ValueAnimator r0 = com.yy.base.ani.h.ofInt(new int[]{0, r3});
        r0.setDuration(700);
        r0.addListener(new a(this, r7, r3));
        r0.addUpdateListener(new b(this, r2));
        com.yy.base.ani.a.c(r0, this, "");
        r0.start();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    public void k0(int r1, int r2, int r3, boolean r4) {
        super.k0(r1, r2, r3, r4);
        this.B.setVisibility(0);
        if (r4 == false) goto L6;
        if (r3 == 0) goto L6;
        this.l.setTextColor(-1);
        return;
    L6:
        this.B.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    public void q0(int r1, boolean r2) {
        super.q0(r1, r2);
        this.j.setBackgroundResource(R.drawable.game_coin_result_win_coin_bg);
        this.k.setTextColor(-8633067);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    public void r0(int r1, boolean r2) {
        super.r0(r1, r2);
        this.j.setBackgroundResource(R.drawable.game_coin_result_lose_coin_bg);
        this.k.setTextColor(-13421773);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    public void t0(int r1, boolean r2) {
        super.t0(r1, r2);
        this.j.setBackgroundResource(R.drawable.game_coin_result_win_coin_bg);
        this.k.setTextColor(-8633067);
    }
}
