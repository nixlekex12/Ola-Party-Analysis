package com.bytedance.sdk.openadsdk.icD.pvs;

/* JADX INFO: loaded from: classes2.dex */
class yiw implements com.bytedance.sdk.component.sUS.pvs.NB.vG {
    private final com.bytedance.sdk.component.yiw.icD.icD pvs;

    public yiw() {
        com.bytedance.sdk.component.yiw.icD.icD r0 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().vG();
        this.pvs = r0;
        r0.pvs(7);
        r0.pvs("track_url");
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB.vG
    public com.bytedance.sdk.component.sUS.pvs.NB.Jd pvs() {
        return new Mxy(this.pvs.pvs());
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB.vG
    public void pvs(String r2) {
        this.pvs.icD(r2);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB.vG
    public void pvs(String r2, String r3) {
        this.pvs.icD(r2, r3);
    }
}
