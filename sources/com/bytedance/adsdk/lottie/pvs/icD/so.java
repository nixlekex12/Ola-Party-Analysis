package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private final List<pvs<Integer, Integer>> icD;
    private final List<pvs<com.bytedance.adsdk.lottie.vG.icD.IP, Path>> pvs;
    private final List<com.bytedance.adsdk.lottie.vG.icD.so> vG;

    public so(List<com.bytedance.adsdk.lottie.vG.icD.so> r4) {
        this.vG = r4;
        this.pvs = new ArrayList(r4.size());
        this.icD = new ArrayList(r4.size());
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        this.pvs.add(r4.get(r0).icD().Jd());
        com.bytedance.adsdk.lottie.vG.pvs.Jd r1 = r4.get(r0).vG();
        this.icD.add(r1.pvs());
        r0 = r0 + 1;
        goto L4
    }

    public List<pvs<com.bytedance.adsdk.lottie.vG.icD.IP, Path>> icD() {
        return this.pvs;
    }

    public List<com.bytedance.adsdk.lottie.vG.icD.so> pvs() {
        return this.vG;
    }

    public List<pvs<Integer, Integer>> vG() {
        return this.icD;
    }
}
