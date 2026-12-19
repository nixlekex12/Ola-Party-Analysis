package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class PressButtonInteractView extends FrameLayout {
    private AnimatorSet Jd;
    private boolean NB;
    private ImageView icD;
    private Context pvs;
    private SplashDiffuseView vG;

    public PressButtonInteractView(Context r2) {
        super(r2);
        this.NB = true;
        this.pvs = r2;
        this.Jd = new AnimatorSet();
        vG();
        Jd();
        post(new AnonymousClass1(this));
    }

    private void Jd() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.icD, "scaleX", new float[]{1.0f, 0.9f});
        r0.setDuration(800);
        r0.setRepeatMode(2);
        r0.setRepeatCount(-1);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.addListener(new AnonymousClass2(this));
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.icD, "scaleY", new float[]{1.0f, 0.9f});
        r5.setDuration(800);
        r5.setRepeatMode(2);
        r5.setRepeatCount(-1);
        r5.setInterpolator(new AccelerateDecelerateInterpolator());
        this.Jd.playTogether(new Animator[]{r0, r5});
    }

    static /* synthetic */ SplashDiffuseView icD(PressButtonInteractView r0) {
        return r0.vG;
    }

    static /* synthetic */ ImageView pvs(PressButtonInteractView r0) {
        return r0.icD;
    }

    static /* synthetic */ boolean pvs(PressButtonInteractView r0, boolean r1) {
        r0.NB = r1;
        return r1;
    }

    private void vG() {
        this.vG = new SplashDiffuseView(this.pvs);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 40.0f), (int) yiw.pvs(this.pvs, 40.0f));
        r2.gravity = 8388627;
        addView(this.vG, r2);
        this.icD = new ImageView(this.pvs);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 62.0f), (int) yiw.pvs(this.pvs, 62.0f));
        r3.gravity = 16;
        this.icD.setImageResource(uc.Jd(this.pvs, "tt_splash_hand"));
        addView(this.icD, r3);
    }

    static /* synthetic */ boolean vG(PressButtonInteractView r0) {
        return r0.NB;
    }

    public void icD() {
        AnimatorSet r0 = this.Jd;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        SplashDiffuseView r1 = this.vG;
        if (r1 == null) goto L8;
        r1.icD();
    L8:
        ImageView r2 = this.icD;
        if (r2 == null) goto L12;
        r2.clearAnimation();
        return;
    }

    public void pvs() {
        this.Jd.start();
    }
}
