package com.yy.base.okhttp.stat;

import com.hiyo.grace.w1;
import com.hiyo.netquality.api.GraceNetQualityService;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.metric.b;
import com.yy.base.metric.j;
import com.yy.base.utils.p1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements w1 {

    @NotNull
    public static final C0819a a = null;

    /* JADX INFO: renamed from: com.yy.base.okhttp.stat.a$a, reason: collision with other inner class name */
    public static final class C0819a {
        private C0819a() {
        }

        public /* synthetic */ C0819a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C0819a(null);
    }

    public a() {
    }

    private final void a(Map<String, String> r8, String r9) {
        m.l("GraceStatEventHandler", "act =" + r9, new Object[]{";value:" + r8});     // Catch: Exception -> L9
        String r1 = r8.get("host");     // Catch: Exception -> L9
        if (Intrinsics.c("100", r8.get("traffic")) == false) goto L6;
        String r10 = "1";
    L7:
        j r11 = j.g.e();     // Catch: Exception -> L9
        r11.n(r10);     // Catch: Exception -> L9
        r11.p(0);     // Catch: Exception -> L9
        r11.q("GraceService/" + r9 + "/" + r1);     // Catch: Exception -> L9
        StatReporter.i(r11);     // Catch: Exception -> L9
        return;
    L6:
        r10 = "0";
    }

    private final void b(Map<String, String> r9, String r10) {
        m.l("GraceStatEventHandler", "act =" + r10, new Object[]{";value:" + r9});     // Catch: Exception -> L8
        String r2 = r9.get("host");     // Catch: Exception -> L8
        HashMap r11 = new HashMap();     // Catch: Exception -> L8
        String r1 = r9.get("retry_time");     // Catch: Exception -> L8
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        r11.put("retry_time", r1);     // Catch: Exception -> L8
        j r0 = j.g.e();     // Catch: Exception -> L8
        r0.n(r9.get("result"));     // Catch: Exception -> L8
        r0.p(0);     // Catch: Exception -> L8
        r0.o(r11);     // Catch: Exception -> L8
        r0.q("GraceService/" + r10 + "/" + r2);     // Catch: Exception -> L8
        StatReporter.i(r0);     // Catch: Exception -> L8
        return;
    }

    private final void c(Map<String, String> r9, String r10) {
        String r1 = r9.get(RemoteMessageConst.Notification.URL);
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        com.yy.base.metric.a r2 = com.yy.base.metric.a.p.e();
        r2.w(r10);
        HashMap r11 = new HashMap();
        Iterator<Map.Entry<String, String>> r3 = r9.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<String, String> r4 = r3.next();
        String r5 = r4.getKey();
        String r6 = r4.getValue();
        if (r6 == null) goto L7;
        r11.put(r5, r6);
        goto L7
    L11:
        String r7 = "0";
        if (r9.containsKey("json_map") == true) goto L22;
        JSONObject r8 = com.yy.base.utils.json.a.e();
        r8.put("cacheStatus", r9.get("cacheStatus"));     // Catch: Exception -> L20
        if (g.t == false) goto L17;
        Object r12 = "0";
    L18:
        r8.put("isForeground", r12);     // Catch: Exception -> L20
        r8.put("net_quality_type", GraceNetQualityService.a.b().g().name());     // Catch: Exception -> L20
        String r0 = r8.toString();     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r0, "extra.toString()");     // Catch: Exception -> L20
        r11.put("json_map", r0);     // Catch: Exception -> L20
        goto L22
    L17:
        r12 = "1";
    L20:
        e = move-exception;
        m.c("GraceStatEventHandler", "stat request info error", e, new Object[0]);
    L22:
        r2.x(r11);
        StatReporter.i(r2);
        String r13 = r9.get("biztype");
        String r14 = r9.get("status");
        String r15 = r9.get("temp_1");
        if (r15 != null) goto L26;
        r15 = "0";
    L26:
        if (p1.n(r14, "1") == false) goto L31;
        String r16 = r9.get("code");
        if (r16 == null) goto L31;
        r7 = r16;
    L31:
        String r17 = r9.get("remoteip");
        b r18 = b.i.e();
        r18.t(r1);
        r18.q(r17);
        r18.s(Long.parseLong(r15));     // Catch: Exception -> L34
    L35:
        r18.p(r7);
        r18.o(r13);
        r18.r(r14);
        StatReporter.i(r18);
        return;
    L34:
        r18.s(0);
        goto L35
    }

    @Override // com.hiyo.grace.w1
    public boolean isSwitchOn() {
        return true;
    }

    @Override // com.hiyo.grace.w1
    public void stat(@NotNull Map<String, String> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r3, "act");
        if (Intrinsics.c(r3, "backup") == false) goto L6;
        a(r2, r3);
        return;
    L6:
        if (Intrinsics.c(r3, "detector") == false) goto L8;
        b(r2, r3);
        return;
    L8:
        c(r2, r3);
    }
}
