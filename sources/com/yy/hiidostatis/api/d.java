package com.yy.hiidostatis.api;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.inner.util.k;
import com.yy.hiidostatis.inner.util.n;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public int a;
    private com.yy.hiidostatis.defs.controller.g b;
    private com.yy.hiidostatis.defs.obj.d c;
    private AtomicInteger d;
    private long e;
    private String f;
    private String g;
    private String h;
    private String i;
    private Context j;
    private String k;
    private String l;

    public d(Context r3, int r4, com.yy.hiidostatis.defs.controller.g r5, long r6, String r8, String r9, String r10, String r11, String r12) {
        this.d = new AtomicInteger(0);
        this.a = r4;
        this.b = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r3;
        this.k = r12;
        this.c = new com.yy.hiidostatis.defs.obj.d(r4);
    }

    private com.yy.hiidostatis.api.sample.a b(String r6, int r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, Map<String, String> r15) {
        if (HiidoSDK.o().m() != null) goto L5;
        long r0 = 0;
    L7:
        return new com.yy.hiidostatis.api.sample.a("mmetric").a(RemoteMessageConst.FROM, this.h).a("app", this.i).a("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(this.j)).a("uid", String.valueOf(r0)).a("appkey", this.f).a("ver", this.g).a("sys", String.valueOf(2)).a("sjp", com.yy.hiidostatis.inner.util.a.B(this.j)).a("sjm", com.yy.hiidostatis.inner.util.a.A(this.j)).a("mbos", com.yy.hiidostatis.inner.util.a.v()).a("mbl", com.yy.hiidostatis.inner.util.a.n()).a("sr", com.yy.hiidostatis.inner.util.a.z(this.j)).a("mac", com.yy.hiidostatis.inner.util.a.q(this.j)).a("imei", com.yy.hiidostatis.inner.util.a.l(this.j)).a("sdkver", "3.7.9-duowan").a(CrashHianalyticsData.TIME, String.valueOf(System.currentTimeMillis())).a("arid", com.yy.hiidostatis.inner.util.a.b(this.j)).a("net", String.valueOf(com.yy.hiidostatis.inner.util.a.t(this.j))).a("ntm", com.yy.hiidostatis.inner.util.a.u(this.j)).a("scode", String.valueOf(r7)).a("uri", r8).a("ret", r9).a("reqtime", r10).a("countName", r11).a("count", r12).a("invokecount", r13).a("topic", r14).a("metricsType", r6).b(r15);
    L5:
        r0 = HiidoSDK.o().m().a();
        goto L7
    }

    private String c(String r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        return r1;
    }

    private void h(com.yy.hiidostatis.defs.obj.d r5) {
        Iterator<JSONObject> r6 = r5.e().iterator();     // Catch: Throwable -> L9
    L4:
        if (r6.hasNext() == false) goto L19;
        String r0 = j(r6.next());     // Catch: Throwable -> L9
        if (r0 == null) goto L4;
        this.b.u(r0, this.e);     // Catch: Throwable -> L9
        goto L4
    L19:
        return;
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }

    private boolean i(String r1, int r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, Map<String, String> r10) {
        com.yy.hiidostatis.api.sample.a r11 = b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
        return HiidoSDK.o().n().d().a(r11);
    }

    private String j(JSONObject r12) {
        StatisContent r6 = new StatisContent();     // Catch: Throwable -> L31
        String r7 = String.valueOf(n.q());     // Catch: Throwable -> L31
        r6.h("act", "mmetric");     // Catch: Throwable -> L31
        r6.h(CrashHianalyticsData.TIME, r7);     // Catch: Throwable -> L31
        r6.h("key", com.yy.hiidostatis.inner.implementation.b.a("mmetric", r7));     // Catch: Throwable -> L31
        r6.h("appkey", this.f);     // Catch: Throwable -> L31
        r6.h("ver", c(this.g));     // Catch: Throwable -> L31
        r6.h("sdkver", c(this.k));     // Catch: Throwable -> L31
        r6.f("sys", 2);     // Catch: Throwable -> L31
        String r8 = this.l;     // Catch: Throwable -> L31
        if (r8 != null) goto L6;
        r8 = com.yy.hiidostatis.inner.util.a.v();     // Catch: Throwable -> L31
        this.l = r8;     // Catch: Throwable -> L31
    L6:
        r6.h("osver", c(r8));     // Catch: Throwable -> L31
        r6.h("model", c(Build.MODEL));     // Catch: Throwable -> L31
        r6.f("net", com.yy.hiidostatis.inner.util.a.t(this.j));     // Catch: Throwable -> L31
        r6.h("ntm", com.yy.hiidostatis.inner.util.a.u(this.j));     // Catch: Throwable -> L31
        r6.h("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(this.j));     // Catch: Throwable -> L31
        r6.h("imei", com.yy.hiidostatis.inner.implementation.b.f(this.j));     // Catch: Throwable -> L31
        r6.h("imei1", com.yy.hiidostatis.inner.implementation.b.g(this.j));     // Catch: Throwable -> L31
        r6.h("mac", com.yy.hiidostatis.inner.implementation.b.h(this.j));     // Catch: Throwable -> L31
        r6.h("sjp", com.yy.hiidostatis.inner.util.a.B(this.j));     // Catch: Throwable -> L31
        r6.h("guid", k.a());     // Catch: Throwable -> L31
        long r9 = System.currentTimeMillis();     // Catch: Throwable -> L31
        r9 = r12.getLong("clienttime");     // Catch: Throwable -> L9
    L11:
        r6.h("clienttime", String.valueOf(r9 / 1000));     // Catch: Throwable -> L31
        if (r12.has("reqdata") == false) goto L14;
        JSONArray r0 = r12.getJSONArray("reqdata");     // Catch: Throwable -> L31
    L16:
        if (r12.has("counterdata") == false) goto L18;
        JSONArray r1 = r12.getJSONArray("counterdata");     // Catch: Throwable -> L31
    L20:
        if (r12.has("flatdata") == false) goto L22;
        JSONArray r13 = r12.getJSONArray("flatdata");     // Catch: Throwable -> L31
    L23:
        if (r0 == null) goto L25;
        r6.h("reqdata", c(r0.toString()));     // Catch: Throwable -> L31
    L25:
        if (r1 == null) goto L27;
        r6.h("counterdata", c(r1.toString()));     // Catch: Throwable -> L31
    L27:
        if (r13 == null) goto L29;
        r6.h("flatdata", c(r13.toString()));     // Catch: Throwable -> L31
    L29:
        return r6.toString();
    L22:
        r13 = null;
        goto L23
    L18:
        r1 = null;
        goto L20
    L14:
        r0 = null;
        goto L16
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);     // Catch: Throwable -> L31
    L31:
        return null;
    }

    public com.yy.hiidostatis.defs.obj.d a() {
        monitor-enter(this);
        int r0 = this.d.get();     // Catch: Throwable -> L9
        int r1 = this.a;     // Catch: Throwable -> L9
        if (r0 <= r1) goto L6;
        com.yy.hiidostatis.defs.obj.d r2 = this.c;     // Catch: Throwable -> L9
        this.c = new com.yy.hiidostatis.defs.obj.d(r1);     // Catch: Throwable -> L9
        this.d.set(0);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return r2;
    L6:
        r2 = null;
    L9:
        th = move-exception;
        throw th;
    }

    public void d(int r8, String r9, String r10, long r11) {
        e(r8, r9, r10, r11, 1);
    }

    public void e(int r13, String r14, String r15, long r16, int r18) {
        com.yy.hiidostatis.inner.util.log.c.b(this, "reportCount starts sampling", new Object[0]);
        if (i("reportCount", r13, r14, "", "", r15, String.valueOf(r16), String.valueOf(r18), "", null) == true) goto L5;
        return;
    L5:
        com.yy.hiidostatis.defs.obj.b r0 = new com.yy.hiidostatis.defs.obj.b(r13, r14, r15);
        r0.b(r16, r18);
        if (this.c.b(r0) == true) goto L8;
        return;
    L8:
        if (this.d.incrementAndGet() <= this.a) goto L14;
        com.yy.hiidostatis.defs.obj.d r1 = a();
        if (r1 == null) goto L15;
        h(r1);
        return;
    L15:
        return;
    }

    public void f(int r13, String r14, long r15, String r17, Map<String, String> r18) {
        com.yy.hiidostatis.inner.util.log.c.b(this, "reportReturnCode starts sampling", new Object[0]);
        if (i("reportReturnCode", r13, r14, r17, String.valueOf(r15), "", "", "", "", r18) == true) goto L5;
        return;
    L5:
        com.yy.hiidostatis.defs.obj.a r0 = new com.yy.hiidostatis.defs.obj.a(r13, r14, r15, r17, r18);
        this.c.a(r0);
        if (this.d.incrementAndGet() <= this.a) goto L11;
        com.yy.hiidostatis.defs.obj.d r1 = a();
        if (r1 == null) goto L12;
        h(r1);
        return;
    L12:
        return;
    }

    public void g() {
        com.yy.hiidostatis.defs.obj.d r0 = this.c;
        this.c = new com.yy.hiidostatis.defs.obj.d(this.a);
        this.d.set(0);
        if (r0.d() == true) goto L6;
        h(r0);
        return;
    }
}
