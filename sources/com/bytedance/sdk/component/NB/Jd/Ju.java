package com.bytedance.sdk.component.NB.Jd;

import com.bytedance.sdk.component.NB.mnm;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Ju<T> extends pvs {
    private com.bytedance.sdk.component.NB.sUS icD;
    private T pvs;
    private boolean vG;

    public Ju(T r1, com.bytedance.sdk.component.NB.sUS r2, boolean r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    private Map<String, String> icD() {
        com.bytedance.sdk.component.NB.sUS r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.NB();
    }

    private void icD(com.bytedance.sdk.component.NB.vG.vG r6) {
        mnm r0 = r6.Mxy();
        if (r0 == null) goto L6;
        r0.pvs(new com.bytedance.sdk.component.NB.vG.Jd().pvs(r6, this.pvs, icD(), this.vG));
        return;
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "success";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r5) {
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
