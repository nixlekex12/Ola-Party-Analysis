package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private final List<rCZ> pvs;

    public icD() {
        this.pvs = new ArrayList();
    }

    public void pvs(Path r3) {
        int r0 = this.pvs.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r3, this.pvs.get(r0));
        r0 = r0 - 1;
        goto L3
    }

    void pvs(rCZ r2) {
        this.pvs.add(r2);
    }
}
