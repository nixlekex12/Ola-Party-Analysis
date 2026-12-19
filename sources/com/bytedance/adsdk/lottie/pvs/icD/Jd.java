package com.bytedance.adsdk.lottie.pvs.icD;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends yiw<Float> {
    public Jd(List<com.bytedance.adsdk.lottie.yiw.pvs<Float>> r1) {
        super(r1);
    }

    public float Mxy() {
        return vG(vG(), NB());
    }

    Float icD(com.bytedance.adsdk.lottie.yiw.pvs<Float> r1, float r2) {
        return Float.valueOf(vG(r1, r2));
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2) {
        return icD(r1, r2);
    }

    float vG(com.bytedance.adsdk.lottie.yiw.pvs<Float> r2, float r3) {
        if (r2.pvs == null) goto L13;
        if (r2.icD == null) goto L13;
        if (this.vG == null) goto L9;
        r2.yiw.floatValue();
        Jd();
        so();
        throw null;
    L9:
        return com.bytedance.adsdk.lottie.sUS.NB.pvs(r2.sUS(), r2.yiw(), r3);
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
