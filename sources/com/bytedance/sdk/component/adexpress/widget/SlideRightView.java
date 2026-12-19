package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class SlideRightView extends FrameLayout {
    private ImageView Jd;
    private AnimatorSet Mxy;
    private TextView NB;
    private ImageView icD;
    private Context pvs;
    private AnimatorSet sUS;
    private AnimatorSet so;
    private ImageView vG;
    private AnimatorSet yiw;

    public SlideRightView(Context r2) {
        super(r2);
        this.sUS = new AnimatorSet();
        this.yiw = new AnimatorSet();
        this.so = new AnimatorSet();
        this.Mxy = new AnimatorSet();
        this.pvs = r2;
        vG();
    }

    static /* synthetic */ ImageView Jd(SlideRightView r0) {
        return r0.Jd;
    }

    private void Jd() {
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.icD, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.vG, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.vG, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.Jd, "alpha", new float[]{0.0f, 1.0f});
        this.so.setDuration(300);
        this.so.playTogether(new Animator[]{r1, r3, r5, r6});
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.icD, "translationX", new float[]{0.0f, yiw.pvs(getContext(), 90.0f)});
        r7.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator r8 = ValueAnimator.ofInt(new int[]{0, (int) yiw.pvs(getContext(), 90.0f)});
        r8.addUpdateListener(new AnonymousClass2(this));
        r8.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.vG, "translationX", new float[]{0.0f, yiw.pvs(getContext(), 90.0f)});
        r2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.Mxy.setDuration(1500);
        this.Mxy.playTogether(new Animator[]{r7, r8, r2});
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.icD, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r9 = ObjectAnimator.ofFloat(this.Jd, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.vG, "alpha", new float[]{1.0f, 0.0f});
        this.yiw.setDuration(50);
        this.yiw.playTogether(new Animator[]{r4, r9, r10});
        this.sUS.playSequentially(new Animator[]{this.so, this.Mxy, this.yiw});
    }

    static /* synthetic */ AnimatorSet NB(SlideRightView r0) {
        return r0.sUS;
    }

    static /* synthetic */ ImageView icD(SlideRightView r0) {
        return r0.vG;
    }

    static /* synthetic */ ImageView pvs(SlideRightView r0) {
        return r0.icD;
    }

    static /* synthetic */ Context vG(SlideRightView r0) {
        return r0.pvs;
    }

    private void vG() {
        ImageView r0 = new ImageView(this.pvs);
        this.Jd = r0;
        r0.setBackgroundResource(uc.Jd(this.pvs, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(0, -2);
        r1.gravity = 48;
        r1.leftMargin = (int) yiw.pvs(this.pvs, 30.0f);
        addView(this.Jd, r1);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView r2 = new ImageView(this.pvs);
        this.vG = r2;
        r2.setImageResource(uc.Jd(this.pvs, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 50.0f), (int) yiw.pvs(this.pvs, 50.0f));
        r3.gravity = 48;
        r3.leftMargin = (int) yiw.pvs(this.pvs, 30.0f);
        addView(this.vG, r3);
        ImageView r4 = new ImageView(this.pvs);
        this.icD = r4;
        r4.setImageResource(uc.Jd(this.pvs, "tt_splash_hand2"));
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 80.0f), (int) yiw.pvs(this.pvs, 80.0f));
        r5.gravity = 48;
        r5.leftMargin = (int) yiw.pvs(this.pvs, 30.0f);
        addView(this.icD, r5);
        TextView r6 = new TextView(this.pvs);
        this.NB = r6;
        r6.setTextColor(-1);
        this.NB.setSingleLine();
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(-2, -2);
        r7.gravity = 80;
        addView(this.NB, r7);
        post(new AnonymousClass1(this));
    }

    public void icD() {
        AnimatorSet r0 = this.sUS;     // Catch: Throwable -> L15
        if (r0 == null) goto L5;
        r0.cancel();     // Catch: Throwable -> L15
    L5:
        AnimatorSet r1 = this.so;     // Catch: Throwable -> L15
        if (r1 == null) goto L8;
        r1.cancel();     // Catch: Throwable -> L15
    L8:
        AnimatorSet r2 = this.Mxy;     // Catch: Throwable -> L15
        if (r2 == null) goto L11;
        r2.cancel();     // Catch: Throwable -> L15
    L11:
        AnimatorSet r3 = this.yiw;     // Catch: Throwable -> L15
        if (r3 == null) goto L18;
        r3.cancel();     // Catch: Throwable -> L15
        return;
    L18:
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
    }

    public void pvs() {
        Jd();
        this.sUS.start();
        this.sUS.addListener(new AnonymousClass3(this));
    }

    public void setGuideText(String r2) {
        this.NB.setText(r2);
    }
}
