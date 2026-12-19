package com.bytedance.adsdk.lottie.vG.icD;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class icD implements vG {
    private final boolean Jd;
    private final boolean NB;
    private final com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> icD;
    private final String pvs;
    private final com.bytedance.adsdk.lottie.vG.pvs.sUS vG;

    public icD(String r1, com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> r2, com.bytedance.adsdk.lottie.vG.pvs.sUS r3, boolean r4, boolean r5) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
    }

    public boolean Jd() {
        return this.Jd;
    }

    public boolean NB() {
        return this.NB;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Ju<PointF, PointF> icD() {
        return this.icD;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new com.bytedance.adsdk.lottie.pvs.pvs.sUS(r1, r3, this);
    }

    public String pvs() {
        return this.pvs;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.sUS vG() {
        return this.vG;
    }
}
