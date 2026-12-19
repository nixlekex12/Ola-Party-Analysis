package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class TwoSemicirclesView extends View {
    private Paint Jd;
    private final int Mxy;
    private Paint NB;
    private int icD;
    private final RectF pvs;
    private float sUS;
    private final int so;
    private int vG;
    private float yiw;

    public TwoSemicirclesView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.sUS = -90.0f;
        this.yiw = 220.0f;
        this.so = Color.parseColor("#FFFFFF");
        this.Mxy = Color.parseColor("#C4C4C4");
        pvs();
        float r5 = this.yiw;
        this.pvs = new RectF(-r5, -r5, r5, r5);
    }

    private void pvs() {
        Paint r0 = new Paint();
        this.Jd = r0;
        r0.setColor(this.so);
        this.Jd.setStyle(Paint.Style.STROKE);
        this.Jd.setStrokeWidth(4.0f);
        this.Jd.setAlpha(20);
        Paint r1 = new Paint(this.Jd);
        this.NB = r1;
        r1.setColor(this.Mxy);
        this.NB.setAlpha(255);
    }

    public Paint getPaintOne() {
        return this.Jd;
    }

    public Paint getPaintTwo() {
        return this.NB;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r15) {
        super.onDraw(r15);
        RectF r0 = this.pvs;
        float r1 = this.yiw;
        r0.set(-r1, -r1, r1, r1);
        r15.translate(this.icD / 2, this.vG / 2);
        r15.drawArc(this.pvs, this.sUS, 180.0f, false, this.Jd);
        r15.drawArc(this.pvs, this.sUS + 180.0f, 180.0f, false, this.NB);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.icD = r1;
        this.vG = r2;
    }

    public void setCurrentStartAngle(float r1) {
        this.sUS = r1;
        postInvalidate();
    }

    public void setPaintOne(Paint r1) {
        this.Jd = r1;
        postInvalidate();
    }

    public void setPaintTwo(Paint r1) {
        this.NB = r1;
        postInvalidate();
    }

    public void setRadius(float r1) {
        this.yiw = r1;
        postInvalidate();
    }
}
