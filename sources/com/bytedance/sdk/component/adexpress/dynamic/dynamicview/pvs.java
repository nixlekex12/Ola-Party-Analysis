package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends icD {
    private final Paint Jd;
    private final Rect icD;
    private final Bitmap vG;

    public pvs(Bitmap r3, icD r4) {
        this.icD = new Rect();
        this.Jd = new Paint(1);
        this.vG = r3;
        if (r4 == null) goto L6;
        this.pvs = r4.pvs;
        return;
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r10) {
        super.onBoundsChange(r10);
        int r0 = r10.height();
        int r11 = r10.width();
        int r1 = this.vG.getWidth();
        int r2 = this.vG.getHeight();
        this.icD.set(0, 0, r1, r2);
        if (r2 < r0) goto L11;
        if (r1 < r11) goto L11;
        if (r1 <= r11) goto L8;
        Rect r3 = this.icD;
        int r4 = (r1 - r11) / 2;
        r3.left = r4;
        r3.right = r4 + r11;
    L8:
        if (r2 <= r0) goto L17;
        Rect r12 = this.icD;
        int r5 = (r2 - r0) / 2;
        r12.top = r5;
        r12.bottom = r5 + r0;
        return;
    L17:
        return;
    L11:
        float r6 = r0;
        float r7 = r6 * 1.0f;
        float r8 = r2;
        float r9 = r7 / r8;
        float r13 = r11;
        float r14 = 1.0f * r13;
        float r15 = r1;
        if (Math.max(r9, r14 / r15) <= r9) goto L15;
        int r16 = (int) ((r7 / r13) * r15);
        Rect r17 = this.icD;
        int r18 = (r2 - r16) / 2;
        r17.top = r18;
        r17.bottom = r18 + r16;
        return;
    L15:
        int r19 = (int) ((r14 / r6) * r8);
        Rect r20 = this.icD;
        int r21 = (r1 - r19) / 2;
        r20.left = r21;
        r20.right = r21 + r19;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.icD
    protected void pvs(Canvas r5) {
        r5.drawBitmap(this.vG, this.icD, getBounds(), this.Jd);
    }
}
