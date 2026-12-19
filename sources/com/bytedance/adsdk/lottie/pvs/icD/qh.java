package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class qh extends yiw<PointF> {
    private final PointF Jd;

    public qh(List<com.bytedance.adsdk.lottie.yiw.pvs<PointF>> r1) {
        super(r1);
        this.Jd = new PointF();
    }

    public PointF icD(com.bytedance.adsdk.lottie.yiw.pvs<PointF> r1, float r2) {
        return icD(r1, r2, r2, r2);
    }

    protected PointF icD(com.bytedance.adsdk.lottie.yiw.pvs<PointF> r4, float r5, float r6, float r7) {
        PointF r8 = r4.pvs;
        if (r8 == null) goto L13;
        PointF r0 = r4.icD;
        if (r0 == null) goto L13;
        PointF r9 = r8;
        PointF r1 = r0;
        if (this.vG != null) goto L10;
        PointF r10 = this.Jd;
        float r2 = r9.x;
        float r3 = r2 + (r6 * (r1.x - r2));
        float r11 = r9.y;
        r10.set(r3, r11 + (r7 * (r1.y - r11)));
        return this.Jd;
    L10:
        r4.yiw.floatValue();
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

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    protected /* synthetic */ Object pvs(com.bytedance.adsdk.lottie.yiw.pvs r1, float r2, float r3, float r4) {
        return icD(r1, r2, r3, r4);
    }
}
