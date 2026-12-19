package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.vG.pvs;
import com.bytedance.sdk.component.utils.Ju;

/* JADX INFO: loaded from: classes.dex */
public class SlideUpView extends RelativeLayout {
    private TextView Jd;
    private AnimatorSet Mxy;
    private TextView NB;
    private String Wyp;
    private ImageView icD;
    private ImageView pvs;
    private int qh;
    private AnimatorSet sUS;
    private AnimatorSet so;
    private ImageView vG;
    private AnimatorSet yiw;

    public SlideUpView(Context r2) {
        super(r2);
        this.sUS = new AnimatorSet();
        this.yiw = new AnimatorSet();
        this.so = new AnimatorSet();
        this.Mxy = new AnimatorSet();
        this.qh = 100;
        pvs(r2);
    }

    public SlideUpView(Context r2, String r3) {
        super(r2);
        this.sUS = new AnimatorSet();
        this.yiw = new AnimatorSet();
        this.so = new AnimatorSet();
        this.Mxy = new AnimatorSet();
        this.qh = 100;
        setClipChildren(false);
        this.Wyp = r3;
        pvs(r2);
    }

    static /* synthetic */ ImageView icD(SlideUpView r0) {
        return r0.vG;
    }

    static /* synthetic */ AnimatorSet pvs(SlideUpView r0) {
        return r0.sUS;
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.sUS;
    }

    public void icD() {
        AnimatorSet r0 = this.sUS;     // Catch: Exception -> L15
        if (r0 == null) goto L5;
        r0.cancel();     // Catch: Exception -> L15
    L5:
        AnimatorSet r1 = this.so;     // Catch: Exception -> L15
        if (r1 == null) goto L8;
        r1.cancel();     // Catch: Exception -> L15
    L8:
        AnimatorSet r2 = this.yiw;     // Catch: Exception -> L15
        if (r2 == null) goto L11;
        r2.cancel();     // Catch: Exception -> L15
    L11:
        AnimatorSet r3 = this.Mxy;     // Catch: Exception -> L15
        if (r3 == null) goto L20;
        r3.cancel();     // Catch: Exception -> L15
        return;
    L20:
        return;
    L15:
        e = move-exception;
        Ju.icD(e.getMessage());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        icD();
    }

    public void pvs() {
        vG();
        this.sUS.start();
        this.sUS.addListener(new AnonymousClass1(this));
    }

    protected void pvs(Context r5) {
        if (r5 != null) goto L5;
        r5 = Jd.pvs();
    L5:
        if ("5".equals(this.Wyp) == false) goto L7;
        addView(pvs.yiw(r5));
        this.qh = (int) (((double) this.qh) * 1.25d);
    L8:
        this.pvs = (ImageView) findViewById(2097610734);
        this.icD = (ImageView) findViewById(2097610735);
        this.Jd = (TextView) findViewById(2097610730);
        this.vG = (ImageView) findViewById(2097610733);
        this.NB = (TextView) findViewById(2097610731);
        return;
    L7:
        addView(pvs.sUS(r5));
        goto L8
    }

    public void setGuideText(String r2) {
        TextView r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void setSlideText(String r2) {
        if (this.NB != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L8;
        this.NB.setText("");
        return;
    L8:
        this.NB.setText(r2);
    }

    public void vG() {
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.pvs, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.pvs, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.pvs, "translationY", new float[]{0.0f, yiw.pvs(getContext(), -this.qh)});
        r5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator r6 = ValueAnimator.ofInt(new int[]{0, (int) yiw.pvs(getContext(), this.qh)});
        r6.addUpdateListener(new AnonymousClass2(this));
        r6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator r14 = ObjectAnimator.ofFloat(this.vG, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r11 = ObjectAnimator.ofFloat(this.vG, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r12 = ObjectAnimator.ofFloat(this.icD, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.icD, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.icD, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.icD, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.icD, "translationY", new float[]{0.0f, yiw.pvs(getContext(), -this.qh)});
        r2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.yiw.setDuration(50);
        this.Mxy.setDuration(1500);
        this.so.setDuration(50);
        this.yiw.playTogether(new Animator[]{r3, r4, r11});
        this.so.playTogether(new Animator[]{r1, r12, r10, r7, r14});
        this.Mxy.playTogether(new Animator[]{r5, r6, r2});
        this.sUS.playSequentially(new Animator[]{this.so, this.Mxy, this.yiw});
    }
}
