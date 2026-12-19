package com.yy.hiyo.channel.component.divide;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.callback.f;
import com.yy.base.ani.g;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.r2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends YYConstraintLayout {

    @NotNull
    private final ViewGroup d;

    @NotNull
    private final Function0<Unit> f;

    @NotNull
    private r2 g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;

    @Nullable
    private AnimatorSet n;
    private final ValueAnimator o;
    private int p;

    @NotNull
    private final Animator.AnimatorListener q;

    @NotNull
    private final ValueAnimator.AnimatorUpdateListener r;

    public static final class a extends f {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            d.s3(this.a).start();
        }
    }

    public static final class b extends f {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationCancel(r2);
            d.t3(this.a);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            d.t3(this.a);
        }
    }

    public static final class c extends f {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            d.u3(this.a);
        }
    }

    public d(@NotNull Context r3, @NotNull ViewGroup r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "mLayer");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r3);
        this.d = r4;
        this.f = r5;
        r2 r6 = r2.c(LayoutInflater.from(r3), this, true);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(LayoutInflater.from(context), this, true)");
        this.g = r6;
        ValueAnimator r7 = h.ofInt(new int[]{0, 100});
        this.o = r7;
        c r8 = new c(this);
        this.q = r8;
        ValueAnimator.AnimatorUpdateListener r0 = new com.yy.hiyo.channel.component.divide.c(this);
        this.r = r0;
        this.h = com.yy.hiyo.highlight.util.a.c(60);
        this.i = com.yy.hiyo.highlight.util.a.c(20);
        r4.addView(this);
        r7.addListener(r8);
        r7.setDuration(500);
        r7.addUpdateListener(r0);
        v3();
    }

    private final void C3() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.setDuration(1000);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r2 = g.b(this, "translationX", new float[]{this.j});
        ObjectAnimator r1 = g.b(this, "translationY", new float[]{this.k});
        r0.play(r2).with(r1).with(g.b(this, "scaleX", new float[]{1.0f, 0.0f})).with(g.b(this, "scaleY", new float[]{1.0f, 0.0f}));
        r0.start();
        r0.addListener(new b(this));
    }

    private static final void D3(d r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animator");
        r1.g.c.setText(String.valueOf((int) (r1.p * r2.getAnimatedFraction())));
    }

    public static /* synthetic */ void r3(d r0, ValueAnimator r1) {
        D3(r0, r1);
    }

    public static final /* synthetic */ ValueAnimator s3(d r0) {
        return r0.o;
    }

    public static final /* synthetic */ void t3(d r0) {
        r0.y3();
    }

    public static final /* synthetic */ void u3(d r0) {
        r0.C3();
    }

    private final void v3() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.n = r0;
        com.yy.base.ani.a.c(r0, this, "");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(500);
        ObjectAnimator r2 = g.b(this, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r3 = g.b(this, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = g.b(this, "alpha", new float[]{0.0f, 1.0f});
        r1.play(r2).with(r3).with(r4);
        AnimatorSet r5 = this.n;
        Intrinsics.e(r5);
        r5.play(r1);
        AnimatorSet r6 = this.n;
        Intrinsics.e(r6);
        r6.addListener(new a(this));
    }

    private final void y3() {
        this.f.invoke();
        setScaleX(0.0f);
        setScaleY(0.0f);
        setAlpha(0.0f);
    }

    public final void B3(@NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "viewAnimDesParam");
        this.p = r3;
        this.h = (int) (this.g.c.getPaint().measureText(String.valueOf(r3)) + com.yy.hiyo.highlight.util.a.c(35));
        this.g.c.setText("0");
        w3(r2);
        z3();
    }

    @NotNull
    public final Function0<Unit> getCallback() {
        return this.f;
    }

    @NotNull
    public final ViewGroup getMLayer() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void w3(@NotNull com.yy.hiyo.wallet.base.revenue.gift.param.c r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        this.l = w0.j(getContext());
        this.m = w0.g(getContext());
        int r0 = (r4.c() + (r4.b() / 2)) - (this.h / 2);
        if (e0.i() == false) goto L5;
        r0 = -(this.l - ((r4.c() + (r4.b() / 2)) + (this.h / 2)));
    L5:
        this.j = r0;
        this.k = (r4.d() + (r4.a() / 2)) - (this.i / 2);
        if (e0.i() == false) goto L8;
        float r5 = -((this.l - this.h) - com.yy.hiyo.highlight.util.a.c(10));
    L9:
        setTranslationX(r5);
        setTranslationY((this.m - this.i) - com.yy.hiyo.highlight.util.a.c(70));
        return;
    L8:
        r5 = (this.l - this.h) - com.yy.hiyo.highlight.util.a.c(10);
        goto L9
    }

    public final void z3() {
        AnimatorSet r0 = this.n;
        Intrinsics.e(r0);
        r0.start();
    }
}
