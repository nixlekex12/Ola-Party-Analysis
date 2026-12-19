package com.yy.base.okhttp.websocket.ws;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.metric.StatReporter;
import com.yy.base.utils.network.g;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static String a() {
        return g.F(com.yy.base.g.b);
    }

    public static void b(String r7, String r8, boolean r9, boolean r10, int r11, long r12, int r14, String r15, int r16, long r17, long r19) {
        HashMap r0 = new HashMap();
        r0.put("code", r16 + "");
        r0.put("net_lib", r7);
        r0.put(RemoteMessageConst.Notification.URL, r8);
        r0.put("connect_times", r11 + "");
        r0.put("use_time", r12 + "");
        r0.put("pong_times", r14 + "");
        r0.put("err_msg", r15);
        String r1 = "1";
        if (r9 == false) goto L5;
        Object r4 = "1";
    L6:
        r0.put("connect_status", r4);
        if (r10 == false) goto L9;
        Object r5 = "1";
    L10:
        r0.put("is_first", r5);
        r0.put("session_id", r17 + "");
        r0.put("session_duration", r19 + "");
        if (com.yy.base.g.t == true) goto L14;
        r1 = "0";
    L14:
        r0.put("is_front", r1);
        r0.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, a());
        com.yy.base.metric.a r2 = com.yy.base.metric.a.v();
        r2.w("wsperf");
        r2.x(r0);
        StatReporter.i(r2);
        return;
    L9:
        r5 = "0";
        goto L10
    L5:
        r4 = "0";
        goto L6
    }

    public static void c(String r3, String r4, int r5, long r6, int r8, boolean r9, long r10, long r12) {
        HashMap r0 = new HashMap();
        String r2 = "0";
        r0.put("code", "0");
        r0.put("net_lib", r3);
        r0.put(RemoteMessageConst.Notification.URL, r4);
        r0.put("connect_times", r5 + "");
        r0.put("use_time", r6 + "");
        r0.put("pong_times", r8 + "");
        r0.put("connect_status", "0");
        if (r9 == false) goto L5;
        Object r7 = "1";
    L6:
        r0.put("is_first", r7);
        r0.put("session_id", r10 + "");
        r0.put("session_duration", r12 + "");
        if (com.yy.base.g.t == false) goto L9;
        r2 = "1";
    L9:
        r0.put("is_front", r2);
        r0.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, a());
        com.yy.base.metric.a r11 = com.yy.base.metric.a.v();
        r11.w("wsperf");
        r11.x(r0);
        StatReporter.i(r11);
        return;
    L5:
        r7 = "0";
        goto L6
    }
}
