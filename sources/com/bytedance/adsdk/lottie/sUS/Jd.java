package com.bytedance.adsdk.lottie.sUS;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private int icD;
    private float pvs;

    public Jd() {
    }

    public void pvs(float r3) {
        float r0 = this.pvs + r3;
        this.pvs = r0;
        int r4 = this.icD + 1;
        this.icD = r4;
        if (r4 != Integer.MAX_VALUE) goto L6;
        this.pvs = r0 / 2.0f;
        this.icD = r4 / 2;
        return;
    }
}
