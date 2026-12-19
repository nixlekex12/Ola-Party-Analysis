package com.bytedance.adsdk.lottie.vG.icD;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private final int[] icD;
    private final float[] pvs;

    public Jd(float[] r1, int[] r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    private int pvs(float r6) {
        int r0 = Arrays.binarySearch(this.pvs, r6);
        if (r0 >= 0) goto L5;
        int r1 = -(r0 + 1);
        if (r1 == 0) goto L9;
        int[] r2 = this.icD;
        if (r1 == (r2.length - 1)) goto L13;
        float[] r3 = this.pvs;
        int r4 = r1 - 1;
        float r5 = r3[r4];
        return com.bytedance.adsdk.lottie.sUS.icD.pvs((r6 - r5) / (r3[r1] - r5), r2[r4], r2[r1]);
    L13:
        return r2[r2.length - 1];
    L9:
        return this.icD[0];
    L5:
        return this.icD[r0];
    }

    public int[] icD() {
        return this.icD;
    }

    public Jd pvs(float[] r4) {
        int[] r0 = new int[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L7;
        r0[r1] = pvs(r4[r1]);
        r1 = r1 + 1;
        goto L4
    L7:
        return new Jd(r4, r0);
    }

    public void pvs(Jd r5, Jd r6, float r7) {
        if (r5.icD.length != r6.icD.length) goto L10;
        int r0 = 0;
    L6:
        if (r0 >= r5.icD.length) goto L8;
        this.pvs[r0] = com.bytedance.adsdk.lottie.sUS.NB.pvs(r5.pvs[r0], r6.pvs[r0], r7);
        this.icD[r0] = com.bytedance.adsdk.lottie.sUS.icD.pvs(r7, r5.icD[r0], r6.icD[r0]);
        r0 = r0 + 1;
        goto L6
    L8:
        return;
    L10:
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + r5.icD.length + " vs " + r6.icD.length + ")");
    }

    public float[] pvs() {
        return this.pvs;
    }

    public int vG() {
        return this.icD.length;
    }
}
