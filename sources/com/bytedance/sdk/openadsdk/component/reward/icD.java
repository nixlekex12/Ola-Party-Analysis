package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends com.bytedance.sdk.component.so.so {
    private final List<? extends com.bytedance.sdk.component.so.so> pvs;

    public icD(String r1, List<? extends com.bytedance.sdk.component.so.so> r2) {
        super(r1);
        this.pvs = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (mnm.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs()) == 0) goto L13;
        List<? extends com.bytedance.sdk.component.so.so> r0 = this.pvs;
        if (r0 == null) goto L13;
        Iterator<? extends com.bytedance.sdk.component.so.so> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        ae.pvs(r1.next(), 1);
        r1.remove();
    L13:
        com.bytedance.sdk.component.utils.so.pvs().removeCallbacks(this);     // Catch: Exception -> L12
        return;
    }
}
