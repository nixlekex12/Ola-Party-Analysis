package com.yy.hiyo.bbs.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes6.dex */
public class n extends ReplacementSpan {
    private int a;
    private int b;

    public n(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas r13, CharSequence r14, int r15, int r16, float r17, int r18, int r19, int r20, Paint r21) {
        int r9 = r21.getColor();
        r21.setColor(this.a);
        r13.drawRoundRect(new RectF(r17, r18 + 1, (((int) r21.measureText(r14, r15, r16)) + 20) + r17, r20 - 1), (((int) r21.measureText(r14, r15, r16)) + 20) / 3, (((int) r21.measureText(r14, r15, r16)) + 20) / 3, r21);
        r21.setColor(this.b);
        r21.setTextSize(w0.n(11.0f));
        r21.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        r13.drawText(r14, r15, r16, 15.0f + r17, r19, r21);
        r21.setColor(r9);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint r1, CharSequence r2, int r3, int r4, Paint.FontMetricsInt r5) {
        return ((int) r1.measureText(r2, r3, r4)) + 40;
    }
}
