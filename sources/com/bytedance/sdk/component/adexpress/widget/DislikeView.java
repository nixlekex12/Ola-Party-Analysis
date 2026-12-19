package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class DislikeView extends View {
    private Paint Jd;
    private Paint NB;
    private int icD;
    private int pvs;
    private int sUS;
    private int so;
    private final RectF vG;
    private Paint yiw;

    public DislikeView(Context r1) {
        super(r1);
        this.vG = new RectF();
        pvs();
    }

    private void pvs() {
        Paint r0 = new Paint();
        this.Jd = r0;
        r0.setAntiAlias(true);
        Paint r1 = new Paint();
        this.yiw = r1;
        r1.setAntiAlias(true);
        Paint r2 = new Paint();
        this.NB = r2;
        r2.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r11) {
        super.onDraw(r11);
        RectF r0 = this.vG;
        int r1 = this.sUS;
        r11.drawRoundRect(r0, r1, r1, this.NB);
        RectF r2 = this.vG;
        int r3 = this.sUS;
        r11.drawRoundRect(r2, r3, r3, this.Jd);
        int r4 = this.pvs;
        int r5 = this.icD;
        r11.drawLine(r4 * 0.3f, r5 * 0.3f, r4 * 0.7f, r5 * 0.7f, this.yiw);
        int r6 = this.pvs;
        int r7 = this.icD;
        r11.drawLine(r6 * 0.7f, r7 * 0.3f, r6 * 0.3f, r7 * 0.7f, this.yiw);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.pvs = r3;
        this.icD = r4;
        RectF r7 = this.vG;
        int r8 = this.so;
        r7.set(r8, r8, r3 - r8, r4 - r8);
    }

    public void setBgColor(int r3) {
        this.NB.setStyle(Paint.Style.FILL);
        this.NB.setColor(r3);
    }

    public void setDislikeColor(int r2) {
        this.yiw.setColor(r2);
    }

    public void setDislikeWidth(int r2) {
        this.yiw.setStrokeWidth(r2);
    }

    public void setRadius(int r1) {
        this.sUS = r1;
    }

    public void setStrokeColor(int r3) {
        this.Jd.setStyle(Paint.Style.STROKE);
        this.Jd.setColor(r3);
    }

    public void setStrokeWidth(int r3) {
        this.Jd.setStrokeWidth(r3);
        this.so = r3;
    }
}
