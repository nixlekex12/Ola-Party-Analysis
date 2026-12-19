package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class CircleLongPressView extends FrameLayout {
    private TextView Jd;
    private RingProgressView NB;
    private ImageView icD;
    private Context pvs;
    private AnimatorSet sUS;
    private ImageView vG;

    public CircleLongPressView(Context r2) {
        super(r2);
        this.sUS = new AnimatorSet();
        this.pvs = r2;
        NB();
        sUS();
    }

    private void NB() {
        FrameLayout r0 = new FrameLayout(this.pvs);
        this.NB = new RingProgressView(this.pvs);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 95.0f), (int) yiw.pvs(this.pvs, 95.0f));
        r1.gravity = 17;
        r0.addView(this.NB, r1);
        ImageView r2 = new ImageView(this.pvs);
        this.icD = r2;
        r2.setImageResource(uc.Jd(this.pvs, "tt_interact_circle"));
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 75.0f), (int) yiw.pvs(this.pvs, 75.0f));
        r3.gravity = 17;
        r0.addView(this.icD, r3);
        ImageView r4 = new ImageView(this.pvs);
        this.vG = r4;
        r4.setImageResource(uc.Jd(this.pvs, "tt_interact_oval"));
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 63.0f), (int) yiw.pvs(this.pvs, 63.0f));
        r5.gravity = 17;
        r0.addView(this.vG, r5);
        addView(r0);
        TextView r6 = new TextView(this.pvs);
        this.Jd = r6;
        r6.setTextColor(-1);
        this.Jd.setMaxLines(1);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(-2, -2);
        r7.gravity = 81;
        addView(this.Jd, r7);
    }

    private void sUS() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "scaleX", new float[]{1.0f, 0.9f});
        r0.setRepeatCount(-1);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.setRepeatMode(2);
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.vG, "scaleY", new float[]{1.0f, 0.9f});
        r3.setRepeatCount(-1);
        r3.setRepeatMode(2);
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        this.sUS.setDuration(800);
        this.sUS.playTogether(new Animator[]{r0, r3});
    }

    public void Jd() {
        this.NB.icD();
        this.NB.vG();
    }

    public void icD() {
        this.sUS.cancel();
    }

    public void pvs() {
        this.sUS.start();
    }

    public void setGuideText(String r2) {
        this.Jd.setText(r2);
    }

    public void vG() {
        this.NB.pvs();
    }
}
