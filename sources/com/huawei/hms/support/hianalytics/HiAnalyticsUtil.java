package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HiAnalyticsUtil {
    private static final Object a = null;
    private static HiAnalyticsUtil b;
    private static HiAnalyticsUtils c;

    static {
        a = new Object();
    }

    public HiAnalyticsUtil() {
    }

    private String a(Context r4, String r5) {
        return "01|" + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r4.getPackageName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + Util.getAppId(r4) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + 60500300 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r5;
    }

    public static HiAnalyticsUtil getInstance() {
        Object r0 = a;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new HiAnalyticsUtil();     // Catch: Throwable -> L10
        c = HiAnalyticsUtils.getInstance();     // Catch: Throwable -> L10
    L7:
        HiAnalyticsUtil r1 = b;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    public static Map<String, String> getMapFromForegroundResponseHeader(ResponseHeader r3) {
        HashMap r0 = new HashMap();
        if (r3 != null) goto L5;
        return r0;
    L5:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r3.getTransactionId());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r3.getActualAppID());
        r0.put("service", r3.getSrvName());
        r0.put("apiName", r3.getApiName());
        r0.put("package", r3.getPkgName());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(r3.getStatusCode()));
        r0.put("result", String.valueOf(r3.getErrorCode()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON, r3.getErrorReason());
        r0.put("callTime", String.valueOf(System.currentTimeMillis()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.5.0.300");
        return r0;
    }

    public static Map<String, String> getMapFromRequestHeader(ResponseHeader r4) {
        HashMap r0 = new HashMap();
        if (r4 != null) goto L5;
        return r0;
    L5:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r4.getTransactionId());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r4.getActualAppID());
        r0.put("service", r4.getSrvName());
        String r1 = r4.getApiName();
        if (TextUtils.isEmpty(r1) == true) goto L10;
        String[] r2 = r1.split("\\.");
        if (r2.length < 2) goto L10;
        r0.put("apiName", r2[1]);
    L10:
        r0.put("package", r4.getPkgName());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, String.valueOf(r4.getStatusCode()));
        r0.put("result", String.valueOf(r4.getErrorCode()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON, r4.getErrorReason());
        r0.put("callTime", String.valueOf(System.currentTimeMillis()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.5.0.300");
        return r0;
    }

    public static String versionCodeToName(String r0) {
        return HiAnalyticsUtils.versionCodeToName(r0);
    }

    @Deprecated
    public Map<String, String> getMapForBi(Context r6, String r7) {
        HashMap r0 = new HashMap();
        String[] r1 = r7.split("\\.");
        if (r1.length < 2) goto L5;
        String r2 = r1[0];
        String r3 = r1[1];
        String r4 = Util.getAppId(r6);
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, TransactionIdCreater.getId(r4, r7));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r4);
        r0.put("service", r2);
        r0.put("apiName", r3);
        r0.put("package", r6.getPackageName());
        r0.put("version", "6.5.0.300");
        r0.put("callTime", String.valueOf(System.currentTimeMillis()));
    L5:
        return r0;
    }

    public Map<String, String> getMapFromForegroundRequestHeader(RequestHeader r4) {
        HashMap r0 = new HashMap();
        if (r4 != null) goto L5;
        return r0;
    L5:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r4.getTransactionId());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r4.getActualAppID());
        r0.put("service", r4.getSrvName());
        r0.put("apiName", r4.getApiName());
        r0.put("package", r4.getPkgName());
        r0.put("callTime", String.valueOf(System.currentTimeMillis()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.5.0.300");
        return r0;
    }

    public Map<String, String> getMapFromRequestHeader(RequestHeader r5) {
        HashMap r0 = new HashMap();
        if (r5 != null) goto L5;
        return r0;
    L5:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, r5.getTransactionId());
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r5.getActualAppID());
        r0.put("service", r5.getSrvName());
        String r1 = r5.getApiName();
        if (TextUtils.isEmpty(r1) == true) goto L10;
        String[] r2 = r1.split("\\.");
        if (r2.length < 2) goto L10;
        r0.put("apiName", r2[1]);
    L10:
        r0.put("package", r5.getPkgName());
        r0.put("callTime", String.valueOf(System.currentTimeMillis()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION, "6.5.0.300");
        return r0;
    }

    @Deprecated
    public boolean hasError() {
        if (SystemUtils.isChinaROM() == true) goto L6;
        HMSLog.i("HiAnalyticsUtil", "not ChinaROM ");
        return true;
    L6:
        return false;
    }

    public boolean hasError(Context r2) {
        return c.hasError(r2);
    }

    public void onBuoyEvent(Context r2, String r3, String r4) {
        c.onBuoyEvent(r2, r3, r4);
    }

    public void onEvent(Context r1, String r2, String r3) {
        if (r1 == null) goto L5;
        onEvent2(r1, r2, a(r1, r3));
        return;
    }

    public void onEvent(Context r2, String r3, Map<String, String> r4) {
        c.onEvent(r2, r3, r4);
    }

    public void onEvent2(Context r2, String r3, String r4) {
        c.onEvent2(r2, r3, r4);
    }

    public void onNewEvent(Context r2, String r3, Map r4) {
        c.onNewEvent(r2, r3, r4);
    }
}
