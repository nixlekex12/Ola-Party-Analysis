package com.bytedance.adsdk.lottie.pvs.pvs;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class rCZ implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, vG {
    private final com.bytedance.adsdk.lottie.vG.icD.zM.pvs Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> NB;
    private final boolean icD;
    private final String pvs;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> sUS;
    private final List<com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs> vG;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> yiw;

    public rCZ(com.bytedance.adsdk.lottie.vG.vG.pvs r3, com.bytedance.adsdk.lottie.vG.icD.zM r4) {
        this.vG = new ArrayList();
        this.pvs = r4.pvs();
        this.icD = r4.sUS();
        this.Jd = r4.icD();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r0 = r4.Jd().pvs();
        this.NB = r0;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r1 = r4.vG().pvs();
        this.sUS = r1;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r5 = r4.NB().pvs();
        this.yiw = r5;
        r3.pvs(r0);
        r3.pvs(r1);
        r3.pvs(r5);
        r0.pvs(this);
        r1.pvs(this);
        r5.pvs(this);
    }

    public com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> Jd() {
        return this.sUS;
    }

    public com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> NB() {
        return this.yiw;
    }

    com.bytedance.adsdk.lottie.vG.icD.zM.pvs icD() {
        return this.Jd;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        int r0 = 0;
    L4:
        if (r0 >= this.vG.size()) goto L6;
        this.vG.get(r0).pvs();
        r0 = r0 + 1;
        goto L4
    }

    void pvs(com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs r2) {
        this.vG.add(r2);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r1, List<vG> r2) {
    }

    public boolean sUS() {
        return this.icD;
    }

    public com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> vG() {
        return this.NB;
    }
}
