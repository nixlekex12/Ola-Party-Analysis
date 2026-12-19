package com.applovin.impl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class f3 extends View {
    private static final int x = 0;
    private static final int y = 0;
    private static final int z = 0;
    private Paint a;
    private Paint b;
    protected Paint c;
    protected Paint d;
    private RectF f;
    private float g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private float m;
    private int n;
    private String o;
    private String p;
    private float q;
    private String r;
    private float s;
    private final float t;
    private final float u;
    private final float v;
    private final int w;

    private static class a {
        static /* synthetic */ float a(Resources r0, float r1) {
            return d(r0, r1);
        }

        static /* synthetic */ float b(Resources r0, float r1) {
            return c(r0, r1);
        }

        private static float c(Resources r0, float r1) {
            return (r1 * r0.getDisplayMetrics().density) + 0.5f;
        }

        private static float d(Resources r0, float r1) {
            return r1 * r0.getDisplayMetrics().scaledDensity;
        }
    }

    static {
        x = Color.rgb(66, 145, 241);
        y = Color.rgb(66, 145, 241);
        z = Color.rgb(66, 145, 241);
    }

    public f3(Context r2) {
        this(r2, null);
    }

    public f3(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public f3(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = new RectF();
        this.j = 0;
        this.o = "";
        this.p = "";
        this.r = "";
        this.u = a.a(getResources(), 14.0f);
        this.w = (int) a.b(getResources(), 100.0f);
        this.t = a.b(getResources(), 4.0f);
        this.v = a.a(getResources(), 18.0f);
        a();
        b();
    }

    private int a(int r4) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r0 == 1073741824) goto L11;
        int r1 = this.w;
        if (r0 != Integer.MIN_VALUE) goto L9;
        return Math.min(r1, r5);
    L9:
        return r1;
    L11:
        return r5;
    }

    private float getProgressAngle() {
        return (getProgress() / this.k) * 360.0f;
    }

    protected void a() {
        this.l = x;
        this.h = y;
        this.g = this.u;
        setMax(100);
        setProgress(0);
        this.m = this.t;
        this.n = 0;
        this.q = this.v;
        this.i = z;
    }

    protected void b() {
        TextPaint r0 = new TextPaint();
        this.c = r0;
        r0.setColor(this.h);
        this.c.setTextSize(this.g);
        this.c.setAntiAlias(true);
        TextPaint r1 = new TextPaint();
        this.d = r1;
        r1.setColor(this.i);
        this.d.setTextSize(this.q);
        this.d.setAntiAlias(true);
        Paint r2 = new Paint();
        this.a = r2;
        r2.setColor(this.l);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setAntiAlias(true);
        this.a.setStrokeWidth(this.m);
        Paint r3 = new Paint();
        this.b = r3;
        r3.setColor(this.n);
        this.b.setAntiAlias(true);
    }

    public int getFinishedStrokeColor() {
        return this.l;
    }

    public float getFinishedStrokeWidth() {
        return this.m;
    }

    public int getInnerBackgroundColor() {
        return this.n;
    }

    public String getInnerBottomText() {
        return this.r;
    }

    public int getInnerBottomTextColor() {
        return this.i;
    }

    public float getInnerBottomTextSize() {
        return this.q;
    }

    public int getMax() {
        return this.k;
    }

    public String getPrefixText() {
        return this.o;
    }

    public int getProgress() {
        return this.j;
    }

    public String getSuffixText() {
        return this.p;
    }

    public int getTextColor() {
        return this.h;
    }

    public float getTextSize() {
        return this.g;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        float r0 = this.m;
        this.f.set(r0, r0, getWidth() - r0, getHeight() - r0);
        float r1 = getWidth();
        float r2 = this.m;
        r12.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((r1 - r2) + r2) / 2.0f, this.b);
        r12.drawArc(this.f, 270.0f, -getProgressAngle(), false, this.a);
        String r3 = this.o + this.j + this.p;
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r12.drawText(r3, (getWidth() - this.c.measureText(r3)) / 2.0f, (getWidth() - (this.c.descent() + this.c.ascent())) / 2.0f, this.c);
    L6:
        if (TextUtils.isEmpty(getInnerBottomText()) == true) goto L9;
        this.d.setTextSize(this.q);
        r12.drawText(getInnerBottomText(), (getWidth() - this.d.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.s) - ((this.c.descent() + this.c.ascent()) / 2.0f), this.d);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        setMeasuredDimension(a(r1), a(r2));
        this.s = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof Bundle) == false) goto L6;
        Bundle r3 = (Bundle) r2;
        this.h = r3.getInt("text_color");
        this.g = r3.getFloat("text_size");
        this.q = r3.getFloat("inner_bottom_text_size");
        this.r = r3.getString("inner_bottom_text");
        this.i = r3.getInt("inner_bottom_text_color");
        this.l = r3.getInt("finished_stroke_color");
        this.m = r3.getFloat("finished_stroke_width");
        this.n = r3.getInt("inner_background_color");
        b();
        setMax(r3.getInt("max"));
        setProgress(r3.getInt("progress"));
        this.o = r3.getString("prefix");
        this.p = r3.getString("suffix");
        super.onRestoreInstanceState(r3.getParcelable("saved_instance"));
        return;
    L6:
        super.onRestoreInstanceState(r2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("saved_instance", super.onSaveInstanceState());
        r0.putInt("text_color", getTextColor());
        r0.putFloat("text_size", getTextSize());
        r0.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        r0.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        r0.putString("inner_bottom_text", getInnerBottomText());
        r0.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        r0.putInt("finished_stroke_color", getFinishedStrokeColor());
        r0.putInt("max", getMax());
        r0.putInt("progress", getProgress());
        r0.putString("suffix", getSuffixText());
        r0.putString("prefix", getPrefixText());
        r0.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        r0.putInt("inner_background_color", getInnerBackgroundColor());
        return r0;
    }

    public void setFinishedStrokeColor(int r1) {
        this.l = r1;
        invalidate();
    }

    public void setFinishedStrokeWidth(float r1) {
        this.m = r1;
        invalidate();
    }

    public void setInnerBackgroundColor(int r1) {
        this.n = r1;
        invalidate();
    }

    public void setInnerBottomText(String r1) {
        this.r = r1;
        invalidate();
    }

    public void setInnerBottomTextColor(int r1) {
        this.i = r1;
        invalidate();
    }

    public void setInnerBottomTextSize(float r1) {
        this.q = r1;
        invalidate();
    }

    public void setMax(int r1) {
        if (r1 <= 0) goto L5;
        this.k = r1;
        invalidate();
        return;
    }

    public void setPrefixText(String r1) {
        this.o = r1;
        invalidate();
    }

    public void setProgress(int r2) {
        this.j = r2;
        if (r2 <= getMax()) goto L5;
        this.j %= getMax();
    L5:
        invalidate();
    }

    public void setSuffixText(String r1) {
        this.p = r1;
        invalidate();
    }

    public void setTextColor(int r1) {
        this.h = r1;
        invalidate();
    }

    public void setTextSize(float r1) {
        this.g = r1;
        invalidate();
    }
}
