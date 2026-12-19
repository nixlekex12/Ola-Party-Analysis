package com.huawei.hms.push;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.plugin.PushProxy;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.ha.PushAnalyticsCenter;
import com.huawei.hms.push.utils.ha.PushBaseAnalytics;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static final String a = "e";

    public static Bundle a(Context r3, String r4, String r5) {
        Bundle r0 = new Bundle();
        r0.putString("sdkVer", String.valueOf(60500300));
        r0.putString("pkgName", r3.getPackageName());
        r0.putString("aaid", HmsInstanceId.getInstance(r3).getId());
        PushProxy r6 = ProxyCenter.getProxy();
        if (r6 == null) goto L5;
        r0.putString("proxyType", r6.getProxyType());
    L5:
        r0.putString(RemoteMessageConst.MSGID, r4);
        if (TextUtils.isEmpty(r5) == true) goto L8;
        r0.putString(RemoteMessageConst.ANALYTIC_INFO, r5);
    L8:
        return r0;
    }

    public static void a(Context r4, Bundle r5, String r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        PushBaseAnalytics r0 = PushAnalyticsCenter.getInstance().getPushAnalytics();
        if (r0 != null) goto L7;
        return;
    L7:
        r5.putString(HianalyticsBaseData.SDK_VERSION, String.valueOf(60500300));
        HMSLog.i(a, "eventId:" + r6);
        r0.report(r4, r6, r5);
    }

    public static void a(Context r3, String r4, String r5, String r6) {
        PushBaseAnalytics r0 = PushAnalyticsCenter.getInstance().getPushAnalytics();
        if (r0 != null) goto L5;
        return;
    L5:
        Bundle r7 = a(r3, r4, r5);
        HMSLog.i(a, "eventId:" + r6);
        r0.report(r3, r6, r7);
    }
}
