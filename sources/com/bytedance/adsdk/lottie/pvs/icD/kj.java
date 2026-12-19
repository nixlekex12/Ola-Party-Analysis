package com.bytedance.adsdk.lottie.pvs.icD;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class kj extends yiw<com.bytedance.adsdk.lottie.yiw.vG> {
    private final com.bytedance.adsdk.lottie.yiw.vG Jd;

    public kj(List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.yiw.vG>> r1) {
        super(r1);
        this.Jd = new com.bytedance.adsdk.lottie.yiw.vG();
    }

    public com.bytedance.adsdk.lottie.yiw.vG icD(com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.yiw.vG> r5, float r6) {
        com.bytedance.adsdk.lottie.yiw.vG r0 = r5.pvs;
        if (r0 == null) goto L13;
        com.bytedance.adsdk.lottie.yiw.vG r1 = r5.icD;
        if (r1 == null) goto L13;
        com.bytedance.adsdk.lottie.yiw.vG r2 = r0;
        com.bytedance.adsdk.lottie.yiw.vG r3 = r1;
        if (this.vG != null) goto L10;
        this.Jd.pvs(com.bytedance.adsdk.lottie.sUS.NB.pvs(r2.pvs(), r3.pvs(), r6), com.bytedance.adsdk.lottie.sUS.NB.pvs(r2.icD(), r3.icD(), r6));
        return this.Jd;
    L10:
        r5.yiw.floatValue();
        Jd();
        so();
        throw null;
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    public /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2) {
        return icD(r1, r2);
    }
}
