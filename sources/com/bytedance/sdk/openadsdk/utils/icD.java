package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.cR> pvs;

    static {
    }

    public static com.bytedance.sdk.openadsdk.core.model.cR pvs() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.cR> r0 = pvs;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        pvs = new SoftReference(r1);
    }
}
