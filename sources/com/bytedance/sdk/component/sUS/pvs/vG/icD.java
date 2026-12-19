package com.bytedance.sdk.component.sUS.pvs.vG;

import com.bytedance.sdk.component.sUS.pvs.NB;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static void pvs(AtomicLong r2, int r3) {
        NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.yiw() == false) goto L10;
        if (r2 == null) goto L11;
        r2.getAndAdd(r3);
        return;
    L11:
        return;
    }
}
