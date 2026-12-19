package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.core.Jd;
import com.bytedance.adsdk.ugeno.core.NB;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static volatile vG pvs;
    private pvs Jd;
    private List<com.bytedance.adsdk.ugeno.core.icD> icD;
    private com.bytedance.adsdk.ugeno.core.vG vG;

    static {
    }

    private vG() {
    }

    public static vG pvs() {
        if (pvs != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private void vG() {
        this.icD = new ArrayList();
        NB r0 = new NB();
        this.icD.addAll(r0.pvs());
        com.bytedance.adsdk.ugeno.core.vG r1 = this.vG;
        if (r1 == null) goto L5;
        this.icD.addAll(r1.pvs());
    L5:
        Jd.pvs(this.icD);
    }

    public pvs icD() {
        return this.Jd;
    }

    public void pvs(Context r1, com.bytedance.adsdk.ugeno.core.vG r2, pvs r3) {
        this.vG = r2;
        this.Jd = r3;
        vG();
    }
}
