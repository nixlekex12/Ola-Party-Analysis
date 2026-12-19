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
public class HandLongPressView extends FrameLayout {
    private AnimatorSet Jd;
    private boolean NB;
    private ImageView icD;
    private Context pvs;
    private TextView sUS;
    private CircleRippleView vG;

    public HandLongPressView(Context r2) {
        super(r2);
        this.NB = true;
        this.pvs = r2;
        this.Jd = new AnimatorSet();
        vG();
        Jd();
        post(new AnonymousClass1(this));
    }

    private void Jd() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.icD, "scaleX", new float[]{1.0f, 0.8f});
        r0.setDuration(1000);
        r0.setRepeatMode(2);
        r0.setRepeatCount(-1);
        r0.addListener(new AnonymousClass2(this));
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.icD, "scaleY", new float[]{1.0f, 0.8f});
        r5.setDuration(1000);
        r5.setRepeatMode(2);
        r5.setRepeatCount(-1);
        this.Jd.playTogether(new Animator[]{r0, r5});
    }

    static /* synthetic */ boolean Jd(HandLongPressView r0) {
        return r0.NB;
    }

    static /* synthetic */ CircleRippleView icD(HandLongPressView r0) {
        return r0.vG;
    }

    static /* synthetic */ ImageView pvs(HandLongPressView r0) {
        return r0.icD;
    }

    static /* synthetic */ boolean pvs(HandLongPressView r0, boolean r1) {
        r0.NB = r1;
        return r1;
    }

    static /* synthetic */ Context vG(HandLongPressView r0) {
        return r0.pvs;
    }

    private void vG() {
        this.vG = new CircleRippleView(this.pvs);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 80.0f), (int) yiw.pvs(this.pvs, 80.0f));
        r3.gravity = 8388659;
        r3.topMargin = (int) yiw.pvs(this.pvs, 20.0f);
        int r0 = (int) yiw.pvs(this.pvs, 20.0f);
        r3.leftMargin = r0;
        r3.setMarginStart(r0);
        r3.setMarginEnd(r3.rightMargin);
        addView(this.vG, r3);
        this.vG.pvs();
        this.icD = new ImageView(this.pvs);
        ViewGroup.LayoutParams r2 = new FrameLayout.LayoutParams((int) yiw.pvs(this.pvs, 80.0f), (int) yiw.pvs(this.pvs, 80.0f));
        this.icD.setImageResource(uc.Jd(this.pvs, "tt_splash_hand"));
        addView(this.icD, r2);
        TextView r1 = new TextView(this.pvs);
        this.sUS = r1;
        r1.setTextColor(-1);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, -2);
        r4.gravity = 81;
        r4.bottomMargin = (int) yiw.pvs(this.pvs, 10.0f);
        addView(this.sUS, r4);
    }

    public void icD() {
        AnimatorSet r0 = this.Jd;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        CircleRippleView r1 = this.vG;
        if (r1 == null) goto L9;
        r1.icD();
        return;
    }

    public void pvs() {
        this.Jd.start();
    }

    public void setGuideText(String r2) {
        this.sUS.setText(r2);
    }

    public void setGuideTextColor(int r2) {
        this.sUS.setTextColor(r2);
    }
}
