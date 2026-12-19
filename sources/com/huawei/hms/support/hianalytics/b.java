package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.utils.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {
    public static void a(Context r2, ResponseHeader r3, String r4) {
        HiAnalyticsUtil.getInstance();
        Map<String, String> r5 = HiAnalyticsUtil.getMapFromRequestHeader(r3);
        r5.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        if (TextUtils.isEmpty(r4) == true) goto L5;
        r5.put("version", HiAnalyticsUtil.versionCodeToName(r4));
    L5:
        r5.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r2, HiAnalyticsConstant.HMS_SDK_BASE_API_CALLED, r5);
    }

    public static void a(Context r2, String r3, String r4, String r5, String r6) {
        Map<String, String> r0 = a.getMapForBi(r2, r3);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r4);
        if (TextUtils.isEmpty(r5) == false) goto L5;
        r5 = TransactionIdCreater.getId(r4, r3);
    L5:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r5);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        if (TextUtils.isEmpty(r6) == true) goto L8;
        r0.put("version", HiAnalyticsUtil.versionCodeToName(r6));
    L8:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r2, HiAnalyticsConstant.HMS_SDK_BASE_API_CALLED, r0);
    }
}
