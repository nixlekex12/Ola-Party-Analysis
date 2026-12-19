package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    public boolean Jd;
    public boolean NB;
    public boolean icD;
    public boolean pvs;
    public boolean sUS;
    public boolean vG;

    public Mxy() {
        this.pvs = true;
        this.icD = true;
        this.vG = true;
        this.Jd = true;
        this.NB = true;
        this.sUS = true;
    }

    public String toString() {
        return "ClickArea{clickUpperContentArea=" + this.pvs + ", clickUpperNonContentArea=" + this.icD + ", clickLowerContentArea=" + this.vG + ", clickLowerNonContentArea=" + this.Jd + ", clickButtonArea=" + this.NB + ", clickVideoArea=" + this.sUS + '}';
    }
}
