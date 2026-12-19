package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static String pvs;

    public static String Jd() {
        return jlb.yiw();
    }

    public static String NB() {
        return com.bytedance.sdk.openadsdk.core.so.icD().NB();
    }

    public static String icD() {
        return "1371";
    }

    public static String pvs() {
        return "open_news";
    }

    public static String pvs(Context r0) {
        return com.bytedance.sdk.openadsdk.core.qh.pvs(r0);
    }

    private static boolean pvs(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L14;
        String[] r6 = r5.split(":");
        if (r6 != null) goto L7;
        return false;
    L7:
        if (r6.length < 20) goto L18;
        int r0 = r6.length;
        int r2 = 0;
    L9:
        if (r2 >= r0) goto L20;
        if ("00".equals(r6[r2]) == false) goto L12;
        r2 = r2 + 1;
        goto L9
    L12:
        return true;
    L20:
        return false;
    L18:
        return false;
    L14:
        return false;
    }

    public static String sUS() {
        return mnm.yiw(com.bytedance.sdk.openadsdk.core.mnm.pvs());
    }

    public static String vG() {
        return BuildConfig.VERSION_NAME;
    }

    public static String yiw() {
        if (TextUtils.isEmpty(pvs) == false) goto L6;
        String r2 = com.bytedance.sdk.openadsdk.core.so.pvs("sdk_app_sha1", 259200000);     // Catch: Exception -> L16
        pvs = r2;     // Catch: Exception -> L16
        if (pvs(r2) == true) goto L10;
        String r3 = com.bytedance.sdk.component.utils.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs());     // Catch: Exception -> L16
        pvs = r3;     // Catch: Exception -> L16
        if (pvs(r3) == false) goto L15;
        String r4 = pvs.toUpperCase();     // Catch: Exception -> L16
        pvs = r4;     // Catch: Exception -> L16
        com.bytedance.sdk.openadsdk.core.so.pvs("sdk_app_sha1", r4);     // Catch: Exception -> L16
        return pvs;
    L10:
        return pvs;
    L6:
        return pvs;
    L15:
        return "";
    }
}
