package com.bytedance.adsdk.lottie.pvs.icD;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class bNS extends yiw<com.bytedance.adsdk.lottie.vG.icD> {
    public bNS(List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD>> r1) {
        super(r1);
    }

    com.bytedance.adsdk.lottie.vG.icD icD(com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD> r2, float r3) {
        if (this.vG == null) goto L10;
        Float r4 = r2.yiw;
        if (r4 == null) goto L7;
        r4.floatValue();
    L7:
        NB();
        so();
        throw null;
    L10:
        if (r3 != 1.0f) goto L17;
        com.bytedance.adsdk.lottie.vG.icD r5 = r2.icD;
        if (r5 == null) goto L17;
        return r5;
    L17:
        return r2.pvs;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2) {
        return icD(r1, r2);
    }
}
