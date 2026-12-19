package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class BluePressInteractView extends FrameLayout {
    private View Jd;
    private int Mxy;
    private View NB;
    private Context Wyp;
    private ObjectAnimator icD;
    private AnimatorSet pvs;
    private View sUS;
    private int so;
    private boolean vG;
    private ImageView yiw;

    public BluePressInteractView(Context r2, int r3, int r4) {
        super(r2);
        this.pvs = new AnimatorSet();
        this.so = r3;
        this.Mxy = r4;
        this.Wyp = r2;
        vG();
        Jd();
    }

    private void Jd() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.Jd, "scaleX", new float[]{1.0f, 2.0f, 1.0f});
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.Jd, "scaleY", new float[]{1.0f, 2.0f, 1.0f});
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.NB, "scaleX", new float[]{1.0f, 2.5f, 1.0f});
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.NB, "scaleY", new float[]{1.0f, 2.5f, 1.0f});
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.sUS, "scaleX", new float[]{1.0f, 1.5f, 1.0f});
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.sUS, "scaleY", new float[]{1.0f, 1.5f, 1.0f});
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.yiw, "rotation", new float[]{0.0f, -20.0f, 0.0f});
        this.icD = r1;
        r1.setDuration(1000);
        this.pvs.setDuration(1500);
        this.pvs.setInterpolator(new AccelerateDecelerateInterpolator());
        this.pvs.play(r0).with(r2).with(r4).with(r6).with(r3).with(r5);
        this.pvs.addListener(new AnonymousClass1(this));
    }

    static /* synthetic */ ObjectAnimator icD(BluePressInteractView r0) {
        return r0.icD;
    }

    private GradientDrawable pvs(String r3, String r4) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setShape(1);
        r0.setColor(Color.parseColor(r3));
        r0.setStroke(1, Color.parseColor(r4));
        return r0;
    }

    static /* synthetic */ boolean pvs(BluePressInteractView r0) {
        return r0.vG;
    }

    static /* synthetic */ boolean pvs(BluePressInteractView r0, boolean r1) {
        r0.vG = r1;
        return r1;
    }

    static /* synthetic */ AnimatorSet vG(BluePressInteractView r0) {
        return r0.pvs;
    }

    private void vG() {
        View r0 = new View(this.Wyp);
        this.Jd = r0;
        r0.setBackground(pvs("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams((int) (((double) this.so) * 0.45d), (int) (((double) this.Mxy) * 0.45d));
        r1.gravity = 17;
        this.Jd.setLayoutParams(r1);
        addView(this.Jd);
        View r2 = new View(this.Wyp);
        this.NB = r2;
        r2.setBackground(pvs("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) (((double) this.so) * 0.25d), (int) (((double) this.Mxy) * 0.25d));
        r3.gravity = 17;
        this.NB.setLayoutParams(r3);
        addView(this.NB);
        View r4 = new View(this.Wyp);
        this.sUS = r4;
        r4.setBackground(pvs("#807BBEFF", "#FF7BBEFF"));
        int r5 = this.so;
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams((int) (((double) r5) * 0.25d), (int) (((double) r5) * 0.25d));
        r6.gravity = 17;
        this.sUS.setLayoutParams(r6);
        addView(this.sUS);
        ImageView r7 = new ImageView(this.Wyp);
        this.yiw = r7;
        r7.setImageResource(uc.Jd(getContext(), "tt_blue_hand"));
        this.yiw.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams((int) (((double) this.so) * 0.62d), (int) (((double) this.Mxy) * 0.53d));
        r8.gravity = 17;
        r8.topMargin = (r8.width / 2) - 5;
        r8.leftMargin = (r8.height / 2) - 5;
        this.yiw.setLayoutParams(r8);
        addView(this.yiw);
    }

    public void icD() {
        this.vG = true;
        ObjectAnimator r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.pvs == null) goto L9;
        r0.cancel();
        this.pvs.cancel();
        return;
    }

    public void pvs() {
        this.vG = false;
        ObjectAnimator r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.pvs == null) goto L9;
        r0.start();
        this.pvs.start();
        return;
    }
}
