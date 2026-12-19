package com.bytedance.adsdk.lottie.vG.icD;

/* JADX INFO: loaded from: classes.dex */
public class vA implements vG {
    private final boolean Jd;
    private final int icD;
    private final String pvs;
    private final com.bytedance.adsdk.lottie.vG.pvs.so vG;

    public vA(String r1, int r2, com.bytedance.adsdk.lottie.vG.pvs.so r3, boolean r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    public com.bytedance.adsdk.lottie.vG.pvs.so icD() {
        return this.vG;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.sUS r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3) {
        return new com.bytedance.adsdk.lottie.pvs.pvs.cR(r1, r3, this);
    }

    public String pvs() {
        return this.pvs;
    }

    public String toString() {
        return "ShapePath{name=" + this.pvs + ", index=" + this.icD + '}';
    }

    public boolean vG() {
        return this.Jd;
    }
}
