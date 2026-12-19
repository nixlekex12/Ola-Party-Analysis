package com.bytedance.adsdk.lottie.yiw;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private float icD;
    private float pvs;

    public vG() {
        this(1.0f, 1.0f);
    }

    public vG(float r1, float r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public float icD() {
        return this.icD;
    }

    public boolean icD(float r2, float r3) {
        if (this.pvs == r2) goto L5;
        return false;
    L5:
        if (this.icD != r3) goto L10;
        return true;
    L10:
        return false;
    }

    public float pvs() {
        return this.pvs;
    }

    public void pvs(float r1, float r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public String toString() {
        return pvs() + "x" + icD();
    }
}
