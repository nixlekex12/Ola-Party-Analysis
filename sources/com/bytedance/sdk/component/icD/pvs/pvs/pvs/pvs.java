package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends com.bytedance.sdk.component.icD.pvs.Jd {
    public static volatile Mxy pvs;
    private ExecutorService Jd;
    private List<com.bytedance.sdk.component.icD.pvs.icD> icD;
    private List<com.bytedance.sdk.component.icD.pvs.icD> vG;

    public pvs(ExecutorService r2) {
        this.icD = new CopyOnWriteArrayList();
        this.vG = new CopyOnWriteArrayList();
        this.Jd = r2;
    }

    public static void pvs(Mxy r0) {
        pvs = r0;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public List<com.bytedance.sdk.component.icD.pvs.icD> Jd() {
        return this.vG;
    }

    public boolean NB() {
        if (pvs != null) goto L5;
        return false;
    L5:
        if (pvs.pvs() == null) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public ExecutorService icD() {
        if (pvs == null) goto L5;
        ExecutorService r0 = pvs.pvs();
    L6:
        if (r0 == null) goto L9;
        return r0;
    L9:
        return this.Jd;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public int pvs() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public void pvs(int r1) {
    }

    @Override // com.bytedance.sdk.component.icD.pvs.Jd
    public List<com.bytedance.sdk.component.icD.pvs.icD> vG() {
        return this.icD;
    }
}
