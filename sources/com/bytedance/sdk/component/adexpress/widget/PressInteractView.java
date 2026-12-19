package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class PressInteractView extends FrameLayout {
    private AnimatorSet Jd;
    private boolean NB;
    private ImageView icD;
    private Context pvs;
    private TextView sUS;
    private SplashDiffuseView vG;

    public PressInteractView(Context r2) {
        super(r2);
        this.NB = true;
        this.pvs = r2;
        this.Jd = new AnimatorSet();
        vG();
        Jd();
        post(new AnonymousClass1(this));
    }

    private void Jd() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.icD, "scaleX", new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        r0.setDuration(600);
        r0.setRepeatMode(2);
        r0.setRepeatCount(-1);
        r0.addListener(new AnonymousClass2(this));
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.icD, "scaleY", new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        r1.setDuration(600);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        this.Jd.playTogether(new Animator[]{r0, r1});
    }

    static /* synthetic */ boolean Jd(PressInteractView r0) {
        return r0.NB;
    }

    static /* synthetic */ SplashDiffuseView icD(PressInteractView r0) {
        return r0.vG;
    }

    static /* synthetic */ Context pvs(PressInteractView r0) {
        return r0.pvs;
    }

    static /* synthetic */ boolean pvs(PressInteractView r0, boolean r1) {
        r0.NB = r1;
        return r1;
    }

    static /* synthetic */ ImageView vG(PressInteractView r0) {
        return r0.icD;
    }

    private void vG() {
        this.vG = new SplashDiffuseView(this.pvs);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 50.0f), (int) yiw.pvs(this.pvs, 50.0f));
        r2.gravity = 8388659;
        r2.topMargin = (int) yiw.pvs(this.pvs, 40.0f);
        int r0 = (int) yiw.pvs(this.pvs, 20.0f);
        r2.leftMargin = r0;
        r2.setMarginStart(r0);
        r2.setMarginEnd(r2.rightMargin);
        addView(this.vG, r2);
        this.icD = new ImageView(this.pvs);
        ViewGroup.LayoutParams r3 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 78.0f), (int) yiw.pvs(this.pvs, 78.0f));
        this.icD.setImageResource(uc.Jd(this.pvs, "tt_splash_hand"));
        addView(this.icD, r3);
        TextView r1 = new TextView(this.pvs);
        this.sUS = r1;
        r1.setTextColor(-1);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, -2);
        r4.gravity = 81;
        r4.bottomMargin = (int) yiw.pvs(this.pvs, 10.0f);
        addView(this.sUS, r4);
        this.sUS.setVisibility(8);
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

    public void setGuideText(String r3) {
        this.sUS.setVisibility(0);
        this.sUS.setText(r3);
    }

    public void setGuideTextColor(int r2) {
        this.sUS.setTextColor(r2);
    }
}
