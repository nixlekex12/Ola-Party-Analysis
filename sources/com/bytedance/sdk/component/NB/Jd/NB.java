package com.bytedance.sdk.component.NB.Jd;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class NB extends pvs {
    private com.bytedance.sdk.component.NB.sUS icD;
    private byte[] pvs;

    public NB(byte[] r1, com.bytedance.sdk.component.NB.sUS r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    private void pvs(int r2, String r3, Throwable r4, com.bytedance.sdk.component.NB.vG.vG r5) {
        if (this.icD != null) goto L6;
        r5.pvs(new qh());
        return;
    L6:
        r5.pvs(new so(r2, r3, r4));
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "decode";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r7) {
        com.bytedance.sdk.component.NB.vG.sUS r0 = r7.zM();
        com.bytedance.sdk.component.NB.vG.icD.pvs r1 = r0.pvs(r7);
        r7.OT();     // Catch: Throwable -> L9
        Bitmap r2 = r1.pvs(this.pvs);     // Catch: Throwable -> L9
        if (r2 == null) goto L7;
        r7.pvs(new Ju(r2, this.icD, false));     // Catch: Throwable -> L9
        r0.pvs(r7.uc()).pvs(r7.NB(), r2);     // Catch: Throwable -> L9
        return;
    L7:
        pvs(1002, "decode failed bitmap null", null, r7);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        pvs(1002, "decode failed:" + th.getMessage(), th, r7);
    }
}
