package com.bytedance.adsdk.ugeno.pvs;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public static icD pvs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        r2.hashCode();
        if (r2.equals("find") == true) goto L9;
        return null;
    L9:
        return new pvs();
    }

    public static Object pvs(com.bytedance.adsdk.pvs.icD.pvs.pvs r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        icD r1 = pvs(r2.pvs());
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.icD(r2.icD());
    }
}
