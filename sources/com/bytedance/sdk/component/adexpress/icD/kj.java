package com.bytedance.sdk.component.adexpress.icD;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class kj implements Wyp.pvs {
    private AtomicBoolean Jd;
    private List<Wyp> icD;
    bNS pvs;
    private Mxy vG;

    public kj(List<Wyp> r3, Mxy r4) {
        this.Jd = new AtomicBoolean(false);
        this.icD = r3;
        this.vG = r4;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public bNS icD() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public boolean icD(Wyp r3) {
        int r4 = this.icD.indexOf(r3);
        if (r4 >= (this.icD.size() - 1)) goto L6;
        if (r4 < 0) goto L8;
        return true;
    L8:
        return false;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public void pvs() {
        this.vG.Jd();
        Iterator<Wyp> r0 = this.icD.iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        if (r0.next().pvs(this) == false) goto L4;
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public void pvs(Wyp r2) {
        int r3 = this.icD.indexOf(r2);
        if (r3 >= 0) goto L5;
        return;
    L5:
        r3 = r3 + 1;
        if (r3 >= this.icD.size()) goto L9;
        if (this.icD.get(r3).pvs(this) == false) goto L5;
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public void pvs(bNS r1) {
        this.pvs = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public void pvs(boolean r2) {
        this.Jd.getAndSet(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Wyp.pvs
    public boolean vG() {
        return this.Jd.get();
    }
}
