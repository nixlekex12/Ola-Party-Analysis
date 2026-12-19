package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public a() {
    }

    protected static Map<String, String> getMapForBi(Context r3, String r4) {
        HashMap r0 = new HashMap();
        if (r3 != null) goto L5;
    L10:
        return r0;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        String[] r5 = r4.split("\\.");
        if (r5.length < 2) goto L10;
        String r1 = r5[0];
        String r6 = r5[1];
        r0.put("service", r1);
        r0.put("apiName", r6);
        r0.put("package", r3.getPackageName());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.5.0.300");
        r0.put("callTime", String.valueOf(System.currentTimeMillis()));
        goto L10
    }
}
