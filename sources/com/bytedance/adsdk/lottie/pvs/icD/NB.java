package com.bytedance.adsdk.lottie.pvs.icD;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NB extends yiw<com.bytedance.adsdk.lottie.vG.icD.Jd> {
    private final com.bytedance.adsdk.lottie.vG.icD.Jd Jd;

    public NB(List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd>> r3) {
        super(r3);
        int r0 = 0;
        com.bytedance.adsdk.lottie.vG.icD.Jd r4 = r3.get(0).pvs;
        if (r4 == null) goto L6;
        r0 = r4.vG();
    L6:
        this.Jd = new com.bytedance.adsdk.lottie.vG.icD.Jd(new float[r0], new int[r0]);
    }

    com.bytedance.adsdk.lottie.vG.icD.Jd icD(com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd> r3, float r4) {
        this.Jd.pvs(r3.pvs, r3.icD, r4);
        return this.Jd;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2) {
        return icD(r1, r2);
    }
}
