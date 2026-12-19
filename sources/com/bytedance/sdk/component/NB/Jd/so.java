package com.bytedance.sdk.component.NB.Jd;

import com.bytedance.sdk.component.NB.mnm;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class so extends pvs {
    private int icD;
    private Throwable pvs;
    private String vG;

    public so(int r1, String r2, Throwable r3) {
        this.icD = r1;
        this.vG = r2;
        this.pvs = r3;
    }

    private void icD(com.bytedance.sdk.component.NB.vG.vG r4) {
        mnm r5 = r4.Mxy();
        if (r5 == null) goto L6;
        r5.pvs(this.icD, this.vG, this.pvs);
        return;
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "failed";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r5) {
        r5.pvs(new com.bytedance.sdk.component.NB.vG.pvs(this.icD, this.vG, this.pvs));
        String r0 = r5.ny();
        Map<String, List<com.bytedance.sdk.component.NB.vG.vG>> r1 = r5.zM().yiw();
        List<com.bytedance.sdk.component.NB.vG.vG> r2 = r1.get(r0);
        if (r2 != null) goto L6;
        icD(r5);
        return;
    L6:
        monitor-enter(r2);
        Iterator<com.bytedance.sdk.component.NB.vG.vG> r6 = r2.iterator();     // Catch: Throwable -> L14
    L9:
        if (r6.hasNext() == false) goto L11;
        icD(r6.next());     // Catch: Throwable -> L14
        goto L9
    L11:
        r2.clear();     // Catch: Throwable -> L14
        r1.remove(r0);     // Catch: Throwable -> L14
        monitor-exit(r2);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }
}
