package com.yy.hiyo.channel.component.seat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public class StrokeTextView extends YYTextView {
    private int a;
    private int b;
    private int c;
    private TextPaint d;
    private com.yy.framework.core.ui.gradienttextview.a f;
    private Matrix g;
    private float h;
    private boolean i;

    public StrokeTextView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.b = -65536;
        this.g = new Matrix();
        b(r2, r3);
    }

    public StrokeTextView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = -65536;
        this.g = new Matrix();
        b(r1, r2);
    }

    private void b(Context r2, AttributeSet r3) {
        this.d = getPaint();
        if (r3 == null) goto L6;
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.innnerColor, R.attr.outerColor, R.attr.stroke_text_width, R.attr.stv_gradientOrientation, R.attr.stv_strokeColor, R.attr.stv_strokeWidth});
        this.b = r4.getColor(4, -16777216);
        this.a = r4.getDimensionPixelSize(5, 0);
        setStrokeColor(this.b);
        setStrokeWidth(this.a);
        r4.recycle();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = 0.0f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(Canvas r5) {
        if (this.a > 0) goto L5;
    L7:
        com.yy.framework.core.ui.gradienttextview.a r0 = this.f;
        if (r0 == null) goto L18;
        com.yy.framework.core.ui.gradienttextview.c r2 = com.yy.framework.core.ui.gradienttextview.c.a;
        r2.f(this, r0, r5);
        if (r2.d(this.f) == false) goto L18;
        float r1 = this.h + 1.0f;
        this.h = r1;
        if (r1 <= getWidth()) goto L14;
        this.h = -getWidth();
    L14:
        this.g.setTranslate(this.h, 0.0f);
        if (this.d.getShader() == null) goto L17;
        this.d.getShader().setLocalMatrix(this.g);
    L17:
        postInvalidateDelayed(5);
    L18:
        super.onDraw(r5);
        return;
    L5:
        if (this.i == false) goto L7;
        this.c = getCurrentTextColor();
        this.d.setStrokeWidth(this.a);
        this.d.setFakeBoldText(true);
        this.d.setShadowLayer(this.a, 0.0f, 0.0f, 0);
        this.d.setStyle(Paint.Style.FILL_AND_STROKE);
        setTextColor(this.b);
        this.d.setShader(null);
        super.onDraw(r5);
        setTextColor(this.c);
        this.d.setStrokeWidth(0.0f);
        this.d.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        goto L7
    }

    public void setGradientColor(com.yy.framework.core.ui.gradienttextview.a r3) {
        this.f = r3;
        if (r3 == null) goto L5;
        com.yy.framework.core.ui.gradienttextview.c.a.f(this, r3, null);
        return;
    L5:
        com.yy.framework.core.ui.gradienttextview.c.a.a(this);
    }

    public void setNeedStroke(boolean r1) {
        this.i = r1;
        invalidate();
    }

    public void setStrokeColor(int r2) {
        if (this.b == r2) goto L6;
        this.b = r2;
        invalidate();
        return;
    }

    public void setStrokeWidth(int r1) {
        this.a = r1;
        invalidate();
    }
}
