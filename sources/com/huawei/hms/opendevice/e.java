package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public static String a(Context r1, String r2, String r3, String r4, String r5) {
        GrsBaseInfo r0 = new GrsBaseInfo();
        r0.setSerCountry(r5);
        if (TextUtils.isEmpty(r4) == true) goto L5;
        r0.setAppName(r4);
    L5:
        String r6 = new GrsClient(r1, r0).synGetGrsUrl(r2, r3);
        if (TextUtils.isEmpty(r6) == false) goto L9;
        HMSLog.i("QueryGrs", "Query Grs base url is empty.");
        return "";
    L9:
        HMSLog.i("QueryGrs", "Query Grs base url success.");
        return r6;
    }
}
