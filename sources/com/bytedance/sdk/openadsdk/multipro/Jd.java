package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.mnm;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static String icD = null;
    public static String pvs = "com.bytedance.openadsdk";

    static {
        icD = "content://" + pvs + ".TTMultiProvider";
        pvs();
    }

    public static void pvs() {
        if (mnm.pvs() == null) goto L6;
        pvs = mnm.pvs().getPackageName();
        icD = "content://" + pvs + ".TTMultiProvider";
        return;
    }
}
