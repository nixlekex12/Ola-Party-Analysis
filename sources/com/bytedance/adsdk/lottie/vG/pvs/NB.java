package com.bytedance.adsdk.lottie.vG.pvs;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NB implements Ju<PointF, PointF> {
    private final List<com.bytedance.adsdk.lottie.yiw.pvs<PointF>> pvs;

    public NB(List<com.bytedance.adsdk.lottie.yiw.pvs<PointF>> r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public boolean icD() {
        if (this.pvs.size() == 1) goto L5;
    L7:
        return false;
    L5:
        if (this.pvs.get(0).NB() == false) goto L7;
        return true;
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> pvs() {
        if (this.pvs.get(0).NB() == false) goto L7;
        return new com.bytedance.adsdk.lottie.pvs.icD.qh(this.pvs);
    L7:
        return new com.bytedance.adsdk.lottie.pvs.icD.Wyp(this.pvs);
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public List<com.bytedance.adsdk.lottie.yiw.pvs<PointF>> vG() {
        return this.pvs;
    }
}
