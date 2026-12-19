package com.yy.game.module.matchgame.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends com.yy.game.module.matchgame.ui.a {

    @NotNull
    private final com.yy.hiyo.game.framework.match.d O;
    private View P;
    private View Q;
    private SVGAImageView R;
    private SVGAImageView S;
    private SVGAImageView T;

    @NotNull
    private final TextPaint U;

    @Nullable
    private Animator V;

    @Nullable
    private Animator W;

    @Nullable
    private Animator a0;

    @Nullable
    private Animator b0;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ g a;
        final /* synthetic */ Context b;

        a(g r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            g.dd(this.a, com.yy.base.ani.e.a(this.b, R.animator.game_match_avatar_breath));
            Animator r5 = g.Uc(this.a);
            View r0 = null;
            if (r5 == null) goto L8;
            View r2 = g.Tc(this.a);
            if (r2 != null) goto L7;
            Intrinsics.x("myAvatarBg");
            r2 = null;
        L7:
            r5.setTarget(r2);
        L8:
            Animator r6 = g.Uc(this.a);
            View r3 = g.Tc(this.a);
            if (r3 != null) goto L11;
            Intrinsics.x("myAvatarBg");
        L12:
            com.yy.base.ani.a.c(r6, r0, "RankGameMatch_myBgAnim");
            Animator r7 = g.Uc(this.a);
            if (r7 == null) goto L16;
            r7.start();
            return;
        L16:
            return;
        L11:
            r0 = r3;
            goto L12
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ g a;
        final /* synthetic */ Context b;

        b(g r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            g.ed(this.a, com.yy.base.ani.e.a(this.b, R.animator.game_match_avatar_scale_in));
            Animator r5 = g.Yc(this.a);
            View r0 = null;
            if (r5 == null) goto L8;
            View r2 = g.Vc(this.a);
            if (r2 != null) goto L7;
            Intrinsics.x("otherAvatarBg");
            r2 = null;
        L7:
            r5.setTarget(r2);
        L8:
            Animator r6 = g.Yc(this.a);
            View r3 = g.Vc(this.a);
            if (r3 != null) goto L11;
            Intrinsics.x("otherAvatarBg");
        L12:
            com.yy.base.ani.a.c(r6, r0, "RankGameMatch_otherBgAnim");
            Animator r7 = g.Yc(this.a);
            if (r7 == null) goto L16;
            r7.start();
            return;
        L16:
            return;
        L11:
            r0 = r3;
            goto L12
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;

        public static final class a extends com.yy.framework.core.ui.svga.c {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                SVGAImageView r0 = g.Sc(this.a);
                if (r0 != null) goto L5;
                Intrinsics.x("bgSvgaView");
                r0 = null;
            L5:
                r0.H(1.0d, false);
            }
        }

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r3) {
            Intrinsics.checkNotNullParameter(r3, "svgaVideoEntity");
            SVGAImageView r4 = g.Sc(this.a);
            SVGAImageView r0 = null;
            if (r4 != null) goto L5;
            Intrinsics.x("bgSvgaView");
            r4 = null;
        L5:
            r4.A();
            SVGAImageView r5 = g.Sc(this.a);
            if (r5 != null) goto L8;
            Intrinsics.x("bgSvgaView");
        L9:
            r0.setCallback(new a(this.a));
            return;
        L8:
            r0 = r5;
            goto L9
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;

        public static final class a extends com.yy.framework.core.ui.svga.c {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                SVGAImageView r0 = g.bd(this.a);
                if (r0 != null) goto L5;
                Intrinsics.x("pkMatchedSvgaView");
                r0 = null;
            L5:
                r0.H(1.0d, false);
            }
        }

        d(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r13) {
            Intrinsics.checkNotNullParameter(r13, "svgaVideoEntity");
            String r2 = this.a.getMatchGameUICallbacks().l().getGname();
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            r0.q(new StaticLayout(r2, 0, r2.length(), g.cd(this.a), 0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false), "flag");
            com.opensource.svgaplayer.h r1 = new com.opensource.svgaplayer.h(r13, r0);
            SVGAImageView r14 = g.bd(this.a);
            SVGAImageView r3 = null;
            if (r14 != null) goto L5;
            Intrinsics.x("pkMatchedSvgaView");
            r14 = null;
        L5:
            r14.setImageDrawable(r1);
            SVGAImageView r15 = g.ad(this.a);
            if (r15 != null) goto L8;
            Intrinsics.x("pkIconSvgaView");
            r15 = null;
        L8:
            k.E(r15);
            SVGAImageView r16 = g.bd(this.a);
            if (r16 != null) goto L11;
            Intrinsics.x("pkMatchedSvgaView");
            r16 = null;
        L11:
            k.Y(r16);
            SVGAImageView r17 = g.bd(this.a);
            if (r17 != null) goto L14;
            Intrinsics.x("pkMatchedSvgaView");
            r17 = null;
        L14:
            r17.setCallback(new a(this.a));
            SVGAImageView r18 = g.bd(this.a);
            if (r18 != null) goto L17;
            Intrinsics.x("pkMatchedSvgaView");
            r18 = null;
        L17:
            r18.setLoops(1);
            SVGAImageView r19 = g.bd(this.a);
            if (r19 != null) goto L20;
            Intrinsics.x("pkMatchedSvgaView");
        L21:
            r3.A();
            return;
        L20:
            r3 = r19;
            goto L21
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ g a;
        final /* synthetic */ Context b;

        e(g r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r13) {
            Intrinsics.checkNotNullParameter(r13, "svgaVideoEntity");
            String r2 = this.a.getMatchGameUICallbacks().l().getGname();
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            r0.q(new StaticLayout(r2, 0, r2.length(), g.cd(this.a), 0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false), "flag");
            com.opensource.svgaplayer.h r1 = new com.opensource.svgaplayer.h(r13, r0);
            SVGAImageView r14 = g.ad(this.a);
            SVGAImageView r3 = null;
            if (r14 != null) goto L5;
            Intrinsics.x("pkIconSvgaView");
            r14 = null;
        L5:
            r14.setImageDrawable(r1);
            SVGAImageView r15 = g.ad(this.a);
            if (r15 != null) goto L8;
            Intrinsics.x("pkIconSvgaView");
            r15 = null;
        L8:
            r15.H(0.0d, false);
            Animator r16 = com.yy.base.ani.e.a(this.b, R.animator.game_match_pk_icon_scale);
            SVGAImageView r4 = g.ad(this.a);
            if (r4 != null) goto L11;
            Intrinsics.x("pkIconSvgaView");
        L12:
            r16.setTarget(r3);
            r16.start();
            return;
        L11:
            r3 = r4;
            goto L12
        }
    }

    public g(@Nullable Context r2, @NotNull com.yy.hiyo.game.framework.match.d r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "matchGameUICallbacks");
        super(r2, r3, r4);
        this.O = r3;
        TextPaint r5 = new TextPaint();
        r5.setColor(-1);
        r5.setTextSize(w0.n(11.0f));
        r5.setTypeface(Typeface.DEFAULT_BOLD);
        r5.density = getResources().getDisplayMetrics().density;
        this.U = r5;
    }

    public static final /* synthetic */ SVGAImageView Sc(g r0) {
        return r0.T;
    }

    public static final /* synthetic */ View Tc(g r0) {
        return r0.P;
    }

    public static final /* synthetic */ Animator Uc(g r0) {
        return r0.W;
    }

    public static final /* synthetic */ View Vc(g r0) {
        return r0.Q;
    }

    public static final /* synthetic */ Animator Yc(g r0) {
        return r0.b0;
    }

    public static final /* synthetic */ SVGAImageView ad(g r0) {
        return r0.S;
    }

    public static final /* synthetic */ SVGAImageView bd(g r0) {
        return r0.R;
    }

    public static final /* synthetic */ TextPaint cd(g r0) {
        return r0.U;
    }

    public static final /* synthetic */ void dd(g r0, Animator r1) {
        r0.W = r1;
    }

    public static final /* synthetic */ void ed(g r0, Animator r1) {
        r0.b0 = r1;
    }

    private final void gd(Context r5) {
        Animator r1 = com.yy.base.ani.e.a(r5, R.animator.game_match_avatar_scale_in);
        this.V = r1;
        if (r1 == null) goto L5;
        r1.addListener(new a(this, r5));
    L5:
        com.yy.base.ani.a.c(this.V, this.c, "RankGameMatch_myScaleIn");
        Animator r2 = this.V;
        if (r2 == null) goto L8;
        r2.setTarget(this.c);
    L8:
        Animator r3 = this.V;
        if (r3 == null) goto L11;
        r3.start();
    L11:
        Animator r0 = com.yy.base.ani.e.a(r5, R.animator.game_match_avatar_scale_in);
        this.a0 = r0;
        if (r0 == null) goto L14;
        r0.addListener(new b(this, r5));
    L14:
        com.yy.base.ani.a.c(this.a0, this.d, "RankGameMatch_otherScaleIn");
        Animator r6 = this.a0;
        if (r6 == null) goto L17;
        r6.setTarget(this.d);
    L17:
        Animator r7 = this.a0;
        if (r7 == null) goto L21;
        r7.start();
        return;
    }

    private final void hd() {
        SVGAImageView r0 = this.T;
        SVGAImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("bgSvgaView");
        r0 = null;
    L5:
        r0.setLoops(1);
        DyResLoader r2 = DyResLoader.a;
        SVGAImageView r3 = this.T;
        if (r3 != null) goto L8;
        Intrinsics.x("bgSvgaView");
    L9:
        com.yy.hiyo.dyres.inner.d r4 = com.yy.game.a.s;
        Intrinsics.checkNotNullExpressionValue(r4, "game_match_bg");
        r2.k(r1, r4, new c(this));
        return;
    L8:
        r1 = r3;
        goto L9
    }

    private final void id() {
        DyResLoader r0 = DyResLoader.a;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.dyres.inner.d r2 = com.yy.game.a.t;
        Intrinsics.checkNotNullExpressionValue(r2, "game_match_pk_icon");
        r0.j(r1, r2, new d(this));
    }

    private final void kd(Context r4) {
        DyResLoader r0 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.u;
        Intrinsics.checkNotNullExpressionValue(r1, "game_match_pk_icon_start");
        r0.j(r4, r1, new e(this, r4));
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void R0(int r4) {
        View r0 = this.b.findViewById(R.id.otherWinLayout);
        Intrinsics.checkNotNullExpressionValue(r0, "otherWinLayout");
        k.Y(r0);
        ((TextView) r0.findViewById(R.id.tv_win_count)).setText(x0.l(R.string.game_match_win_count_title, new Object[]{Integer.valueOf(r4)}));
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void T3() {
        mb();
        this.g.setVisibility(0);
        com.yy.hiyo.game.framework.match.d r0 = this.a;
        if (r0 != null) goto L5;
    L9:
        RoundImageView r1 = this.x;
        Intrinsics.checkNotNullExpressionValue(r1, "mPkTipIcon");
        k.J(r1);
        id();
        return;
    L5:
        if (r0.YF() == true) goto L9;
        YYImageView r2 = this.n;
        if (r2 == null) goto L9;
        r2.setVisibility(8);
        goto L9
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void createView(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super.createView(r6);
        TextView r0 = this.t;
        Intrinsics.checkNotNullExpressionValue(r0, "mTvGamePlayCount");
        k.E(r0);
        TextView r1 = this.o;
        Intrinsics.checkNotNullExpressionValue(r1, "mTvGameStatus");
        k.E(r1);
        TextView r2 = this.p;
        Intrinsics.checkNotNullExpressionValue(r2, "mTvTitle");
        k.E(r2);
        View r3 = this.c.findViewById(R.id.bg_view);
        Intrinsics.checkNotNullExpressionValue(r3, "mMineLayout.findViewById<View>(R.id.bg_view)");
        this.P = r3;
        View r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("myAvatarBg");
        r3 = null;
    L5:
        r3.setBackgroundResource(R.drawable.bg_game_match_avatar_my);
        View r5 = this.P;
        if (r5 != null) goto L8;
        Intrinsics.x("myAvatarBg");
        r5 = null;
    L8:
        k.Y(r5);
        View r7 = this.d.findViewById(R.id.bg_view);
        Intrinsics.checkNotNullExpressionValue(r7, "mOtherLayout.findViewById<View>(R.id.bg_view)");
        this.Q = r7;
        if (r7 != null) goto L11;
        Intrinsics.x("otherAvatarBg");
        r7 = null;
    L11:
        r7.setBackgroundResource(R.drawable.bg_game_match_avatar_other);
        View r8 = this.Q;
        if (r8 != null) goto L14;
        Intrinsics.x("otherAvatarBg");
    L15:
        k.Y(r4);
        View r9 = this.b.findViewById(R.id.svga_pk_icon_start);
        Intrinsics.checkNotNullExpressionValue(r9, "mRoot.findViewById(R.id.svga_pk_icon_start)");
        this.S = (SVGAImageView) r9;
        View r10 = this.b.findViewById(R.id.svga_pk_icon);
        Intrinsics.checkNotNullExpressionValue(r10, "mRoot.findViewById(R.id.svga_pk_icon)");
        this.R = (SVGAImageView) r10;
        View r11 = this.b.findViewById(R.id.svga_bg);
        Intrinsics.checkNotNullExpressionValue(r11, "mRoot.findViewById(R.id.svga_bg)");
        this.T = (SVGAImageView) r11;
        gd(r6);
        kd(r6);
        hd();
        RecycleImageView r12 = this.E;
        Intrinsics.checkNotNullExpressionValue(r12, "mBgImg");
        k.E(r12);
        return;
    L14:
        r4 = r8;
        goto L15
    }

    @Override // com.yy.game.module.matchgame.ui.a
    @NotNull
    protected com.yy.hiyo.dyres.inner.d getBgRes() {
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.game.framework.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "bg_support_rank_game");
        return r0;
    }

    @Override // com.yy.game.module.matchgame.ui.a
    protected int getLayoutId() {
        return R.layout.match_game_layout_support_rank;
    }

    @NotNull
    public final com.yy.hiyo.game.framework.match.d getMatchGameUICallbacks() {
        return this.O;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator r0 = this.a0;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        Animator r1 = this.V;
        if (r1 == null) goto L8;
        r1.cancel();
    L8:
        Animator r2 = this.W;
        if (r2 == null) goto L11;
        r2.cancel();
    L11:
        Animator r3 = this.b0;
        if (r3 == null) goto L15;
        r3.cancel();
        return;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public /* bridge */ /* synthetic */ void setMatchAnimEndListener(com.yy.base.callback.a r1) {
        com.yy.hiyo.game.framework.match.b.a(this, r1);
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void y0(int r4) {
        View r0 = this.b.findViewById(R.id.myWinLayout);
        Intrinsics.checkNotNullExpressionValue(r0, "myWinLayout");
        k.Y(r0);
        ((TextView) r0.findViewById(R.id.tv_win_count)).setText(x0.l(R.string.game_match_win_count_title, new Object[]{Integer.valueOf(r4)}));
    }
}
