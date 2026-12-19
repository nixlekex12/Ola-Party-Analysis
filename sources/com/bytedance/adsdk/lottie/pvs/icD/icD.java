package com.bytedance.adsdk.lottie.pvs.icD;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class icD extends yiw<Integer> {
    public icD(List<com.bytedance.adsdk.lottie.yiw.pvs<Integer>> r1) {
        super(r1);
    }

    public int Mxy() {
        return vG(vG(), NB());
    }

    Integer icD(com.bytedance.adsdk.lottie.yiw.pvs<Integer> r1, float r2) {
        return Integer.valueOf(vG(r1, r2));
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2) {
        return icD(r1, r2);
    }

    public int vG(com.bytedance.adsdk.lottie.yiw.pvs<Integer> r3, float r4) {
        if (r3.pvs == null) goto L13;
        if (r3.icD == null) goto L13;
        if (this.vG == null) goto L9;
        r3.yiw.floatValue();
        Jd();
        so();
        throw null;
    L9:
        return com.bytedance.adsdk.lottie.sUS.icD.pvs(com.bytedance.adsdk.lottie.sUS.NB.icD(r4, 0.0f, 1.0f), r3.pvs.intValue(), r3.icD.intValue());
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
