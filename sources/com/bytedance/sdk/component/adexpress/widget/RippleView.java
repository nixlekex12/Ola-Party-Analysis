package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class RippleView extends View {
    private ValueAnimator Jd;
    private Animator.AnimatorListener Mxy;
    private Paint NB;
    private int Wyp;
    private float icD;
    private float pvs;
    private long sUS;
    private float so;
    private ValueAnimator vG;
    private float yiw;

    public RippleView(Context r3, int r4) {
        super(r3);
        this.sUS = 300;
        this.Wyp = r4;
        pvs();
    }

    static /* synthetic */ float pvs(RippleView r0, float r1) {
        r0.yiw = r1;
        return r1;
    }

    public void icD() {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, this.so});
        this.vG = r0;
        r0.setDuration(this.sUS);
        this.vG.setInterpolator(new LinearInterpolator());
        this.vG.addUpdateListener(new AnonymousClass1(this));
        this.vG.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r5) {
        super.onDraw(r5);
        r5.drawCircle(this.pvs, this.icD, this.yiw, this.NB);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.pvs = r1 / 2.0f;
        this.icD = r2 / 2.0f;
        this.so = (float) (Math.hypot(r1, r2) / 2.0d);
    }

    public void pvs() {
        Paint r0 = new Paint(1);
        this.NB = r0;
        r0.setStyle(Paint.Style.FILL);
        this.NB.setColor(this.Wyp);
    }

    public void setAnimationListener(Animator.AnimatorListener r1) {
        this.Mxy = r1;
    }

    public void vG() {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{this.so, 0.0f});
        this.Jd = r0;
        r0.setDuration(this.sUS);
        this.Jd.setInterpolator(new LinearInterpolator());
        this.Jd.addUpdateListener(new AnonymousClass2(this));
        Animator.AnimatorListener r1 = this.Mxy;
        if (r1 == null) goto L5;
        this.Jd.addListener(r1);
    L5:
        this.Jd.start();
    }
}
