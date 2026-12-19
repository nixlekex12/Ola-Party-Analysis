package com.yy.framework.core.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public class l extends YYRelativeLayout implements com.yy.framework.core.t, Animation.AnimationListener {
    public static final Interpolator mPopUpAnimInterpolator = null;
    private boolean isDimBg;
    private boolean keybackOnlyMe;
    private boolean mCanHideOutside;
    private boolean mCanKeyback;
    private View mContent;
    protected Context mContext;
    private boolean mEnableTouchThrough;
    protected Animation mHideAnim;
    private d mInterceptorBackKeyEventCallback;
    private boolean mIsKeyBackAnimateEnable;
    private boolean mIsShowing;
    protected e mListener;
    private boolean mOutHideAnim;
    protected Animation mShowAnim;
    private boolean mShowAnimating;
    protected e0 mWrapper;

    class a implements Interpolator {
        a() {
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

    class b implements Runnable {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setVisibility(0);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            int r4 = (int) (((Float) r3.getAnimatedValue()).floatValue() * 255.0f);
            this.a.setBackgroundColor(Color.argb(r4, 0, 0, 0));
        }
    }

    public interface d {
        boolean a();
    }

    public interface e {
        void N8(l r1, boolean r2);

        void Yd(l r1, boolean r2);

        void o9(l r1);

        void t3(l r1);

        void w5();
    }

    public static class f implements e {
        public f() {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void N8(l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void Yd(l r1, boolean r2) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void o9(l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public void t3(l r1) {
        }

        @Override // com.yy.framework.core.ui.l.e
        public /* synthetic */ void w5() {
            m.a(this);
        }
    }

    static {
        mPopUpAnimInterpolator = new a();
    }

    public l(Context r3) {
        super(r3);
        this.mShowAnim = createLeftShowAnimation();
        this.mHideAnim = createLeftHideAnimation();
        this.mIsShowing = false;
        this.mShowAnimating = false;
        this.mCanHideOutside = true;
        this.mCanKeyback = true;
        this.keybackOnlyMe = false;
        this.mEnableTouchThrough = false;
        this.mIsKeyBackAnimateEnable = true;
        this.mOutHideAnim = true;
        this.isDimBg = false;
        this.mContext = r3;
        init();
        setVisibility(4);
    }

    public static /* synthetic */ void S(l r0) {
        r0.lambda$onAnimationEnd$1();
    }

    public static /* synthetic */ void T(Drawable r0, int r1, ValueAnimator r2) {
        lambda$hide$0(r0, r1, r2);
    }

    private void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.5f});
    L6:
        r3.addUpdateListener(new c(this));
        com.yy.base.ani.a.c(r3, this, "DimBgPanel");
        r3.start();
        return;
    L5:
        r3 = com.yy.base.ani.h.ofFloat(new float[]{0.5f, 0.0f});
        goto L6
    }

    private void init() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.d, this);
    }

    private static /* synthetic */ void lambda$hide$0(Drawable r0, int r1, ValueAnimator r2) {
        r0.setAlpha(r1 - ((Integer) r2.getAnimatedValue()).intValue());
    }

    private /* synthetic */ void lambda$onAnimationEnd$1() {
        this.mWrapper.removeView(this);
    }

    public boolean canHideOutside() {
        return this.mCanHideOutside;
    }

    public boolean canKeyback() {
        return this.mCanKeyback;
    }

    public Animation createBottomHideAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        r1.setDuration(300);
        r1.setInterpolator(new DecelerateInterpolator());
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createBottomShowAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(mPopUpAnimInterpolator);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createLeftHideAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(mPopUpAnimInterpolator);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createLeftShowAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(mPopUpAnimInterpolator);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createRightHideAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(mPopUpAnimInterpolator);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createRightShowAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(mPopUpAnimInterpolator);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createTopHideAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        r1.setDuration(300);
        r1.setInterpolator(new DecelerateInterpolator());
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public Animation createTopShowAnimation() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        r1.setDuration(300);
        r1.setInterpolator(mPopUpAnimInterpolator);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this);
        return r0;
    }

    public void dimBackground(boolean r1) {
        showBlackMask(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        super.dispatchDraw(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        if (com.yy.base.g.f == true) goto L10;
        com.yy.base.logger.m.e("AbstractPanel", th);
        return;
    L10:
        throw new RuntimeException(th);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void hide(boolean r5) {
        if (this.mWrapper != null) goto L6;
        return;
    L6:
        if (this.mContent.getAnimation() == null) goto L8;
        this.mContent.getAnimation().cancel();
        this.mShowAnimating = false;
    L8:
        if (r5 == true) goto L13;
        ViewParent r0 = getParent();
        e0 r2 = this.mWrapper;
        if (r0 != r2) goto L13;
        if (r2 == null) goto L13;
        r2.removeView(this);
    L13:
        this.mIsShowing = false;
        onHide();
        e r1 = this.mListener;
        if (r1 == null) goto L16;
        r1.N8(this, r5);
    L16:
        if (r5 == false) goto L22;
        this.mContent.startAnimation(this.mHideAnim);
        final Drawable r6 = getBackground();
        if (r6 != null) goto L20;
        return;
    L20:
        if (getAlpha() >= 250.0f) goto L27;
        final int r3 = (int) getAlpha();
        ValueAnimator r4 = ValueAnimator.ofInt(new int[]{r3, 0});
        r4.addUpdateListener(new k(r6, r3));
        r4.start();
        return;
    L27:
        return;
    L22:
        setVisibility(8);
        onHidden();
        e r7 = this.mListener;
        if (r7 == null) goto L29;
        r7.o9(this);
        return;
    }

    public void hidePanelByOutSide() {
        e r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.w5();
        return;
    }

    public boolean isEnableTouchThrough() {
        return this.mEnableTouchThrough;
    }

    public boolean isIgnoreDispatchKeyEvent() {
        return this.mCanKeyback;
    }

    public boolean isInterceptorBackKeyEvent() {
        d r0 = this.mInterceptorBackKeyEventCallback;
        if (r0 != null) goto L5;
        return true;
    L5:
        return r0.a();
    }

    public boolean isKeyBackAnimateEnable() {
        return this.mIsKeyBackAnimateEnable;
    }

    public boolean isKeybackOnlyMe() {
        return this.keybackOnlyMe;
    }

    public boolean isOutHideAnim() {
        return this.mOutHideAnim;
    }

    public boolean isShowAnimating() {
        return this.mShowAnimating;
    }

    public boolean isShowing() {
        return this.mIsShowing;
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        if (r2.a != com.yy.framework.core.e.d) goto L6;
        hide(false);
        return;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation r2) {
        if (r2 != this.mHideAnim) goto L14;
        if (this.mShowAnimating == true) goto L10;
        ViewParent r3 = getParent();
        e0 r0 = this.mWrapper;
        if (r3 != r0) goto L10;
        if (r0 == null) goto L10;
        setVisibility(8);
        this.mWrapper.post(new j(this));
    L10:
        onHidden();
        e r4 = this.mListener;
        if (r4 == null) goto L18;
        r4.o9(this);
    L18:
        this.mContent.setAnimation(null);
        return;
    L14:
        if (r2 != this.mShowAnim) goto L18;
        this.mShowAnimating = false;
        onShown();
        e r5 = this.mListener;
        if (r5 == null) goto L18;
        r5.t3(this);
        goto L18
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation r1) {
    }

    protected void onHidden() {
        e0 r0 = this.mWrapper;
        if (r0 == null) goto L6;
        r0.o9(this);
        return;
    }

    protected void onHide() {
        if (this.isDimBg == false) goto L6;
        dimBg(false);
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    protected void onShow() {
        if (this.isDimBg == false) goto L6;
        dimBg(true);
        return;
    }

    protected void onShown() {
    }

    public void onTerminate() {
    }

    public void setCanHideOutside(boolean r1) {
        this.mCanHideOutside = r1;
    }

    public void setCanKeyback(boolean r1) {
        this.mCanKeyback = r1;
    }

    public void setContent(View r2) {
        setContent(r2, null);
    }

    public void setContent(View r2, RelativeLayout.LayoutParams r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getParent() == null) goto L7;
        ((ViewGroup) r2.getParent()).removeView(r2);
    L7:
        View r0 = this.mContent;
        if (r0 != null) goto L10;
    L12:
        this.mContent = r2;
        if (r3 == null) goto L15;
        addView(r2, r3);
        return;
    L15:
        addView(r2);
        return;
    L10:
        if (r0.getParent() == null) goto L12;
        removeViewInLayout(this.mContent);
        goto L12
    }

    public void setEnableTouchThrough(boolean r1) {
        this.mEnableTouchThrough = r1;
    }

    public void setHideAnim(Animation r3) {
        Animation r0 = this.mHideAnim;
        if (r0 == null) goto L5;
        r0.setAnimationListener(null);
    L5:
        this.mHideAnim = r3;
        r3.setFillAfter(true);
        this.mHideAnim.setAnimationListener(this);
    }

    public void setInterceptorBackKeyEventCallback(d r1) {
        this.mInterceptorBackKeyEventCallback = r1;
    }

    public void setKeyBackAnimateEnable(boolean r1) {
        this.mIsKeyBackAnimateEnable = r1;
    }

    public void setKeybackOnlyMe(boolean r1) {
        this.keybackOnlyMe = r1;
    }

    public void setListener(e r1) {
        this.mListener = r1;
    }

    public void setOutHideAnim(boolean r1) {
        this.mOutHideAnim = r1;
    }

    void setPanelLayer(e0 r1) {
        this.mWrapper = r1;
    }

    public void setShowAnim(Animation r3) {
        Animation r0 = this.mShowAnim;
        if (r0 == null) goto L5;
        r0.setAnimationListener(null);
    L5:
        this.mShowAnim = r3;
        r3.setFillAfter(true);
        this.mShowAnim.setAnimationListener(this);
    }

    protected void show(boolean r3) {
        if (this.mContent.getAnimation() == null) goto L6;
        this.mContent.getAnimation().cancel();
    L6:
        if (getParent() == null) goto L11;
        if (getParent() == this.mWrapper) goto L11;
        ((ViewGroup) getParent()).removeView(this);
    L11:
        if (getParent() != null) goto L13;
        this.mWrapper.addView(this);
    L13:
        onShow();
        this.mIsShowing = true;
        e r1 = this.mListener;
        if (r1 == null) goto L16;
        r1.Yd(this, r3);
    L16:
        if (r3 == false) goto L18;
        setVisibility(4);
        this.mShowAnimating = true;
        this.mContent.startAnimation(this.mShowAnim);
        postOnAnimationDelayed(new b(this), 32);
        return;
    L18:
        setVisibility(0);
        onShown();
        e r4 = this.mListener;
        if (r4 == null) goto L23;
        r4.t3(this);
        return;
    }

    public void showBlackMask(boolean r1) {
        this.isDimBg = r1;
    }

    public void terminate() {
        if (isShown() == false) goto L9;
        setVisibility(8);
        Animation r0 = this.mHideAnim;
        if (r0 == null) goto L7;
        r0.cancel();
    L7:
        onHidden();
        onTerminate();
        return;
    }

    void toggle(boolean r2) {
        if (isShowing() == false) goto L5;
        hide(r2);
        return;
    L5:
        show(r2);
    }
}
