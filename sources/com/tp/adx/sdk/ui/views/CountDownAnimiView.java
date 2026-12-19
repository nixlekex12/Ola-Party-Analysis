package com.tp.adx.sdk.ui.views;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tp.adx.sdk.util.PxUtils;

/* JADX INFO: loaded from: classes4.dex */
public class CountDownAnimiView extends View {
    public float a;
    public int b;
    public int c;
    public int d;
    public Paint f;
    public RectF g;
    public int h;
    public int i;
    public a j;
    public Context k;

    public interface a {
    }

    public CountDownAnimiView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        this.k = r2;
    }

    public CountDownAnimiView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.k = r1;
        this.a = 4.0f;
        this.b = PxUtils.dpToPx(r1, 13);
        Paint r4 = new Paint(1);
        this.f = r4;
        r4.setAntiAlias(true);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas r10) {
        super.onDraw(r10);
        this.f.setColor(this.k.getResources().getColor(R.color.white));
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.a);
        r10.drawArc(this.g, -90.0f, this.i - 360, false, this.f);
        Paint r0 = new Paint();
        r0.setAntiAlias(true);
        r0.setTextAlign(Paint.Align.CENTER);
        StringBuilder r1 = new StringBuilder();
        int r3 = this.h;
        r1.append(r3 - ((int) ((this.i / 360.0f) * r3)));
        r1.append("");
        String r2 = r1.toString();
        r0.setTextSize(this.b);
        r0.setColor(this.k.getResources().getColor(R.color.white));
        Paint.FontMetricsInt r4 = r0.getFontMetricsInt();
        RectF r5 = this.g;
        r10.drawText(r2, r5.centerX(), (int) ((((r5.bottom + r5.top) - r4.bottom) - r4.top) / 2.0f), r0);
    }

    @Override // android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        this.c = getMeasuredWidth();
        this.d = getMeasuredHeight();
        float r6 = this.a / 2.0f;
        float r7 = 0.0f + r6;
        this.g = new RectF(r7, r7, this.c - r6, this.d - r6);
    }

    public void setAddCountDownListener(a r1) {
        this.j = r1;
    }

    public void setCountdownTime(int r1) {
        this.h = r1;
    }
}
