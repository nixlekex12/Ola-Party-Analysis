package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vG implements com.bytedance.sdk.component.icD.pvs.so.pvs {
    Ju icD;
    List<com.bytedance.sdk.component.icD.pvs.so> pvs;
    int vG;

    vG(List<com.bytedance.sdk.component.icD.pvs.so> r1, Ju r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.so.pvs
    public Ju pvs() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.so.pvs
    public bNS pvs(Ju r2) throws IOException {
        this.icD = r2;
        int r3 = this.vG + 1;
        this.vG = r3;
        if (r3 < this.pvs.size()) goto L7;
        return null;
    L7:
        return this.pvs.get(this.vG).pvs(this);
    }
}
