package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public class RingProgressView extends View {
    private float Jd;
    private ValueAnimator NB;
    private Paint icD;
    private Context pvs;
    private int sUS;
    private RectF vG;
    private boolean yiw;

    public RingProgressView(Context r2) {
        super(r2);
        this.sUS = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.pvs = r2;
        Paint r3 = new Paint();
        this.icD = r3;
        r3.setAntiAlias(true);
        this.icD.setStyle(Paint.Style.STROKE);
        this.icD.setStrokeWidth(10.0f);
        this.icD.setColor(Color.parseColor("#80FFFFFF"));
        this.vG = new RectF();
    }

    static /* synthetic */ float pvs(RingProgressView r0, float r1) {
        r0.Jd = r1;
        return r1;
    }

    public void icD() {
        ValueAnimator r0 = this.NB;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r8) {
        super.onDraw(r8);
        if (this.yiw == false) goto L5;
        return;
    L5:
        r8.drawArc(this.vG, 270.0f, this.Jd, false, this.icD);
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        int r4 = View.MeasureSpec.getSize(r2);
        int r5 = View.MeasureSpec.getSize(r3);
        setMeasuredDimension(Math.min(r4, r5), Math.min(r4, r5));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.vG.set(5.0f, 5.0f, r1 - 5, r2 - 5);
    }

    public void pvs() {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 360.0f});
        this.NB = r0;
        r0.setDuration(this.sUS);
        this.NB.addUpdateListener(new AnonymousClass1(this));
        this.NB.start();
    }

    public void setDuration(int r1) {
        this.sUS = r1;
    }

    public void vG() {
        this.yiw = true;
        invalidate();
    }
}
