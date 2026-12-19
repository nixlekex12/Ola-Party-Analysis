package com.bytedance.sdk.component.NB.Jd;

/* JADX INFO: loaded from: classes.dex */
public class kj extends pvs {
    public kj() {
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "raw_cache";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r4) {
        byte[] r0 = r4.zM().icD(r4.uc()).pvs(r4.Wyp());
        if (r0 != null) goto L6;
        r4.pvs(new sUS());
        return;
    L6:
        r4.pvs(new icD(r0, null));
    }
}
