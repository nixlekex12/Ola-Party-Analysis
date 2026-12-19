package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class IP extends pvs<PointF, PointF> {
    protected com.bytedance.adsdk.lottie.yiw.icD<Float> Jd;
    private final pvs<Float, Float> Mxy;
    protected com.bytedance.adsdk.lottie.yiw.icD<Float> NB;
    private final PointF sUS;
    private final pvs<Float, Float> so;
    private final PointF yiw;

    public IP(pvs<Float, Float> r2, pvs<Float, Float> r3) {
        super(Collections.emptyList());
        this.sUS = new PointF();
        this.yiw = new PointF();
        this.so = r2;
        this.Mxy = r3;
        pvs(so());
    }

    public PointF Mxy() {
        return icD(null, 0.0f);
    }

    PointF icD(com.bytedance.adsdk.lottie.yiw.pvs<PointF> r2, float r3) {
        if (this.Jd == null) goto L11;
        com.bytedance.adsdk.lottie.yiw.pvs<Float> r4 = this.so.vG();
        if (r4 == null) goto L11;
        this.so.NB();
        Float r5 = r4.yiw;
        if (r5 == null) goto L20;
        r5.floatValue();
        throw null;
    L20:
        throw null;
    L11:
        if (this.NB == null) goto L18;
        com.bytedance.adsdk.lottie.yiw.pvs<Float> r6 = this.Mxy.vG();
        if (r6 == null) goto L18;
        this.Mxy.NB();
        Float r7 = r6.yiw;
        if (r7 == null) goto L21;
        r7.floatValue();
        throw null;
    L21:
        throw null;
    L18:
        this.yiw.set(this.sUS.x, 0.0f);
        PointF r8 = this.yiw;
        r8.set(r8.x, this.sUS.y);
        return this.yiw;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    /* synthetic */ PointF pvs(com.bytedance.adsdk.lottie.yiw.pvs<PointF> r1, float r2) {
        return icD(r1, r2);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    public void pvs(float r3) {
        this.so.pvs(r3);
        this.Mxy.pvs(r3);
        this.sUS.set(this.so.yiw().floatValue(), this.Mxy.yiw().floatValue());
        int r4 = 0;
    L4:
        if (r4 >= this.pvs.size()) goto L6;
        this.pvs.get(r4).pvs();
        r4 = r4 + 1;
        goto L4
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    public /* synthetic */ PointF yiw() {
        return Mxy();
    }
}
