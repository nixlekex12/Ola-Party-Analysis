package com.bytedance.sdk.component.NB.Jd;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends pvs {
    public yiw() {
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "check_duplicate";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(com.bytedance.sdk.component.NB.vG.vG r4) {
        String r0 = r4.ny();
        Map<String, List<com.bytedance.sdk.component.NB.vG.vG>> r1 = r4.zM().yiw();
        monitor-enter(r1);
        List<com.bytedance.sdk.component.NB.vG.vG> r2 = r1.get(r0);     // Catch: Throwable -> L17
        if (r2 != null) goto L7;
        r2 = new LinkedList();     // Catch: Throwable -> L17
    L7:
        monitor-exit(r1);     // Catch: Throwable -> L17
        monitor-enter(r2);
        r2.add(r4);     // Catch: Throwable -> L14
        r1.put(r0, r2);     // Catch: Throwable -> L14
        if (r2.size() > 1) goto L12;
        r4.pvs(new Jd());     // Catch: Throwable -> L14
    L12:
        monitor-exit(r2);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    L17:
        th = move-exception;
        throw th;
    }
}
