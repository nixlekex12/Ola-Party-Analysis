package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.Path;
import com.bytedance.adsdk.lottie.pvs.pvs.zM;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Ju extends pvs<com.bytedance.adsdk.lottie.vG.icD.IP, Path> {
    private final com.bytedance.adsdk.lottie.vG.icD.IP Jd;
    private final Path NB;
    private List<zM> sUS;

    public Ju(List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.IP>> r1) {
        super(r1);
        this.Jd = new com.bytedance.adsdk.lottie.vG.icD.IP();
        this.NB = new Path();
    }

    public Path icD(com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.IP> r3, float r4) {
        this.Jd.pvs(r3.pvs, r3.icD, r4);
        com.bytedance.adsdk.lottie.vG.icD.IP r5 = this.Jd;
        List<zM> r6 = this.sUS;
        if (r6 == null) goto L7;
        int r7 = r6.size() - 1;
    L5:
        if (r7 < 0) goto L7;
        r5 = this.sUS.get(r7).pvs(r5);
        r7 = r7 - 1;
    L7:
        com.bytedance.adsdk.lottie.sUS.NB.pvs(r5, this.NB);
        return this.NB;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs
    public /* synthetic */ Path pvs(com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.IP> r1, float r2) {
        return icD(r1, r2);
    }

    public void pvs(List<zM> r1) {
        this.sUS = r1;
    }
}
