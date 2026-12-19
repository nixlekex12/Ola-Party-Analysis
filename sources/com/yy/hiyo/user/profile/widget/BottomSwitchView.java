package com.yy.hiyo.user.profile.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.BounceInterpolator;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes9.dex */
public class BottomSwitchView extends YYImageView {
    private ValueAnimator d;
    private ValueAnimator f;
    private ValueAnimator g;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ BottomSwitchView a;

        a(BottomSwitchView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r4) {
            if (BottomSwitchView.h(this.a) != null) goto L5;
            return;
        L5:
            if (BottomSwitchView.h(this.a).isRunning() == true) goto L9;
            BottomSwitchView.h(this.a).setFloatValues(new float[]{this.a.getScaleX(), 1.0f});
            BottomSwitchView.h(this.a).start();
            BottomSwitchView.i(this.a, null);
            return;
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ BottomSwitchView a;

        b(BottomSwitchView r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            float r3 = ((Float) r2.getAnimatedValue()).floatValue();
            BottomSwitchView.j(this.a, r3);
        }
    }

    public BottomSwitchView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BottomSwitchView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ ValueAnimator h(BottomSwitchView r0) {
        return r0.g;
    }

    static /* synthetic */ ValueAnimator i(BottomSwitchView r0, ValueAnimator r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void j(BottomSwitchView r0, float r1) {
        r0.setScale(r1);
    }

    private ValueAnimator k(float r3, float r4, int r5, boolean r6) {
        ValueAnimator r7 = com.yy.base.ani.h.ofFloat(new float[]{r3, r4});
        r7.addUpdateListener(new b(this));
        r7.setDuration(r5);
        if (r6 == true) goto L5;
        r7.setInterpolator(new BounceInterpolator());
    L5:
        com.yy.base.ani.a.c(r7, this, "");
        return r7;
    }

    private void l(float r2, float r3, int r4) {
        ValueAnimator r5 = k(r2, r3, r4, true);
        this.d = r5;
        r5.addListener(new a(this));
        this.d.start();
    }

    private void m(float r2, float r3, int r4) {
        if (this.d == null) goto L9;
        this.f = k(r2, r3, r4, false);
        if (this.d.isRunning() == false) goto L7;
        this.g = this.f;
        return;
    L7:
        this.f.start();
        return;
    }

    private void setScale(float r2) {
        if (Float.isNaN(r2) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r2) == true) goto L10;
        setScaleX(r2);
        setScaleY(r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        if (isEnabled() == false) goto L16;
        if (isClickable() == false) goto L16;
        int r0 = r4.getAction() & r4.getActionMasked();
        if (r0 != 0) goto L9;
        l(getScaleX(), 0.8f, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        goto L16
    L9:
        if (r0 != 1) goto L11;
    L13:
        m(getScaleX(), 1.0f, 350);
        goto L16
    L11:
        if (r0 == 3) goto L13;
    L16:
        return super.onTouchEvent(r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r1) {
        super.setImageDrawable(r1);
    }
}
