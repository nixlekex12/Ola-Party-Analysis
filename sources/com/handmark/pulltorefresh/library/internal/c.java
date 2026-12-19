package com.handmark.pulltorefresh.library.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class c extends YYFrameLayout implements Animation.AnimationListener {
    private final Animation a;
    private final Animation b;
    private Animation c;
    private Animation d;
    private ImageView f;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PullToRefreshBase.Mode.values().length];
            a = r0;
            r0[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public c(Context r12, PullToRefreshBase.Mode r13) {
        super(r12);
        this.f = new YYImageView(r12);
        Drawable r0 = getResources().getDrawable(R.drawable.indicator_arrow);
        this.f.setImageDrawable(r0);
        int r1 = getResources().getDimensionPixelSize(R.dimen.indicator_internal_padding);
        this.f.setPadding(r1, r1, r1, r1);
        addView(this.f);
        if (a.a[r13.ordinal()] == 1) goto L5;
        int r14 = R.anim.slide_in_from_top;
        int r2 = R.anim.slide_out_to_top;
        setBackgroundResource(R.drawable.indicator_bg_top);
    L6:
        Animation r15 = AnimationUtils.loadAnimation(r12, r14);
        this.c = r15;
        r15.setAnimationListener(this);
        Animation r16 = AnimationUtils.loadAnimation(r12, r2);
        this.d = r16;
        r16.setAnimationListener(this);
        LinearInterpolator r17 = new LinearInterpolator();
        RotateAnimation r18 = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.a = r18;
        r18.setInterpolator(r17);
        r18.setDuration(150);
        r18.setFillAfter(true);
        RotateAnimation r19 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.b = r19;
        r19.setInterpolator(r17);
        r19.setDuration(150);
        r19.setFillAfter(true);
        return;
    L5:
        r14 = R.anim.slide_in_from_bottom;
        setBackgroundResource(R.drawable.indicator_bg_bottom);
        this.f.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix r3 = new Matrix();
        r3.setRotate(180.0f, r0.getIntrinsicWidth() / 2.0f, r0.getIntrinsicHeight() / 2.0f);
        this.f.setImageMatrix(r3);
        r2 = R.anim.slide_out_to_bottom;
        goto L6
    }

    public final boolean gc() {
        Animation r0 = getAnimation();
        if (r0 == null) goto L10;
        if (this.c == r0) goto L14;
        return false;
    L14:
        return true;
    L10:
        if (getVisibility() == 0) goto L15;
        return false;
    L15:
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc() {
        this.f.startAnimation(this.b);
    }

    public void hide() {
        startAnimation(this.d);
    }

    public void jc() {
        this.f.startAnimation(this.a);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation r2) {
        if (r2 != this.d) goto L7;
        this.f.clearAnimation();
        int r3 = 8;
    L5:
        setVisibility(r3);
    L9:
        clearAnimation();
        return;
    L7:
        if (r2 != this.c) goto L9;
        r3 = 0;
        goto L5
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation r1) {
        setVisibility(0);
    }

    public void show() {
        this.f.clearAnimation();
        startAnimation(this.c);
    }
}
