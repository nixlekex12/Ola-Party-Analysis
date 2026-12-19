package com.bytedance.sdk.component.adexpress.Jd;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public static boolean pvs(String r1) {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L5;
        return false;
    L5:
        if (TextUtils.equals(r1, "embeded_ad") == false) goto L7;
        return true;
    L7:
        if (TextUtils.equals(r1, "banner_ad") == false) goto L13;
        return true;
    L13:
        return false;
    }
}
