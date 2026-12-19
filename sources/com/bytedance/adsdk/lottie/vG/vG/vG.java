package com.bytedance.adsdk.lottie.vG.vG;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.Mxy;

/* JADX INFO: loaded from: classes.dex */
public class vG extends pvs {
    private final Rect Mxy;
    private final Mxy Wyp;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Bitmap, Bitmap> kj;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> qh;
    private final Rect so;
    private final Paint yiw;

    vG(com.bytedance.adsdk.lottie.so r3, Jd r4) {
        super(r3, r4);
        this.yiw = new com.bytedance.adsdk.lottie.pvs.pvs(3);
        this.so = new Rect();
        this.Mxy = new Rect();
        this.Wyp = r3.sUS(r4.yiw());
    }

    private Bitmap so() {
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Bitmap, Bitmap> r0 = this.kj;
        if (r0 == null) goto L7;
        Bitmap r1 = r0.yiw();
        if (r1 == null) goto L7;
        return r1;
    L7:
        String r2 = this.vG.yiw();
        Bitmap r3 = this.icD.NB(r2);
        if (r3 == null) goto L10;
        return r3;
    L10:
        Mxy r4 = this.Wyp;
        if (r4 != null) goto L13;
        return null;
    L13:
        return r4.sUS();
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    public void icD(Canvas r5, Matrix r6, int r7) {
        Bitmap r0 = so();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isRecycled() == false) goto L7;
        return;
    L7:
        if (this.Wyp == null) goto L20;
        float r1 = com.bytedance.adsdk.lottie.sUS.sUS.pvs();
        this.yiw.setAlpha(r7);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> r8 = this.qh;
        if (r8 == null) goto L12;
        this.yiw.setColorFilter(r8.yiw());
    L12:
        r5.save();
        r5.concat(r6);
        this.so.set(0, 0, r0.getWidth(), r0.getHeight());
        if (this.icD.Jd() == false) goto L15;
        Rect r9 = this.Mxy;
        int r10 = (int) (this.Wyp.pvs() * r1);
        int r2 = this.Wyp.icD();
    L16:
        r9.set(0, 0, r10, (int) (r2 * r1));
        r5.drawBitmap(r0, this.so, this.Mxy, this.yiw);
        r5.restore();
        return;
    L15:
        r9 = this.Mxy;
        r10 = (int) (r0.getWidth() * r1);
        r2 = r0.getHeight();
        goto L16
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r2, Matrix r3, boolean r4) {
        super.pvs(r2, r3, r4);
        if (this.Wyp == null) goto L6;
        float r5 = com.bytedance.adsdk.lottie.sUS.sUS.pvs();
        r2.set(0.0f, 0.0f, this.Wyp.pvs() * r5, this.Wyp.icD() * r5);
        this.pvs.mapRect(r2);
        return;
    }
}
