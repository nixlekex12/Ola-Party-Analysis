package com.yy.pushsvc.apm;

import com.joyy.apm.reporter.api.a;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.PushLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class ApmReportTools {
    private static a mApmReporter;

    public ApmReportTools() {
    }

    private static String changeCode(String r3) {
        if (r3.equals("0") == false) goto L7;
        String r1 = "-1";
    L16:
        if (r3.equals("200") == false) goto L20;
        return "0";
    L20:
        return r1;
    L12:
        r3 = r1;
        goto L14
    L7:
        r1 = r3;
    L14:
        return r3;
    }

    private static String getAppid() {
        int r1 = AppPushInfo.getYYKey(YYPush.getInstance().getContext());     // Catch: Throwable -> L7
        if (r1 == 0) goto L10;
        return String.valueOf(r1);
    L10:
        return "PUSH";
    L11:
        return "PUSH";
    }

    private static void reportApm(String r8, long r9, String r11, HashMap<String, String> r12) {
        if (mApmReporter == null) goto L9;
        String r13 = changeCode(r11);     // Catch: Throwable -> L6
        mApmReporter.a(50599, r8, r9, r13, r12);     // Catch: Throwable -> L6
        PushLog.inst().log("ApmReportTools,url = " + r8 + ",code=" + r13);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void reportBindUid(long r2, String r4) {
        reportApm(getAppid() + "/android/bindUid", r2, r4, null);
    }

    public static void reportLogin(long r2, String r4) {
        reportApm(getAppid() + "/android/pushLogin", r2, r4, null);
    }

    public static void reportOutLine(long r2, String r4) {
        reportApm(getAppid() + "/android/outLine", r2, r4, null);
    }

    public static void reportRegToken(long r2, String r4) {
        reportApm(getAppid() + "/android/registerChannel", r2, r4, null);
    }

    public static void reportTemplate(long r2, String r4) {
        reportApm(getAppid() + "/android/template", r2, r4, null);
    }

    public static void reportUnBindUid(long r2, String r4) {
        reportApm(getAppid() + "/android/unbindUid", r2, r4, null);
    }

    public static void setApmReporter(a r0) {
        mApmReporter = r0;
    }
}
