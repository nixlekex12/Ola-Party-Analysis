package com.huawei.hms.push.utils;

import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;

/* JADX INFO: loaded from: classes4.dex */
public final class PushBiUtil {
    public PushBiUtil() {
    }

    public static String reportEntry(Context r1, String r2) {
        return HiAnalyticsClient.reportEntry(r1, r2, 60500300);
    }

    public static void reportExit(Context r6, String r7, ResponseErrorCode r8) {
        HiAnalyticsClient.reportExit(r6, r7, r8.getTransactionId(), r8.getStatusCode(), r8.getErrorCode(), 60500300);
    }

    public static void reportExit(Context r7, String r8, String r9, int r10) {
        HiAnalyticsClient.reportExit(r7, r8, r9, Status.SUCCESS.getStatusCode(), r10, 60500300);
    }

    public static void reportExit(Context r7, String r8, String r9, ErrorEnum r10) {
        HiAnalyticsClient.reportExit(r7, r8, r9, Status.SUCCESS.getStatusCode(), r10.getExternalCode(), 60500300);
    }
}
