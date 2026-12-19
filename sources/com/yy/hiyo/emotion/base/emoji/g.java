package com.yy.hiyo.emotion.base.emoji;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: classes5.dex */
public class g extends ImageSpan {
    private int a;

    public g(Drawable r1, int r2) {
        super(r1);
        this.a = r2;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas r1, CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, Paint r9) {
        Drawable r10 = getDrawable();
        r1.save();
        r1.translate(r5, ((((r8 - r6) - r10.getBounds().bottom) / 2) + r6) - this.a);
        r10.draw(r1);
        r1.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint r1, CharSequence r2, int r3, int r4, Paint.FontMetricsInt r5) {
        Rect r6 = getDrawable().getBounds();
        if (r5 == null) goto L6;
        Paint.FontMetricsInt r7 = r1.getFontMetricsInt();
        int r8 = r7.bottom - r7.top;
        int r9 = (r6.bottom - r6.top) / 2;
        int r10 = r8 / 4;
        int r11 = r9 - r10;
        int r12 = -(r9 + r10);
        r5.ascent = r12;
        r5.top = r12;
        r5.bottom = r11;
        r5.descent = r11;
    L6:
        return r6.right;
    }
}
