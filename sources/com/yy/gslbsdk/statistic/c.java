package com.yy.gslbsdk.statistic;

import com.yy.gslbsdk.util.e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private int a;
    private String b;
    private List<String> c;
    private List<String> d;
    private int e;
    private int f;
    private int g;
    private final a h;
    private int i;
    private String j;
    private int k;
    private String l;
    private boolean m;
    private boolean n;
    private String o;
    private String p;

    public c() {
        this.h = new a();
        this.i = -1;
        this.j = "";
        this.k = -1;
        this.l = "";
    }

    public int a() {
        return this.g;
    }

    public List<String> b() {
        return this.c;
    }

    public List<String> c() {
        return this.d;
    }

    public void d(String r1) {
        this.b = r1;
    }

    public void e(int r1) {
        this.i = r1;
    }

    public void f(String r1) {
        this.j = r1;
    }

    public void g(int r1) {
        this.a = r1;
    }

    public void h(com.yy.gslbsdk.device.b r4) {
        com.yy.gslbsdk.control.b r0 = r4.d();
        this.l = "[" + r4.b() + "] " + r0.toString() + "";
        this.k = r4.c();
        this.m = r0.a();
        this.n = r0.b();
    }

    public void i(String r1) {
        this.o = r1;
    }

    public void j(String r1) {
        this.p = r1;
    }

    public void k(int r1) {
        this.e = r1;
    }

    public void l(int r1) {
        this.g = r1;
    }

    public void m(List<String> r1) {
        this.c = r1;
    }

    public void n(List<String> r1) {
        this.d = r1;
    }

    public void o(int r1) {
        this.f = r1;
    }

    public Map<String, String> p() {
        LinkedHashMap r0 = new LinkedHashMap();
        int r1 = this.i;     // Catch: Exception -> L30
        String r2 = this.j;     // Catch: Exception -> L30
        if (r1 == 0) goto L6;
    L19:
        r0.put("isp", String.valueOf(this.a));     // Catch: Exception -> L30
        r0.put("host", this.b);     // Catch: Exception -> L30
        List<String> r4 = this.c;     // Catch: Exception -> L30
        String r5 = "";
        if (r4 != null) goto L23;
        String r6 = "";
    L24:
        r0.put("srvIp", r6);     // Catch: Exception -> L30
        List<String> r7 = this.d;     // Catch: Exception -> L30
        if (r7 == null) goto L28;
        r5 = r7.toString();     // Catch: Exception -> L30
    L28:
        r0.put("srvIpV6", r5);     // Catch: Exception -> L30
        r0.put("reason", String.valueOf(this.e));     // Catch: Exception -> L30
        r0.put("ts", String.valueOf(this.f));     // Catch: Exception -> L30
        r0.put("requestTs", String.valueOf(this.g));     // Catch: Exception -> L30
        r0.put("code", String.valueOf(r1));     // Catch: Exception -> L30
        r0.put("err", r2);     // Catch: Exception -> L30
        r0.put("oldVer", this.p);     // Catch: Exception -> L30
        r0.put("newVer", this.o);     // Catch: Exception -> L30
        r0.put("network", this.l);     // Catch: Exception -> L30
        r0.put("netType", String.valueOf(this.k));     // Catch: Exception -> L30
        r0.putAll(this.h.a());     // Catch: Exception -> L30
    L32:
        return r0;
    L23:
        r6 = r4.toString();     // Catch: Exception -> L30
        goto L24
    L6:
        if (this.m == false) goto L13;
        List<String> r8 = this.c;     // Catch: Exception -> L30
        if (r8 != null) goto L10;
    L11:
        r2 = "response srv ip is empty";
        r1 = 2;
        goto L13
    L10:
        if (r8.isEmpty() == true) goto L11;
    L13:
        if (this.n == false) goto L19;
        List<String> r9 = this.d;     // Catch: Exception -> L30
        if (r9 != null) goto L17;
    L18:
        r2 = "response srv ipV6 is empty";
        r1 = 2;
        goto L19
    L17:
        if (r9.isEmpty() == false) goto L19;
    L30:
        e = move-exception;
        e.g("ProtocolStatInfo", e);
        goto L32
    }
}
