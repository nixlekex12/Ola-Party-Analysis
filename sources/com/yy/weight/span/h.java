package com.yy.weight.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: classes10.dex */
public class h extends ImageSpan {
    public float a;
    public float b;
    public float c;

    public h(Drawable r1, int r2, float r3) {
        super(r1, r2);
        this.c = r3;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas r1, CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, Paint r9) {
        Drawable r10 = getDrawable();
        r1.save();
        int r11 = ((ImageSpan) this).mVerticalAlignment;
        int r12 = 0;
        if (r11 != 0) goto L6;
        r12 = r8 - r10.getBounds().bottom;
    L11:
        float r13 = this.a;
        if (r13 == 0.0f) goto L14;
    L16:
        r1.translate(r5 + r13, r12);
        r10.draw(r1);
        r1.restore();
        return;
    L14:
        if (this.b != 0.0f) goto L16;
        r5 = r5 + this.c;
        goto L16
    L6:
        if (r11 != 1) goto L9;
        r12 = 0 - r9.getFontMetricsInt().descent;
        goto L11
    L9:
        if (r11 != 2) goto L11;
        Paint.FontMetricsInt r14 = r9.getFontMetricsInt();
        r12 = ((((r14.descent + r7) + r7) + r14.ascent) / 2) - (r10.getBounds().bottom / 2);
        goto L11
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint r2, CharSequence r3, int r4, int r5, Paint.FontMetricsInt r6) {
        Rect r7 = getDrawable().getBounds();
        if (r6 != null) goto L5;
    L8:
        float r8 = this.a;
        if (r8 != 0.0f) goto L15;
        if (this.b != 0.0f) goto L15;
        return (int) (r7.right + (this.c * 2.0f));
    L15:
        return (int) ((r7.right + r8) + this.b);
    L5:
        if (((ImageSpan) this).mVerticalAlignment != 2) goto L7;
        Paint.FontMetricsInt r9 = r2.getFontMetricsInt();
        int r10 = r9.bottom - r9.top;
        int r11 = (r7.bottom - r7.top) / 2;
        int r12 = r10 / 4;
        int r13 = r11 - r12;
        int r14 = -(r11 + r12);
        r6.ascent = r14;
        r6.top = r14;
        r6.bottom = r13;
        r6.descent = r13;
        goto L8
    L7:
        int r15 = -r7.bottom;
        r6.ascent = r15;
        r6.descent = 0;
        r6.top = r15;
        r6.bottom = 0;
        goto L8
    }
}
