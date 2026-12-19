package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static Boolean pvs;

    public static void icD() {
        pvs = Boolean.FALSE;
        BinderPoolService.pvs = true;
    }

    public static void pvs() {
        Boolean r0 = Boolean.TRUE;
        pvs = r0;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_info", "is_support_multi_process", r0);
    }

    public static boolean vG() {
        Boolean r0 = pvs;
        if (r0 == null) goto L7;
        return r0.booleanValue();
    L7:
        if (Ju.NB() == true) goto L10;
        return false;
    L10:
        if (pvs != null) goto L13;
        pvs = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_info", "is_support_multi_process", false));
    L13:
        return pvs.booleanValue();
    }
}
