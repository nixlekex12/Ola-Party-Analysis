package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Wyp extends yiw<PointF> {
    private final PointF Jd;
    private final float[] NB;
    private final PathMeasure sUS;
    private Mxy yiw;

    public Wyp(List<? extends com.bytedance.adsdk.lottie.yiw.pvs<PointF>> r1) {
        super(r1);
        this.Jd = new PointF();
        this.NB = new float[2];
        this.sUS = new PathMeasure();
    }

    public PointF icD(com.bytedance.adsdk.lottie.yiw.pvs<PointF> r5, float r6) {
        Mxy r0 = (Mxy) r5;
        Path r1 = r0.icD();
        if (r1 != null) goto L7;
        return r5.pvs;
    L7:
        if (this.vG == null) goto L9;
        r0.yiw.floatValue();
        Jd();
        so();
        throw null;
    L9:
        if (this.yiw == r0) goto L11;
        this.sUS.setPath(r1, false);
        this.yiw = r0;
    L11:
        PathMeasure r7 = this.sUS;
        r7.getPosTan(r6 * r7.getLength(), this.NB, null);
        PointF r8 = this.Jd;
        float[] r9 = this.NB;
        r8.set(r9[0], r9[1]);
        return this.Jd;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    public /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2) {
        return icD(r1, r2);
    }
}
