package com.yy.base.okhttp.websocket.ws;

import com.yy.base.g;
import com.yy.base.metric.StatReporter;
import com.yy.base.metric.j;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static void a(long r9, String r11, String r12, int r13, int r14, int r15, String r16, int r17, String r18, String r19, String r20, long r21, long r23, long r25, String r27, String r28, boolean r29) {
        HashMap r4 = new HashMap();
        r4.put("code", String.valueOf(r9));
        r4.put("sname", r11);
        r4.put("method", r12);
        r4.put("send_size", r13 + "");
        r4.put("receive_size", r14 + "");
        r4.put("retry_times", r15 + "");
        if (g.t == false) goto L5;
        String r5 = "1";
    L6:
        r4.put("is_front", r5);
        r4.put("req_type", r16);
        r4.put("cur_queue_length", r17 + "");
        r4.put("err_msg", r18 + "_" + r19);
        StringBuilder r6 = new StringBuilder();
        r6.append("");
        r6.append(r21);
        r4.put("net_rt", r6.toString());
        r4.put("data_parse", "" + r23);
        r4.put("biz_time", "" + r25);
        r4.put("host", r20);
        r4.put("net_lib", r28);
        r4.put("req_life_cycle", r27);
        j r7 = j.m();
        if (r29 == false) goto L9;
        StringBuilder r8 = new StringBuilder();
        String r10 = "kmm_rpc_";
    L10:
        r8.append(r10);
        r8.append(r16);
        r8.append("/");
        r8.append(r12);
        r7.q(r8.toString());
        r7.n(String.valueOf(r9));
        r7.p(r21);
        r7.o(r4);
        StatReporter.i(r7);
        return;
    L9:
        r8 = new StringBuilder();
        r10 = "rpc_";
        goto L10
    L5:
        r5 = "0";
        goto L6
    }

    public static void b(String r5, String r6, long r7, String r9, String r10, int r11, int r12, String r13, long r14, long r16, String r18, String r19) {
        HashMap r0 = new HashMap();
        r0.put("code", r12 + "");
        r0.put("use_time", r7 + "");
        r0.put("sname", r5);
        r0.put("retry_times", r11 + "");
        r0.put("err_msg", r9 + "_" + r10);
        if (g.t == false) goto L5;
        String r1 = "1";
    L6:
        r0.put("is_front", r1);
        r0.put("method_uri", r6);
        r0.put("req_type", r13);
        r0.put("biz_time", r14 + "");
        r0.put("data_parse_time", r16 + "");
        r0.put("net_lib", r19);
        r0.put("req_life_cycle", r18);
        com.yy.base.metric.a r2 = com.yy.base.metric.a.v();
        r2.w("rpcperf");
        r2.x(r0);
        StatReporter.i(r2);
        return;
    L5:
        r1 = "0";
        goto L6
    }

    public static void c(String r15, String r16, long r17, String r19, String r20, int r21, int r22, String r23, String r24) {
        b(r15, r16, r17, r19, r20, r21, r22, "", r17, r17, r23, r24);
    }

    public static void d(long r5, String r7, String r8, String r9, long r10, int r12, int r13, int r14, long r15, long r17, int r19, String r20, String r21) {
        HashMap r0 = new HashMap();
        r0.put("code", r5 + "");
        r0.put("use_time", r10 + "");
        r0.put("sname", r7);
        r0.put("send_size", r12 + "");
        r0.put("receive_size", r13 + "");
        r0.put("retry_times", r14 + "");
        r0.put("method_uri", r8);
        if (g.t == false) goto L5;
        String r1 = "1";
    L6:
        r0.put("is_front", r1);
        r0.put("req_type", r9);
        r0.put("biz_time", r15 + "");
        r0.put("data_parse_time", r17 + "");
        r0.put("cur_queue_length", r19 + "");
        r0.put("net_lib", r21);
        r0.put("req_life_cycle", r20);
        com.yy.base.metric.a r2 = com.yy.base.metric.a.v();
        r2.w("rpcperf");
        r2.x(r0);
        StatReporter.i(r2);
        return;
    L5:
        r1 = "0";
        goto L6
    }

    public static void e(String r17, String r18, String r19, long r20, int r22, int r23, int r24, String r25, String r26) {
        d(0, r17, r18, r19, r20, r22, r23, r24, r20, r20, -1, r25, r26);
    }
}
