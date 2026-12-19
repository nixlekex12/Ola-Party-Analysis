package com.yy.hiyo.channel.component.base.ui.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import androidx.constraintlayout.widget.Constraints;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends YYConstraintLayout implements Animation.AnimationListener {
    protected static final Interpolator f = null;
    protected Context d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.base.ui.widget.a$a, reason: collision with other inner class name */
    class InterpolatorC1251a implements Interpolator {
        InterpolatorC1251a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r9) {
            double r2 = 1.0d;
            if (r9 == 1.0d) goto L7;
            r2 = ((-Math.pow(2.0d, r9 * (-10.0f))) + 1.0d) * 1.001d;
        L7:
            return (float) r2;
        }
    }

    static {
        f = new InterpolatorC1251a();
    }

    public a(Context r1) {
        super(r1);
        this.d = r1;
        u3();
    }

    private void u3() {
        setLayoutParams(new Constraints.LayoutParams(-1, -1));
        startAnimation(s3());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation r1) {
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) getParent()).removeView(this);
        return;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation r1) {
    }

    public Animation r3() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        r1.setDuration(300);
        r1.setInterpolator(new DecelerateInterpolator());
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation s3() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(f);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        return r0;
    }

    protected void t3() {
        startAnimation(r3());
    }
}
