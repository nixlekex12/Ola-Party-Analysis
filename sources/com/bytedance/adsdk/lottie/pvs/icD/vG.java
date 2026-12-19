package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.Color;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public class vG implements pvs.InterfaceC0194pvs {
    private final pvs<Float, Float> Jd;
    private final pvs<Float, Float> NB;
    private final pvs<Integer, Integer> icD;
    private final pvs.InterfaceC0194pvs pvs;
    private final pvs<Float, Float> sUS;
    private final pvs<Float, Float> vG;
    private boolean yiw;

    public vG(pvs.InterfaceC0194pvs r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3, com.bytedance.adsdk.lottie.NB.Wyp r4) {
        this.yiw = true;
        this.pvs = r2;
        pvs<Integer, Integer> r5 = r4.pvs().pvs();
        this.icD = r5;
        r5.pvs(this);
        r3.pvs(r5);
        pvs<Float, Float> r6 = r4.icD().pvs();
        this.vG = r6;
        r6.pvs(this);
        r3.pvs(r6);
        pvs<Float, Float> r7 = r4.vG().pvs();
        this.Jd = r7;
        r7.pvs(this);
        r3.pvs(r7);
        pvs<Float, Float> r8 = r4.Jd().pvs();
        this.NB = r8;
        r8.pvs(this);
        r3.pvs(r8);
        pvs<Float, Float> r9 = r4.NB().pvs();
        this.sUS = r9;
        r9.pvs(this);
        r3.pvs(r9);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.yiw = true;
        this.pvs.pvs();
    }

    public void pvs(Paint r7) {
        if (this.yiw == true) goto L5;
        return;
    L5:
        this.yiw = false;
        double r0 = ((double) this.Jd.yiw().floatValue()) * 0.017453292519943295d;
        float r2 = this.NB.yiw().floatValue();
        float r3 = ((float) Math.sin(r0)) * r2;
        float r1 = ((float) Math.cos(r0 + 3.141592653589793d)) * r2;
        int r4 = this.icD.yiw().intValue();
        int r5 = Color.argb(Math.round(this.vG.yiw().floatValue()), Color.red(r4), Color.green(r4), Color.blue(r4));
        r7.setShadowLayer(this.sUS.yiw().floatValue(), r3, r1, r5);
    }
}
