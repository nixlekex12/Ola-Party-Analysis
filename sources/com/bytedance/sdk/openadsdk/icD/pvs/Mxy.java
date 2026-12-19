package com.bytedance.sdk.openadsdk.icD.pvs;

/* JADX INFO: loaded from: classes2.dex */
class Mxy implements com.bytedance.sdk.component.sUS.pvs.NB.Jd {
    private final com.bytedance.sdk.component.yiw.icD pvs;

    public Mxy(com.bytedance.sdk.component.yiw.icD r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB.Jd
    public int icD() {
        com.bytedance.sdk.component.yiw.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.pvs();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB.Jd
    public boolean pvs() {
        com.bytedance.sdk.component.yiw.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.sUS();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB.Jd
    public String vG() {
        com.bytedance.sdk.component.yiw.icD r0 = this.pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.icD();
    }
}
