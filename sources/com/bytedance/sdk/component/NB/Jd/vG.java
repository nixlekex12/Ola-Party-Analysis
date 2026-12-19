package com.bytedance.sdk.component.NB.Jd;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class vG extends pvs {
    public vG() {
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "generate_key";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r3) {
        if (TextUtils.isEmpty(r3.NB()) == false) goto L5;
        com.bytedance.sdk.component.NB.kj r0 = r3.zM().NB();
        r3.icD(r0.pvs(r3));
        r3.pvs(r0.icD(r3));
    L5:
        r3.pvs(new yiw());
    }
}
