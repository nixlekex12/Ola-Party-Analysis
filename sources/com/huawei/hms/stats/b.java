package com.huawei.hms.stats;

import android.content.Context;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hms.utils.HMSBIInitializer;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static HiAnalyticsInstance a;

    public static HiAnalyticsInstance a(Context r0) {
        HiAnalyticsInstance r1 = HMSBIInitializer.getInstance(r0).getAnalyticsInstance();
        a = r1;
        return r1;
    }

    public static void a(Context r0, int r1) {
        if (a(r0) == null) goto L6;
        a.onReport(r1);
        return;
    }

    public static void a(Context r0, int r1, String r2, LinkedHashMap<String, String> r3) {
        if (a(r0) == null) goto L6;
        a.onEvent(r1, r2, r3);
        return;
    }

    public static void a(Context r1, String r2, String r3) {
        if (a(r1) == null) goto L6;
        a.onEvent(r1, r2, r3);
        return;
    }
}
