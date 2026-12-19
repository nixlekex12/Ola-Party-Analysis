package com.yy.appbase.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.facebook.ads.AdError;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SweepAnimLayout extends YYFrameLayout {
    private boolean a;
    private int b;
    private int c;
    private int d;

    @Nullable
    private Drawable f;
    private int g;
    private int h;
    private int i;

    @Nullable
    private Animator j;
    private boolean k;
    private boolean l;
    private ImageView m;

    @NotNull
    private final j n;

    @NotNull
    private final Path o;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ SweepAnimLayout a;

        a(SweepAnimLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            ImageView r3 = SweepAnimLayout.hc(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("sweepImageView");
            r3 = null;
        L5:
            r3.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            ImageView r3 = SweepAnimLayout.hc(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("sweepImageView");
            r3 = null;
        L5:
            r3.setVisibility(0);
        }
    }

    public SweepAnimLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public SweepAnimLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SweepAnimLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.b = 500;
        this.c = AdError.SERVER_ERROR_CODE;
        this.d = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.g = -2;
        this.h = -2;
        this.n = k.a(LazyThreadSafetyMode.NONE, new SweepAnimLayout$sweepTimer$2(this));
        this.o = new Path();
        if (r2 == null) goto L5;
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.sweepDelay, R.attr.sweepDuration, R.attr.sweepImageHeight, R.attr.sweepImageSrc, R.attr.sweepImageWidth, R.attr.sweepInterval, R.attr.sweepLayoutRadius});
    L6:
        if (r5 == null) goto L8;
        this.b = r5.getInteger(1, this.b);
        this.c = r5.getInteger(0, this.c);
        this.d = r5.getInteger(5, this.d);
        this.i = r5.getDimensionPixelSize(6, this.i);
        this.g = r5.getDimensionPixelSize(4, this.g);
        this.h = r5.getDimensionPixelSize(2, this.h);
        this.f = r5.getDrawable(3);
        pc();
    L8:
        if (r5 == null) goto L11;
        r5.recycle();
        return;
    L11:
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void Ac() {
        getSweepTimer().e();
        this.k = false;
    }

    public static final /* synthetic */ int gc(SweepAnimLayout r0) {
        return r0.c;
    }

    private final SweepTimer getSweepTimer() {
        return (SweepTimer) this.n.getValue();
    }

    public static final /* synthetic */ ImageView hc(SweepAnimLayout r0) {
        return r0.m;
    }

    public static final /* synthetic */ int jc(SweepAnimLayout r0) {
        return r0.d;
    }

    public static final /* synthetic */ void lc(SweepAnimLayout r0) {
        r0.wc();
    }

    private final Animator mc() {
        ImageView r0 = this.m;
        ImageView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("sweepImageView");
        r0 = null;
    L5:
        float r2 = -r0.getMeasuredWidth();
        float r3 = getMeasuredWidth();
        ImageView r4 = this.m;
        if (r4 != null) goto L8;
        Intrinsics.x("sweepImageView");
        r4 = null;
    L8:
        ObjectAnimator r5 = g.b(r4, "translationX", new float[]{r2, r3});
        AnimatorSet r6 = com.yy.base.ani.f.a();
        r6.playTogether(new Animator[]{r5});
        r6.setDuration(this.b);
        ImageView r7 = this.m;
        if (r7 != null) goto L11;
        Intrinsics.x("sweepImageView");
    L12:
        com.yy.base.ani.a.c(r6, r1, "");
        r6.addListener(new a(this));
        Intrinsics.checkNotNullExpressionValue(r6, "obtainAnimatorSet().appl…\n            })\n        }");
        return r6;
    L11:
        r1 = r7;
        goto L12
    }

    private final void pc() {
        YYImageView r0 = new YYImageView(getContext());
        r0.setImageDrawable(this.f);
        r0.setVisibility(4);
        this.m = r0;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(this.g, this.h);
        r1.gravity = 16;
        View r2 = this.m;
        if (r2 != null) goto L5;
        Intrinsics.x("sweepImageView");
        r2 = null;
    L5:
        addView(r2, r1);
    }

    private final void wc() {
        Animator r0 = this.j;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    private final void xc() {
        getSweepTimer().d();
        this.k = true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        r2.save();
        r2.clipPath(this.o);
        super.dispatchDraw(r2);
        r2.restore();
    }

    public final int getImageHeight() {
        return this.h;
    }

    public final int getImageWidth() {
        return this.g;
    }

    public final int getLayoutRadius() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l = true;
        if (this.a == false) goto L6;
        xc();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.k == false) goto L5;
        Ac();
    L5:
        this.l = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ImageView r0 = this.m;
        if (r0 != null) goto L5;
        Intrinsics.x("sweepImageView");
        r0 = null;
    L5:
        r0.bringToFront();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        super.onSizeChanged(r2, r3, r4, r5);
        this.o.reset();
        Path r6 = this.o;
        RectF r7 = new RectF(0.0f, 0.0f, r2, r3);
        int r8 = this.i;
        r6.addRoundRect(r7, r8, r8, Path.Direction.CW);
        this.j = mc();
    }

    public final void qc() {
        this.a = false;
        if (this.k == false) goto L6;
        Ac();
        return;
    }

    public final void setImageHeight(int r1) {
        this.h = r1;
    }

    public final void setImageSrc(@DrawableRes int r1) {
        this.f = x0.e(r1);
    }

    public final void setImageWidth(int r1) {
        this.g = r1;
    }

    public final void setLayoutRadius(int r1) {
        this.i = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L5;
        return;
    L5:
        if (this.m != null) goto L9;
        Intrinsics.x("sweepImageView");
        return;
    }

    public final void uc() {
        this.a = true;
        if (this.k == false) goto L5;
        return;
    L5:
        if (this.l == false) goto L9;
        xc();
        return;
    }
}
