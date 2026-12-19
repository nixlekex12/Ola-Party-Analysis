package com.bytedance.sdk.component.adexpress.pvs.pvs;

import com.bytedance.sdk.component.NB.bNS;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static pvs NB;
    private volatile bNS Jd;
    private volatile Jd icD;
    private volatile icD pvs;
    private volatile NB sUS;
    private volatile vG vG;

    static {
        NB = new pvs();
    }

    private pvs() {
    }

    public static pvs pvs() {
        return NB;
    }

    public Jd Jd() {
        return this.icD;
    }

    public bNS NB() {
        return this.Jd;
    }

    public icD icD() {
        return this.pvs;
    }

    public void pvs(bNS r1) {
        this.Jd = r1;
    }

    public void pvs(Jd r1) {
        this.icD = r1;
    }

    public void pvs(icD r1) {
        this.pvs = r1;
    }

    public void pvs(vG r1) {
        this.vG = r1;
    }

    public NB sUS() {
        return this.sUS;
    }

    public vG vG() {
        return this.vG;
    }
}
