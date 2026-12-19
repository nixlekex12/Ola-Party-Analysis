package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class uc extends pvs {
    private final com.bytedance.adsdk.lottie.vG.vG.pvs Jd;
    private final String NB;
    private final boolean sUS;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> so;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> yiw;

    public uc(com.bytedance.adsdk.lottie.so r12, com.bytedance.adsdk.lottie.vG.vG.pvs r13, com.bytedance.adsdk.lottie.vG.icD.cR r14) {
        super(r12, r13, r14.yiw().pvs(), r14.so().pvs(), r14.Mxy(), r14.vG(), r14.Jd(), r14.NB(), r14.sUS());
        this.Jd = r13;
        this.NB = r14.pvs();
        this.sUS = r14.Wyp();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r15 = r14.icD().pvs();
        this.yiw = r15;
        r15.pvs(this);
        r13.pvs(r15);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r3, Matrix r4, int r5) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        this.icD.setColor(((com.bytedance.adsdk.lottie.pvs.icD.icD) this.yiw).Mxy());
        com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> r0 = this.so;
        if (r0 == null) goto L8;
        this.icD.setColorFilter(r0.yiw());
    L8:
        super.pvs(r3, r4, r5);
    }
}
