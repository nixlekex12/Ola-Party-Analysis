package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static final Object a = null;
    public static boolean b;
    public static boolean c;

    static {
        a = new Object();
    }

    public static boolean a() {
        Object r0 = a;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (b == false) goto L22;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return c;
    L22:
        Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");     // Catch: ClassNotFoundException -> L9 Throwable -> L17
    L11:
        b = true;     // Catch: Throwable -> L17
        HMSLog.i("HianalyticsExist", "hianalytics exist: " + c);     // Catch: Throwable -> L17
    L10:
        HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");     // Catch: Throwable -> L17
        goto L11
    }
}
