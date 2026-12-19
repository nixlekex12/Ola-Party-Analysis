package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class vG extends Drawable {
    private RectF Jd;
    private int icD;
    private Paint pvs;
    private int vG;

    public vG(int r3, int r4) {
        this.vG = r3;
        this.icD = r4;
        Paint r5 = new Paint();
        this.pvs = r5;
        r5.setColor(0);
        this.pvs.setAntiAlias(true);
        this.pvs.setShadowLayer(r4, 0.0f, 0.0f, -16777216);
        this.pvs.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        RectF r0 = this.Jd;
        int r1 = this.vG;
        r5.drawRoundRect(r0, r1, r1, this.pvs);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.pvs.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int r3, int r4, int r5, int r6) {
        super.setBounds(r3, r4, r5, r6);
        int r1 = this.icD;
        this.Jd = new RectF(r3 + r1, r4 + r1, r5 - r1, r6 - r1);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.pvs.setColorFilter(r2);
    }
}
