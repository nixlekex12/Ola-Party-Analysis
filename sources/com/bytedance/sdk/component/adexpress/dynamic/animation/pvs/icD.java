package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class icD implements com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB {
    List<Jd> pvs;

    public icD(View r3, List<com.bytedance.sdk.component.adexpress.dynamic.vG.pvs> r4) {
        this.pvs = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.pvs> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r0 = r5.next();
        Jd r1 = vG.pvs().pvs(r3, r0);
        if (r1 == null) goto L4;
        this.pvs.add(r1);
        goto L4
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB
    public void icD() {
        Iterator<Jd> r0 = this.pvs.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        r0.next().icD();     // Catch: Exception -> L8
        goto L4
    }

    public void pvs() {
        Iterator<Jd> r0 = this.pvs.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        r0.next().vG();     // Catch: Exception -> L8
        goto L4
    }
}
