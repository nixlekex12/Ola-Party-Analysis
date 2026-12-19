package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CircleRippleView extends View {
    private int IP;
    private int Jd;
    private float Ju;
    private List<Integer> Mxy;
    private float NB;
    private Paint Wyp;
    private int icD;
    private float kj;
    private int pvs;
    private Paint qh;
    private int sUS;
    private List<Integer> so;
    private float vG;
    private boolean yiw;

    public CircleRippleView(Context r2) {
        this(r2, null);
    }

    public CircleRippleView(Context r2, AttributeSet r3) {
        this(r2, r3, -1);
    }

    public CircleRippleView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.pvs = -1;
        this.icD = -65536;
        this.vG = 18.0f;
        this.Jd = 3;
        this.NB = 50.0f;
        this.sUS = 2;
        this.so = new ArrayList();
        this.Mxy = new ArrayList();
        this.IP = 24;
        vG();
    }

    private void vG() {
        Paint r0 = new Paint();
        this.Wyp = r0;
        r0.setAntiAlias(true);
        this.Wyp.setStrokeWidth(this.IP);
        this.so.add(255);
        this.Mxy.add(0);
        Paint r1 = new Paint();
        this.qh = r1;
        r1.setAntiAlias(true);
        this.qh.setColor(Color.parseColor("#0FFFFFFF"));
        this.qh.setStyle(Paint.Style.FILL);
    }

    public void icD() {
        this.yiw = false;
        this.Mxy.clear();
        this.so.clear();
        this.so.add(255);
        this.Mxy.add(0);
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus() == false) goto L6;
        super.invalidate();
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r11) {
        this.Wyp.setShader(new LinearGradient(this.kj, 0.0f, this.Ju, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        int r1 = 0;
    L3:
        int r4 = 1;
        if (r1 >= this.so.size()) goto L17;
        Integer r2 = this.so.get(r1);
        this.Wyp.setAlpha(r2.intValue());
        Integer r5 = this.Mxy.get(r1);
        if ((this.vG + r5.intValue()) >= this.NB) goto L9;
        r11.drawCircle(this.kj, this.Ju, this.vG + r5.intValue(), this.Wyp);
    L9:
        if (r2.intValue() <= 0) goto L16;
        if (r5.intValue() >= this.NB) goto L16;
        List<Integer> r6 = this.so;
        if ((r2.intValue() - this.sUS) <= 0) goto L15;
        r4 = r2.intValue() - (this.sUS * 3);
    L15:
        r6.set(r1, Integer.valueOf(r4));
        this.Mxy.set(r1, Integer.valueOf(r5.intValue() + this.sUS));
    L16:
        r1 = r1 + 1;
        goto L3
    L17:
        List<Integer> r3 = this.Mxy;
        if (r3.get(r3.size() - 1).intValue() < (this.NB / this.Jd)) goto L21;
        this.so.add(255);
        this.Mxy.add(0);
    L21:
        if (this.Mxy.size() < 3) goto L23;
        this.Mxy.remove(0);
        this.so.remove(0);
    L23:
        this.Wyp.setAlpha(255);
        this.Wyp.setColor(this.icD);
        r11.drawCircle(this.kj, this.Ju, this.vG, this.qh);
        if (this.yiw == false) goto L31;
        invalidate();
        return;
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
        float r5 = r1 / 2.0f;
        this.kj = r5;
        this.Ju = r2 / 2.0f;
        float r6 = r5 - (this.IP / 2.0f);
        this.NB = r6;
        this.vG = r6 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
        super.onWindowFocusChanged(r1);
        if (r1 == false) goto L6;
        invalidate();
        return;
    }

    public void pvs() {
        this.yiw = true;
        invalidate();
    }

    public void setColor(int r1) {
        this.pvs = r1;
    }

    public void setCoreColor(int r1) {
        this.icD = r1;
    }

    public void setCoreRadius(int r1) {
        this.vG = r1;
    }

    public void setDiffuseSpeed(int r1) {
        this.sUS = r1;
    }

    public void setDiffuseWidth(int r1) {
        this.Jd = r1;
    }

    public void setMaxWidth(int r1) {
        this.NB = r1;
    }
}
