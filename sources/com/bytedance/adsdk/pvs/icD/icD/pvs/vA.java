package com.bytedance.adsdk.pvs.icD.icD.pvs;

/* JADX INFO: loaded from: classes.dex */
public abstract class vA implements com.bytedance.adsdk.pvs.icD.icD.pvs {
    protected com.bytedance.adsdk.pvs.icD.icD.pvs icD;
    protected com.bytedance.adsdk.pvs.icD.icD.pvs pvs;
    protected com.bytedance.adsdk.pvs.icD.Jd.vG vG;

    protected vA(com.bytedance.adsdk.pvs.icD.Jd.vG r1) {
        this.vG = r1;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        return this.pvs.icD() + this.vG.pvs() + this.icD.icD();
    }

    public void icD(com.bytedance.adsdk.pvs.icD.icD.pvs r1) {
        this.icD = r1;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return com.bytedance.adsdk.pvs.icD.Jd.sUS.pvs;
    }

    public void pvs(com.bytedance.adsdk.pvs.icD.icD.pvs r1) {
        this.pvs = r1;
    }

    public String toString() {
        return icD();
    }
}
