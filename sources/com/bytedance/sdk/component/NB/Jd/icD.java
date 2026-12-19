package com.bytedance.sdk.component.NB.Jd;

/* JADX INFO: loaded from: classes.dex */
public class icD implements Mxy {
    private com.bytedance.sdk.component.NB.sUS icD;
    private byte[] pvs;

    public icD(byte[] r1, com.bytedance.sdk.component.NB.sUS r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "image_type";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r5) {
        int r0 = r5.kj();
        r5.pvs(this.pvs.length);
        if (r0 == 2) goto L15;
        if (r0 == 3) goto L13;
        boolean r1 = com.bytedance.sdk.component.NB.vG.vG.pvs.icD(this.pvs);
        if (r1 == false) goto L10;
        Mxy r2 = new Ju(this.pvs, this.icD, r1);
    L21:
        r5.pvs(r2);
        return;
    L10:
        if (com.bytedance.sdk.component.NB.vG.vG.pvs.pvs(this.pvs) == false) goto L12;
        r2 = new NB(this.pvs, this.icD);
        goto L21
    L12:
        r2 = new Ju(this.pvs, this.icD, r1);
        goto L21
    L13:
        byte[] r3 = this.pvs;
        r2 = new Ju(r3, this.icD, com.bytedance.sdk.component.NB.vG.vG.pvs.icD(r3));
        goto L21
    L15:
        if (com.bytedance.sdk.component.NB.vG.vG.pvs.pvs(this.pvs) == false) goto L18;
        r2 = new NB(this.pvs, this.icD);
        goto L21
    L18:
        if (this.icD != null) goto L20;
        r2 = new qh();
        goto L21
    L20:
        r2 = new so(1001, "not image format", null);
        goto L21
    }
}
