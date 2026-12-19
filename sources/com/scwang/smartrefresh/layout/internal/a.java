package com.scwang.smartrefresh.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class a extends c {
    private int b;
    private int c;
    private Path d;

    public a() {
        this.d = new Path();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r13) {
        Rect r0 = getBounds();
        int r1 = r0.width();
        int r2 = r0.height();
        if (this.b == r1) goto L5;
    L6:
        int r3 = (r1 * 30) / 225;
        this.d.reset();
        double r4 = r3;
        float r7 = (float) (Math.sin(0.7853981633974483d) * r4);
        float r5 = (float) (r4 / Math.sin(0.7853981633974483d));
        int r6 = r1 / 2;
        float r8 = r2;
        this.d.moveTo(r6, r8);
        float r9 = r2 / 2;
        this.d.lineTo(0.0f, r9);
        float r10 = r9 - r7;
        this.d.lineTo(r7, r10);
        int r11 = r3 / 2;
        float r12 = r6 - r11;
        float r14 = (r8 - r5) - r11;
        this.d.lineTo(r12, r14);
        this.d.lineTo(r12, 0.0f);
        float r15 = r6 + r11;
        this.d.lineTo(r15, 0.0f);
        this.d.lineTo(r15, r14);
        float r16 = r1;
        this.d.lineTo(r16 - r7, r10);
        this.d.lineTo(r16, r9);
        this.d.close();
        this.b = r1;
        this.c = r2;
    L7:
        r13.drawPath(this.d, this.a);
        return;
    L5:
        if (this.c == r2) goto L7;
        goto L6
    }
}
