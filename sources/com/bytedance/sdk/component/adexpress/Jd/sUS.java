package com.bytedance.sdk.component.adexpress.Jd;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    public static boolean icD(String r1) {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L5;
        return false;
    L5:
        if (pvs(r1) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean pvs(String r1) {
        if (TextUtils.equals(r1, "fullscreen_interstitial_ad") == false) goto L5;
        return true;
    L5:
        if (TextUtils.equals(r1, "rewarded_video") == true) goto L11;
        return false;
    L11:
        return true;
    }
}
