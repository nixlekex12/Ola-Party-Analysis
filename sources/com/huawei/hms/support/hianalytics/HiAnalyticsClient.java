package com.huawei.hms.support.hianalytics;

import android.content.Context;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.utils.Util;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HiAnalyticsClient extends a {
    public HiAnalyticsClient() {
    }

    @Deprecated
    public static String reportEntry(Context r2, String r3) {
        return reportEntry(r2, r3, Util.getAppId(r2), 0);
    }

    public static String reportEntry(Context r1, String r2, int r3) {
        return reportEntry(r1, r2, Util.getAppId(r1), r3);
    }

    public static String reportEntry(Context r2, String r3, String r4, int r5) {
        String r0 = TransactionIdCreater.getId(r4, r3);
        Map<String, String> r6 = a.getMapForBi(r2, r3);
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r4);
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r0);
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.REQUEST);
        r6.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(r5)));
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r2, HiAnalyticsConstant.HMS_SDK_KIT_API_CALLED, r6);
        return r0;
    }

    public static void reportExit(Context r7, String r8, String r9, int r10, int r11) {
        reportExit(r7, r8, r9, Util.getAppId(r7), r10, r11, 0);
    }

    public static void reportExit(Context r7, String r8, String r9, int r10, int r11, int r12) {
        reportExit(r7, r8, r9, Util.getAppId(r7), r10, r11, r12);
    }

    public static void reportExit(Context r1, String r2, String r3, String r4, int r5, int r6, int r7) {
        Map<String, String> r8 = a.getMapForBi(r1, r2);
        r8.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r4);
        r8.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r3);
        r8.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, HiAnalyticsConstant.Direction.RESPONSE);
        r8.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(r5));
        r8.put("result", String.valueOf(r6));
        r8.put("version", HiAnalyticsUtil.versionCodeToName(String.valueOf(r7)));
        r8.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Util.getSystemProperties("ro.logsystem.usertype", ""));
        HiAnalyticsUtil.getInstance().onNewEvent(r1, HiAnalyticsConstant.HMS_SDK_KIT_API_CALLED, r8);
    }
}
