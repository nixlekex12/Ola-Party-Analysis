package com.bytedance.sdk.openadsdk.component.NB;

import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private int Jd;
    private String NB;
    private int icD;
    private int pvs;
    private boolean sUS;
    private cR vG;

    public icD(int r1, int r2, int r3, String r4) {
        this.pvs = r1;
        this.icD = r2;
        this.Jd = r3;
        this.NB = r4;
    }

    public icD(int r1, int r2, cR r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    public cR Jd() {
        return this.vG;
    }

    public int NB() {
        return this.Jd;
    }

    public int icD() {
        return this.pvs;
    }

    public void pvs(boolean r1) {
        this.sUS = r1;
    }

    public boolean pvs() {
        return this.sUS;
    }

    public String sUS() {
        return this.NB;
    }

    public int vG() {
        return this.icD;
    }
}
