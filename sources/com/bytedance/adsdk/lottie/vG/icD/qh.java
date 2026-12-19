package com.bytedance.adsdk.lottie.vG.icD;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class qh implements vG {
    private final com.bytedance.adsdk.lottie.vG.pvs.icD Jd;
    private final boolean NB;
    private final com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> icD;
    private final String pvs;
    private final com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> vG;

    public qh(String r1, com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r2, com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r3, com.bytedance.adsdk.lottie.vG.pvs.icD r4, boolean r5) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> Jd() {
        return this.icD;
    }

    public boolean NB() {
        return this.NB;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.icD icD() {
        return this.Jd;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new com.bytedance.adsdk.lottie.pvs.pvs.bNS(r1, r3, this);
    }

    public String pvs() {
        return this.pvs;
    }

    public String toString() {
        return "RectangleShape{position=" + this.icD + ", size=" + this.vG + '}';
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> vG() {
        return this.vG;
    }
}
