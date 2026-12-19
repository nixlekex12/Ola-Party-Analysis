package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: loaded from: classes.dex */
public class icD extends GradientDrawable {
    private final Paint icD;
    protected Path pvs;

    public icD() {
        this.pvs = new Path();
        Paint r0 = new Paint(1);
        this.icD = r0;
        r0.setColor(-1);
    }

    public icD(GradientDrawable.Orientation r1, @ColorInt int[] r2) {
        super(r1, r2);
        this.pvs = new Path();
        Paint r3 = new Paint(1);
        this.icD = r3;
        r3.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas r9) {
        Path r0 = this.pvs;
        if (r0 != null) goto L5;
    L9:
        pvs(r9);
        return;
    L5:
        if (r0.isEmpty() == true) goto L9;
        int r1 = r9.saveLayer(0.0f, 0.0f, r9.getWidth(), r9.getHeight(), this.icD, 31);
        pvs(r9);
        this.icD.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        r9.drawPath(this.pvs, this.icD);
        this.icD.setXfermode(null);
        r9.restoreToCount(r1);
    }

    public void pvs(int r7, int r8, int r9, int r10) {
        this.pvs.addRect(r7, r8, r9, r10, Path.Direction.CW);
        invalidateSelf();
    }

    protected void pvs(Canvas r1) {
        super.draw(r1);
    }
}
