package com.bytedance.sdk.component.sUS.pvs.pvs.pvs;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    public static String icD(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "";
    L7:
        return new String(Base64.decode(r1, 10));
    }

    public static String pvs(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "";
    L7:
        return Base64.encodeToString(r1.getBytes(), 10);
    }
}
