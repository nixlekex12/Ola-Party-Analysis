package com.bytedance.sdk.component.NB.Jd;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends pvs {
    public Jd() {
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "cache_policy";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r3) {
        com.bytedance.sdk.component.NB.icD r0 = r3.uc();
        if (r0 != null) goto L5;
    L12:
        Mxy r1 = new qh();
    L7:
        r3.pvs(r1);
        return;
    L5:
        if (r0.vG() == false) goto L10;
        r1 = new Wyp();
        goto L7
    L10:
        if (r0.Jd() == false) goto L12;
        r1 = new sUS();
        goto L7
    }
}
