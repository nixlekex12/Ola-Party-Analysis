package com.bytedance.adsdk.lottie.vG.icD;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class mnm implements vG {
    private final List<vG> icD;
    private final String pvs;
    private final boolean vG;

    public mnm(String r1, List<vG> r2, boolean r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    public List<vG> icD() {
        return this.icD;
    }

    @Override // com.bytedance.adsdk.lottie.vG.icD.vG
    public com.bytedance.adsdk.lottie.pvs.pvs.vG pvs(com.bytedance.adsdk.lottie.so r2, com.bytedance.adsdk.lottie.sUS r3, com.bytedance.adsdk.lottie.vG.vG.pvs r4) {
        return new com.bytedance.adsdk.lottie.pvs.pvs.Jd(r2, r4, this, r3);
    }

    public String pvs() {
        return this.pvs;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.pvs + "' Shapes: " + Arrays.toString(this.icD.toArray()) + '}';
    }

    public boolean vG() {
        return this.vG;
    }
}
