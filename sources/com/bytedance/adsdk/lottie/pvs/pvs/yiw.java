package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class yiw implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, NB, qh {
    private final com.bytedance.adsdk.lottie.vG.vG.pvs Jd;
    private com.bytedance.adsdk.lottie.pvs.icD.vG Ju;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> Mxy;
    private final String NB;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> Wyp;
    private final Path icD;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> kj;
    float pvs;
    private final com.bytedance.adsdk.lottie.so qh;
    private final boolean sUS;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> so;
    private final Paint vG;
    private final List<Ju> yiw;

    public yiw(com.bytedance.adsdk.lottie.so r4, com.bytedance.adsdk.lottie.vG.vG.pvs r5, com.bytedance.adsdk.lottie.vG.icD.bNS r6) {
        Path r0 = new Path();
        this.icD = r0;
        this.vG = new com.bytedance.adsdk.lottie.pvs.pvs(1);
        this.yiw = new ArrayList();
        this.Jd = r5;
        this.NB = r6.pvs();
        this.sUS = r6.NB();
        this.qh = r4;
        if (r5.sUS() == null) goto L6;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r7 = r5.sUS().pvs().pvs();
        this.kj = r7;
        r7.pvs(this);
        r5.pvs(this.kj);
    L6:
        if (r5.yiw() == null) goto L9;
        this.Ju = new com.bytedance.adsdk.lottie.pvs.icD.vG(this, r5, r5.yiw());
    L9:
        if (r6.icD() != null) goto L11;
    L15:
        this.so = null;
        this.Mxy = null;
        return;
    L11:
        if (r6.vG() == null) goto L15;
        r0.setFillType(r6.Jd());
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r8 = r6.icD().pvs();
        this.so = r8;
        r8.pvs(this);
        r5.pvs(r8);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r9 = r6.vG().pvs();
        this.Mxy = r9;
        r9.pvs(this);
        r5.pvs(r9);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.qh.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r6, Matrix r7, int r8) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        com.bytedance.adsdk.lottie.NB.pvs("FillContent#draw");
        int r1 = ((com.bytedance.adsdk.lottie.pvs.icD.icD) this.so).Mxy();
        int r4 = 0;
        this.vG.setColor((com.bytedance.adsdk.lottie.sUS.NB.pvs((int) ((((r8 / 255.0f) * this.Mxy.yiw().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (r1 & 16777215));
        com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> r9 = this.Wyp;
        if (r9 == null) goto L8;
        this.vG.setColorFilter(r9.yiw());
    L8:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r10 = this.kj;
        if (r10 == null) goto L17;
        float r11 = r10.yiw().floatValue();
        if (r11 != 0.0f) goto L14;
        this.vG.setMaskFilter(null);
    L16:
        this.pvs = r11;
        goto L17
    L14:
        if (r11 == this.pvs) goto L16;
        this.vG.setMaskFilter(this.Jd.icD(r11));
    L17:
        com.bytedance.adsdk.lottie.pvs.icD.vG r12 = this.Ju;
        if (r12 == null) goto L20;
        r12.pvs(this.vG);
    L20:
        this.icD.reset();
    L22:
        if (r4 >= this.yiw.size()) goto L24;
        this.icD.addPath(this.yiw.get(r4).Jd(), r7);
        r4 = r4 + 1;
        goto L22
    L24:
        r6.drawPath(this.icD, this.vG);
        com.bytedance.adsdk.lottie.NB.icD("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r4, Matrix r5, boolean r6) {
        this.icD.reset();
        int r0 = 0;
    L4:
        if (r0 >= this.yiw.size()) goto L6;
        this.icD.addPath(this.yiw.get(r0).Jd(), r5);
        r0 = r0 + 1;
        goto L4
    L6:
        this.icD.computeBounds(r4, false);
        r4.set(r4.left - 1.0f, r4.top - 1.0f, r4.right + 1.0f, r4.bottom + 1.0f);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r3, List<vG> r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.size()) goto L9;
        vG r0 = r4.get(r5);
        if ((r0 instanceof Ju) == false) goto L8;
        this.yiw.add((Ju) r0);
    L8:
        r5 = r5 + 1;
        goto L4
    }
}
