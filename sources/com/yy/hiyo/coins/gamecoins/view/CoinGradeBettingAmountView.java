package com.yy.hiyo.coins.gamecoins.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.transition.AutoTransition;
import androidx.transition.x;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoinGradeBettingAmountView extends YYConstraintLayout implements com.yy.hiyo.coins.gamecoins.interfaces.a {

    @NotNull
    private final String d;

    @Nullable
    private SVGAImageView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYTextView j;
    private int k;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ CoinGradeBettingAmountView a;
        final /* synthetic */ int b;

        a(CoinGradeBettingAmountView r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            YYTextView r3 = CoinGradeBettingAmountView.y3(this.a);
            if (r3 == null) goto L7;
            r3.setText(String.valueOf(this.b));
            return;
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ CoinGradeBettingAmountView a;
        final /* synthetic */ int b;

        b(CoinGradeBettingAmountView r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            super.onAnimationEnd(r4);
            YYTextView r5 = CoinGradeBettingAmountView.z3(this.a);
            if (r5 == null) goto L7;
            r5.setText(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).aG(this.b));
            return;
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ CoinGradeBettingAmountView a;

        c(CoinGradeBettingAmountView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.d(CoinGradeBettingAmountView.w3(this.a), "load svga fail", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
            SVGAImageView r3 = CoinGradeBettingAmountView.v3(this.a);
            if (r3 == null) goto L6;
            r3.A();
            return;
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ CoinGradeBettingAmountView a;
        final /* synthetic */ int b;

        d(CoinGradeBettingAmountView r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            YYTextView r3 = CoinGradeBettingAmountView.y3(this.a);
            if (r3 == null) goto L6;
            r3.setText(String.valueOf(this.b));
        L6:
            CoinGradeBettingAmountView.B3(this.a);
        }
    }

    public CoinGradeBettingAmountView(@Nullable Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.d = "BettingAmountView";
        LayoutInflater.from(r2).inflate(R.layout.layout_coin_grade_bet_amount, this);
        setClipChildren(false);
        this.f = (SVGAImageView) findViewById(R.id.sv_big_coins);
        this.g = (YYTextView) findViewById(R.id.tv_amount);
        this.i = (YYTextView) findViewById(R.id.tv_coin_worth);
        this.j = (YYTextView) findViewById(R.id.tv_amount_fake);
        YYTextView r4 = this.g;
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.H(r4);
    L5:
        YYTextView r5 = this.j;
        if (r5 == null) goto L8;
        com.yy.weight.extensions.k.H(r5);
    L8:
        this.h = (YYTextView) findViewById(R.id.tv_tips);
        SVGAImageView r6 = this.f;
        if (r6 == null) goto L12;
        r6.setFillMode(SVGAImageView.FillMode.Forward);
    L12:
        SVGAImageView r7 = this.f;
        if (r7 == null) goto L16;
        r7.setClearsAfterStop(false);
    L16:
        SVGAImageView r8 = this.f;
        if (r8 == null) goto L20;
        r8.setLoops(1);
    L20:
        SVGAImageView r9 = this.f;
        if (r9 == null) goto L25;
        r9.setVisibility(0);
        return;
    }

    public static final /* synthetic */ void B3(CoinGradeBettingAmountView r0) {
        r0.K3();
    }

    private final boolean C3() {
        com.yy.hiyo.coins.base.a r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL().coinWorth;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.a() != true) goto L7;
        return true;
    }

    private final void D3(int r9) {
        ValueAnimator r2 = com.yy.base.ani.h.ofInt(new int[]{this.k, r9});
        r2.setDuration(700);
        r2.addListener(new a(this, r9));
        r2.addUpdateListener(new i(this));
        com.yy.base.ani.a.c(r2, this, "CoinGradeBettingAmountView_PlayNumber");
        r2.start();
        if (C3() == false) goto L6;
        com.yy.hiyo.coins.base.a r3 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL().coinWorth;
        Intrinsics.e(r3);
        float r4 = r3.b();
        com.yy.hiyo.coins.base.a r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL().coinWorth;
        Intrinsics.e(r0);
        final String r1 = r0.c();
        ValueAnimator r5 = com.yy.base.ani.h.ofFloat(new float[]{this.k * r4, r9 * r4});
        r5.setDuration(700);
        r5.addListener(new b(this, r9));
        r5.addUpdateListener(new j(this, r1));
        com.yy.base.ani.a.c(r5, this, "CoinGradeBettingAmountView_Worth");
        r5.start();
        return;
    }

    private static final void H3(CoinGradeBettingAmountView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "valueAnimator");
        YYTextView r3 = r1.g;
        if (r3 == null) goto L7;
        r3.setText(r2.getAnimatedValue().toString());
        return;
    }

    private static final void J3(CoinGradeBettingAmountView r3, String r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$symbol");
        Intrinsics.checkNotNullParameter(r5, "valueAnimator");
        NumberFormat r0 = NumberFormat.getNumberInstance();
        r0.setMaximumFractionDigits(2);
        YYTextView r6 = r3.i;
        if (r6 == null) goto L7;
        r6.setText("≈ " + r4 + ' ' + r0.format(r5.getAnimatedValue()));
        return;
    }

    private final void K3() {
        AutoTransition r0 = new AutoTransition();
        r0.r(300);
        x.a(this, r0);
        androidx.constraintlayout.widget.b r1 = new androidx.constraintlayout.widget.b();
        r1.l(this);
        r1.j(R.id.tv_amount, 4);
        r1.L(R.id.tv_coin_worth, 0);
        r1.d(this);
    }

    private static final void L3(int r1, CoinGradeBettingAmountView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 != 1) goto L5;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.appbase.c.a;
        String r0 = "coins_game_double_svga0";
    L18:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        r2.M3(r3);
        return;
    L5:
        if (r1 != 2) goto L7;
        r3 = com.yy.appbase.c.b;
        r0 = "coins_game_double_svga1";
        goto L18
    L7:
        if (r1 != 4) goto L9;
        r3 = com.yy.appbase.c.c;
        r0 = "coins_game_double_svga2";
        goto L18
    L9:
        if (r1 != 8) goto L11;
        r3 = com.yy.appbase.c.d;
        r0 = "coins_game_double_svga3";
        goto L18
    L11:
        if (r1 != 16) goto L20;
        r3 = com.yy.appbase.c.e;
        r0 = "coins_game_double_svga4";
        goto L18
    }

    private final void M3(com.yy.hiyo.dyres.inner.d r4) {
        DyResLoader.a.k(this.f, r4, new c(this));
    }

    private final void N3(int r4) {
        int r0 = this.k;
        if (r0 != 0) goto L9;
        if (r4 == r0) goto L9;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{r0, r4});
        r1.setDuration(700);
        if (C3() == false) goto L8;
        r1.addListener(new d(this, r4));
    L8:
        r1.addUpdateListener(new h(this));
        com.yy.base.ani.a.c(r1, this, "CoinGradeBettingAmountView_Bet");
        r1.start();
    L12:
        this.k = r4;
        return;
    L9:
        if (r0 == 0) goto L12;
        if (r4 == r0) goto L12;
        D3(r4);
        goto L12
    }

    private static final void O3(CoinGradeBettingAmountView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "va");
        YYTextView r3 = r1.g;
        if (r3 == null) goto L7;
        r3.setText(r2.getAnimatedValue().toString());
        return;
    }

    public static /* synthetic */ void r3(int r0, CoinGradeBettingAmountView r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void s3(CoinGradeBettingAmountView r0, String r1, ValueAnimator r2) {
        J3(r0, r1, r2);
    }

    public static /* synthetic */ void t3(CoinGradeBettingAmountView r0, ValueAnimator r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void u3(CoinGradeBettingAmountView r0, ValueAnimator r1) {
        O3(r0, r1);
    }

    public static final /* synthetic */ SVGAImageView v3(CoinGradeBettingAmountView r0) {
        return r0.f;
    }

    public static final /* synthetic */ String w3(CoinGradeBettingAmountView r0) {
        return r0.d;
    }

    public static final /* synthetic */ YYTextView y3(CoinGradeBettingAmountView r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYTextView z3(CoinGradeBettingAmountView r0) {
        return r0.i;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void L8(final int r4) {
        com.yy.base.taskexecutor.u.X(new g(r4, this), 800);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void N0() {
        setVisibility(4);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    @NotNull
    public View getAmountView() {
        SVGAImageView r0 = this.f;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void s9(int r3, int r4) {
        YYTextView r5 = this.h;
        if (r5 == null) goto L6;
        r5.setVisibility(4);
    L6:
        String r6 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).aG(r4).toString();
        YYTextView r0 = this.i;
        if (r0 == null) goto L10;
        r0.setText(r6);
    L10:
        N3(r4);
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.a
    public void u0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        YYTextView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        YYTextView r3 = this.h;
        if (r3 == null) goto L11;
        r3.setVisibility(0);
        return;
    }
}
