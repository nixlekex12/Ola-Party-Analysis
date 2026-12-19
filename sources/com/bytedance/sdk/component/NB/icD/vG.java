package com.bytedance.sdk.component.NB.icD;

import com.bytedance.sdk.component.NB.IP;

/* JADX INFO: loaded from: classes.dex */
public class vG implements com.bytedance.sdk.component.NB.NB {
    private IP Jd;
    private boolean icD;
    private String pvs;
    private boolean vG;

    public vG(String r1, boolean r2, boolean r3, IP r4) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
    }

    @Override // com.bytedance.sdk.component.NB.NB
    public boolean icD() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.NB.NB
    public String pvs() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.NB.NB
    public boolean vG() {
        return this.vG;
    }
}
