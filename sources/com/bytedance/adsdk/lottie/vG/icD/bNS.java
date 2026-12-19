package com.bytedance.adsdk.lottie.vG.icD;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class bNS implements vG {
    private final com.bytedance.adsdk.lottie.vG.pvs.pvs Jd;
    private final com.bytedance.adsdk.lottie.vG.pvs.Jd NB;
    private final Path.FillType icD;
    private final boolean pvs;
    private final boolean sUS;
    private final String vG;

    public bNS(String r1, boolean r2, Path.FillType r3, com.bytedance.adsdk.lottie.vG.pvs.pvs r4, com.bytedance.adsdk.lottie.vG.pvs.Jd r5, boolean r6) {
        this.vG = r1;
        this.pvs = r2;
        this.icD = r3;
        this.Jd = r4;
        this.NB = r5;
        this.sUS = r6;
    }

    public Path.FillType Jd() {
        return this.icD;
    }

    public boolean NB() {
        return this.sUS;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.pvs icD() {
        return this.Jd;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new com.bytedance.adsdk.lottie.pvs.pvs.yiw(r1, r3, this);
    }

    public String pvs() {
        return this.vG;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.pvs + '}';
    }

    public com.bytedance.adsdk.lottie.vG.pvs.Jd vG() {
        return this.NB;
    }
}
