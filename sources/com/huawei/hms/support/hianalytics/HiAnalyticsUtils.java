package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hianalytics.util.HiAnalyticTools;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.c;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HiAnalyticsUtils {
    public static final Object c = null;
    public static final Object d = null;
    public static HiAnalyticsUtils e;
    public int a;
    public boolean b;

    static {
        c = new Object();
        d = new Object();
    }

    public HiAnalyticsUtils() {
        this.a = 0;
        this.b = c.a();
    }

    public static LinkedHashMap<String, String> a(Map<String, String> r3) {
        LinkedHashMap<String, String> r0 = new LinkedHashMap();
        if (r3 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r3.size() <= 0) goto L10;
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<String, String> r1 = r4.next();
        r0.put(r1.getKey(), r1.getValue());
        goto L8
    }

    public static HiAnalyticsUtils getInstance() {
        Object r0 = c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L7;
        e = new HiAnalyticsUtils();     // Catch: Throwable -> L10
    L7:
        HiAnalyticsUtils r1 = e;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    public static String versionCodeToName(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L10:
        return "";
    L5:
        if (r5.length() != 8) goto L7;
    L12:
        Integer.parseInt(r5);     // Catch: NumberFormatException -> L11
        return Integer.parseInt(r5.substring(0, r5.length() - 7)) + "." + Integer.parseInt(r5.substring(r5.length() - 7, r5.length() - 5)) + "." + Integer.parseInt(r5.substring(r5.length() - 5, r5.length() - 3)) + "." + Integer.parseInt(r5.substring(r5.length() - 3));
    L7:
        if (r5.length() != 9) goto L10;
        goto L10
    }

    public final void a(Context r5) {
        Object r0 = d;
        monitor-enter(r0);
        int r1 = this.a;     // Catch: Throwable -> L13
        if (r1 >= 60) goto L7;
        this.a = r1 + 1;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L7:
        this.a = 0;     // Catch: Throwable -> L13
        if (this.b == true) goto L10;
        HmsHiAnalyticsUtils.onReport();     // Catch: Throwable -> L13
        goto L11
    L10:
        com.huawei.hms.stats.b.a(r5, 0);     // Catch: Throwable -> L13
        com.huawei.hms.stats.b.a(r5, 1);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public void enableLog() {
        HMSLog.i("HiAnalyticsUtils", "Enable Log");
        if (this.b == true) goto L5;
        HmsHiAnalyticsUtils.enableLog();
        return;
    L5:
        HMSLog.i("HiAnalyticsUtils", "cp needs to pass in the context, this method is not supported");
    }

    public void enableLog(Context r3) {
        HMSLog.i("HiAnalyticsUtils", "Enable Log");
        if (this.b == true) goto L5;
        HmsHiAnalyticsUtils.enableLog();
        return;
    L5:
        HiAnalyticTools.enableLog(r3);
    }

    public boolean getInitFlag() {
        if (this.b == true) goto L7;
        return HmsHiAnalyticsUtils.getInitFlag();
    L7:
        return HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    public boolean hasError(Context r1) {
        return com.huawei.hms.stats.a.c(r1);
    }

    public void onBuoyEvent(Context r2, String r3, String r4) {
        if (hasError(r2) == false) goto L5;
        return;
    L5:
        if (r2 == null) goto L8;
        onEvent2(r2, r3, r4);
        return;
    }

    public void onEvent(Context r4, String r5, Map<String, String> r6) {
        if (hasError(r4) == false) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.isEmpty() == true) goto L19;
        if (r4 != null) goto L10;
        return;
    L10:
        if (getInitFlag() == true) goto L13;
        return;
    L13:
        if (this.b == true) goto L15;
        HmsHiAnalyticsUtils.onEvent(0, r5, a(r6));
        HmsHiAnalyticsUtils.onEvent(1, r5, a(r6));
    L16:
        a(r4);
        return;
    L15:
        com.huawei.hms.stats.b.a(r4, 0, r5, a(r6));
        com.huawei.hms.stats.b.a(r4, 1, r5, a(r6));
        goto L16
    }

    public void onEvent2(Context r2, String r3, String r4) {
        if (hasError(r2) == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        if (getInitFlag() == true) goto L10;
        return;
    L10:
        if (this.b == true) goto L12;
        HmsHiAnalyticsUtils.onEvent(r2, r3, r4);
        return;
    L12:
        com.huawei.hms.stats.b.a(r2, r3, r4);
    }

    public void onNewEvent(Context r4, String r5, Map r6) {
        if (hasError(r4) == false) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.isEmpty() == true) goto L19;
        if (r4 != null) goto L10;
        return;
    L10:
        if (getInitFlag() == true) goto L13;
        return;
    L13:
        if (this.b == true) goto L15;
        HmsHiAnalyticsUtils.onEvent(0, r5, a(r6));
        HmsHiAnalyticsUtils.onEvent(1, r5, a(r6));
    L16:
        a(r4);
        return;
    L15:
        com.huawei.hms.stats.b.a(r4, 0, r5, a(r6));
        com.huawei.hms.stats.b.a(r4, 1, r5, a(r6));
        goto L16
    }

    public void onNewEvent(Context r2, String r3, Map r4, int r5) {
        if (hasError(r2) == false) goto L5;
        return;
    L5:
        if (r5 != 0) goto L7;
    L10:
        if (r4 != null) goto L12;
        return;
    L12:
        if (r4.isEmpty() == true) goto L24;
        if (r2 != null) goto L15;
        return;
    L15:
        if (getInitFlag() == false) goto L26;
        boolean r0 = this.b;
        LinkedHashMap<String, String> r6 = a(r4);
        if (r0 == true) goto L20;
        HmsHiAnalyticsUtils.onEvent(r5, r3, r6);
    L21:
        a(r2);
        return;
    L20:
        com.huawei.hms.stats.b.a(r2, r5, r3, r6);
        goto L21
    L26:
        return;
    L24:
        return;
    L7:
        if (r5 == 1) goto L10;
        HMSLog.e("HiAnalyticsUtils", "Data reporting type is not supported");
    }

    public void onReport(Context r4, String r5, Map r6) {
        if (hasError(r4) == false) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.isEmpty() == true) goto L18;
        if (r4 != null) goto L10;
        return;
    L10:
        if (getInitFlag() == true) goto L13;
        return;
    L13:
        if (this.b == true) goto L15;
        HmsHiAnalyticsUtils.onEvent(0, r5, a(r6));
        HmsHiAnalyticsUtils.onEvent(1, r5, a(r6));
        HmsHiAnalyticsUtils.onReport();
        return;
    L15:
        com.huawei.hms.stats.b.a(r4, 0, r5, a(r6));
        com.huawei.hms.stats.b.a(r4, 1, r5, a(r6));
        com.huawei.hms.stats.b.a(r4, 0);
        com.huawei.hms.stats.b.a(r4, 1);
        return;
    }

    public void onReport(Context r2, String r3, Map r4, int r5) {
        if (hasError(r2) == false) goto L5;
        return;
    L5:
        if (r5 != 0) goto L7;
    L10:
        if (r4 != null) goto L12;
        return;
    L12:
        if (r4.isEmpty() == true) goto L23;
        if (r2 != null) goto L15;
        return;
    L15:
        if (getInitFlag() == true) goto L18;
        return;
    L18:
        if (this.b == true) goto L20;
        HmsHiAnalyticsUtils.onEvent(r5, r3, a(r4));
        HmsHiAnalyticsUtils.onReport();
        return;
    L20:
        com.huawei.hms.stats.b.a(r2, r5, r3, a(r4));
        com.huawei.hms.stats.b.a(r2, r5);
        return;
    L23:
        return;
    L7:
        if (r5 == 1) goto L10;
        HMSLog.e("HiAnalyticsUtils", "Data reporting type is not supported");
    }
}
