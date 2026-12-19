package com.bytedance.sdk.component.NB.Jd;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends pvs {
    public sUS() {
    }

    private byte[] icD(com.bytedance.sdk.component.NB.vG.vG r2, String r3) {
        com.bytedance.sdk.component.NB.vG r4 = r2.zM().vG(r2.uc());
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.pvs(r3);
    }

    private byte[] pvs(com.bytedance.sdk.component.NB.vG.vG r3, String r4) {
        r3.zM().vG(r3.uc());
        Collection<com.bytedance.sdk.component.NB.vG> r5 = r3.zM().vG();
        if (r5 != null) goto L5;
        return null;
    L5:
        Iterator<com.bytedance.sdk.component.NB.vG> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        byte[] r1 = r6.next().pvs(r4);
        if (r1 == null) goto L7;
        return r1;
    L11:
        return null;
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "disk_cache";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r5) {
        String r0 = r5.Wyp();
        if (r5.rCZ() == false) goto L5;
    L8:
        byte[] r1 = pvs(r5, r0);
    L9:
        if (r1 != null) goto L12;
        r5.pvs(new qh());
        return;
    L12:
        r5.pvs(new icD(r1, null));
        r5.zM().icD(r5.uc()).pvs(r0, r1);
        return;
    L5:
        if (r5.uc().sUS() == true) goto L8;
        r1 = icD(r5, r0);
        goto L9
    }
}
