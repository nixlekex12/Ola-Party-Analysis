package com.bytedance.adsdk.lottie.vG.pvs;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class IP<V, O> implements Ju<V, O> {
    final List<com.bytedance.adsdk.lottie.yiw.pvs<V>> pvs;

    IP(List<com.bytedance.adsdk.lottie.yiw.pvs<V>> r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public boolean icD() {
        if (this.pvs.isEmpty() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.pvs.size() == 1) goto L7;
    L9:
        return false;
    L7:
        if (this.pvs.get(0).NB() == false) goto L9;
        goto L9
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.pvs.isEmpty() == true) goto L6;
        r0.append("values=");
        r0.append(Arrays.toString(this.pvs.toArray()));
    L6:
        return r0.toString();
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public List<com.bytedance.adsdk.lottie.yiw.pvs<V>> vG() {
        return this.pvs;
    }
}
