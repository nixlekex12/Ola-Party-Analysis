package com.bytedance.adsdk.lottie.vG.vG;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends pvs {
    private final float[] Mxy;
    private final Path Wyp;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> kj;
    private final Jd qh;
    private final Paint so;
    private final RectF yiw;

    yiw(com.bytedance.adsdk.lottie.so r2, Jd r3) {
        super(r2, r3);
        this.yiw = new RectF();
        com.bytedance.adsdk.lottie.pvs.pvs r4 = new com.bytedance.adsdk.lottie.pvs.pvs();
        this.so = r4;
        this.Mxy = new float[8];
        this.Wyp = new Path();
        this.qh = r3;
        r4.setAlpha(0);
        r4.setStyle(Paint.Style.FILL);
        r4.setColor(r3.mnm());
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    public void icD(Canvas r10, Matrix r11, int r12) {
        int r0 = Color.alpha(this.qh.mnm());
        if (r0 != 0) goto L6;
        return;
    L6:
        if (this.Jd.pvs() != null) goto L8;
        int r1 = 100;
    L9:
        int r13 = (int) (((r12 / 255.0f) * (((r0 / 255.0f) * r1) / 100.0f)) * 255.0f);
        this.so.setAlpha(r13);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> r2 = this.kj;
        if (r2 == null) goto L12;
        this.so.setColorFilter(r2.yiw());
    L12:
        if (r13 <= 0) goto L15;
        float[] r14 = this.Mxy;
        r14[0] = 0.0f;
        r14[1] = 0.0f;
        r14[2] = this.qh.cR();
        float[] r15 = this.Mxy;
        r15[3] = 0.0f;
        r15[4] = this.qh.cR();
        this.Mxy[5] = this.qh.vA();
        float[] r16 = this.Mxy;
        r16[6] = 0.0f;
        r16[7] = this.qh.vA();
        r11.mapPoints(this.Mxy);
        this.Wyp.reset();
        Path r17 = this.Wyp;
        float[] r18 = this.Mxy;
        r17.moveTo(r18[0], r18[1]);
        Path r19 = this.Wyp;
        float[] r110 = this.Mxy;
        r19.lineTo(r110[2], r110[3]);
        Path r111 = this.Wyp;
        float[] r112 = this.Mxy;
        r111.lineTo(r112[4], r112[5]);
        Path r113 = this.Wyp;
        float[] r114 = this.Mxy;
        r113.lineTo(r114[6], r114[7]);
        Path r115 = this.Wyp;
        float[] r116 = this.Mxy;
        r115.lineTo(r116[0], r116[1]);
        this.Wyp.close();
        r10.drawPath(this.Wyp, this.so);
        return;
    L15:
        return;
    L8:
        r1 = this.Jd.pvs().yiw().intValue();
        goto L9
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r3, Matrix r4, boolean r5) {
        super.pvs(r3, r4, r5);
        this.yiw.set(0.0f, 0.0f, this.qh.cR(), this.qh.vA());
        this.pvs.mapRect(this.yiw);
        r3.set(this.yiw);
    }
}
