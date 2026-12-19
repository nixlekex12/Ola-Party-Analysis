package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CvL {
    private static final Map<String, CvL> pvs = null;
    private SharedPreferences icD;

    static {
        pvs = new HashMap();
    }

    private CvL(String r2, Context r3) {
        if (r3 == null) goto L6;
        this.icD = r3.getSharedPreferences(r2, 0);
        return;
    }

    public static CvL pvs(String r2, Context r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "tt_ad_sdk_sp";
    L5:
        Map<String, CvL> r0 = pvs;
        CvL r1 = r0.get(r2);
        if (r1 != null) goto L9;
        CvL r4 = new CvL(r2, r3);
        r0.put(r2, r4);
        return r4;
    L9:
        return r1;
    }

    public String pvs(String r2, String r3) {
        return this.icD.getString(r2, r3);
    L4:
        return r3;
    }

    public void pvs(String r2) {
        this.icD.edit().remove(r2).apply();     // Catch: Throwable -> L4
        return;
    }
}
