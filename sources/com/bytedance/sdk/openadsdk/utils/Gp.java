package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public class Gp {
    private static String pvs;

    public static String icD() {
        if (TextUtils.isEmpty(pvs) == false) goto L6;
        pvs = new String(Base64.decode("ZGV2aWNlX2lk", 0));
    L6:
        return pvs;
    }

    public static String pvs(String r3) {
        if (pvs() == true) goto L5;
        return r3;
    L5:
        String r0 = com.bytedance.sdk.openadsdk.core.so.icD().zM();     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return r3;
    L8:
        return Uri.parse(r3).buildUpon().appendQueryParameter(icD(), r0).appendQueryParameter("aid", "5001121").toString();
    L13:
        return r3;
    }

    public static boolean pvs() {
        if (com.bytedance.sdk.component.utils.Ju.Jd() == true) goto L6;
        return false;
    L6:
        if (com.bytedance.sdk.openadsdk.core.so.icD().vA() == true) goto L8;
    L11:
        return false;
    L8:
        if (com.bytedance.sdk.openadsdk.core.so.icD().cR() == false) goto L11;
        return true;
    }

    public static boolean vG() {
        return false;
    }
}
