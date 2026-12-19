package com.com.bytedance.overseas.sdk.pvs;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static vG pvs(Context r1, cR r2, String r3) {
        if (jlb.so(r1) == false) goto L6;
        return new icD(r1, r2, r3);
    L6:
        return new pvs(r1, r2, r3);
    }
}
