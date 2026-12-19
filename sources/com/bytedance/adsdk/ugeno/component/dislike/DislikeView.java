package com.bytedance.adsdk.ugeno.component.dislike;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.adsdk.ugeno.icD;

/* JADX INFO: loaded from: classes.dex */
public class DislikeView extends View {
    private RectF Jd;
    private int Mxy;
    private Paint NB;
    private int icD;
    private icD pvs;
    private Paint sUS;
    private Paint so;
    private int vG;
    private float yiw;

    public DislikeView(Context r1) {
        super(r1);
        pvs();
    }

    private void pvs() {
        Paint r0 = new Paint();
        this.NB = r0;
        r0.setAntiAlias(true);
        Paint r1 = new Paint();
        this.so = r1;
        r1.setAntiAlias(true);
        Paint r2 = new Paint();
        this.sUS = r2;
        r2.setAntiAlias(true);
        setBackgroundColor(0);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r11) {
        super.onDraw(r11);
        setBackgroundColor(0);
        RectF r0 = this.Jd;
        float r1 = this.yiw;
        r11.drawRoundRect(r0, r1, r1, this.sUS);
        RectF r2 = this.Jd;
        float r3 = this.yiw;
        r11.drawRoundRect(r2, r3, r3, this.NB);
        int r4 = this.icD;
        int r5 = this.vG;
        r11.drawLine(r4 * 0.3f, r5 * 0.3f, r4 * 0.7f, r5 * 0.7f, this.so);
        int r6 = this.icD;
        int r7 = this.vG;
        r11.drawLine(r6 * 0.7f, r7 * 0.3f, r6 * 0.3f, r7 * 0.7f, this.so);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.icD = r3;
        this.vG = r4;
        int r7 = this.Mxy;
        this.Jd = new RectF(r7, r7, this.icD - r7, this.vG - r7);
    }

    public void pvs(com.bytedance.adsdk.ugeno.component.icD r1) {
        this.pvs = r1;
    }

    public void setBgColor(int r3) {
        this.sUS.setStyle(Paint.Style.FILL);
        this.sUS.setColor(r3);
    }

    public void setDislikeColor(int r2) {
        this.so.setColor(r2);
    }

    public void setDislikeWidth(int r2) {
        this.so.setStrokeWidth(r2);
    }

    public void setRadius(float r1) {
        this.yiw = r1;
    }

    public void setStrokeColor(int r3) {
        this.NB.setStyle(Paint.Style.STROKE);
        this.NB.setColor(r3);
    }

    public void setStrokeWidth(int r3) {
        this.NB.setStrokeWidth(r3);
        this.Mxy = r3;
    }
}
