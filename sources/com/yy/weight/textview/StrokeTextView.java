package com.yy.weight.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes10.dex */
public class StrokeTextView extends YYTextView {
    private TextPaint a;
    private int b;
    private int c;
    private float d;

    public StrokeTextView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.d = 1.0f;
        this.a = getPaint();
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.innnerColor, R.attr.outerColor, R.attr.stroke_text_width, R.attr.stv_gradientOrientation, R.attr.stv_strokeColor, R.attr.stv_strokeWidth});
        this.b = r5.getColor(0, 16777215);
        this.c = r5.getColor(1, 16777215);
        this.d = r5.getDimension(2, 1.0f);
    }

    private void setTextColorUseReflection(int r3) {
        Field r0 = TextView.class.getDeclaredField("mCurTextColor");     // Catch: Throwable -> L4 IllegalArgumentException -> L6 NoSuchFieldException -> L8
        r0.setAccessible(true);     // Catch: Throwable -> L4 IllegalArgumentException -> L6 NoSuchFieldException -> L8
        r0.set(this, Integer.valueOf(r3));     // Catch: Throwable -> L4 IllegalArgumentException -> L6 NoSuchFieldException -> L8
        r0.setAccessible(false);     // Catch: Throwable -> L4 IllegalArgumentException -> L6 NoSuchFieldException -> L8
    L10:
        this.a.setColor(r3);
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(Canvas r5) {
        setTextColorUseReflection(this.c);
        this.a.setStrokeWidth(this.d);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setFakeBoldText(true);
        this.a.setShadowLayer(1.0f, 0.0f, 0.0f, 0);
        super.onDraw(r5);
        setTextColorUseReflection(this.b);
        this.a.setStrokeWidth(0.0f);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setFakeBoldText(false);
        this.a.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        super.onDraw(r5);
    }
}
