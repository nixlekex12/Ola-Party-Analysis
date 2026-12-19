package com.bytedance.adsdk.lottie.vG.pvs;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Mxy implements Ju<PointF, PointF> {
    private final icD icD;
    private final icD pvs;

    public Mxy(icD r1, icD r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public boolean icD() {
        if (this.pvs.icD() == true) goto L5;
        return false;
    L5:
        if (this.icD.icD() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> pvs() {
        return new com.bytedance.adsdk.lottie.pvs.icD.IP(this.pvs.pvs(), this.icD.pvs());
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public List<com.bytedance.adsdk.lottie.yiw.pvs<PointF>> vG() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
