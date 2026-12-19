package com.yy.gslbsdk.statistic;

import android.text.TextUtils;
import com.yy.gslbsdk.util.e;
import com.yy.gslbsdk.util.g;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public final String a;
    public String b;
    public String c;
    public final List<String> d;
    public final List<String> e;
    public final List<String> f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final List<String> k;
    public final a l;
    public int m;
    public int n;
    public int o;
    public String p;
    public int q;
    public String r;

    public b(String r4) {
        this.b = "";
        this.c = "";
        this.d = new LinkedList();
        this.e = new LinkedList();
        this.f = new LinkedList();
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = new LinkedList();
        this.l = new a();
        this.m = 0;
        this.n = 0;
        this.o = -1;
        this.p = "";
        this.q = -1;
        this.r = "";
        this.a = r4;
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.a);
    }

    public void b(com.yy.gslbsdk.device.b r4) {
        this.r = "[" + r4.b() + "] " + r4.d().toString() + "";
        this.q = r4.c();
    }

    public void c(List<String> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L17;
        List<String> r0 = this.k;
        monitor-enter(r0);
        this.k.addAll(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public Map<String, String> d() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("requestId", g.a(this.a));     // Catch: Exception -> L12
        r0.put("uip", this.b);     // Catch: Exception -> L12
        r0.put("host", this.c);     // Catch: Exception -> L12
        r0.put("rsIp", this.d.toString());     // Catch: Exception -> L12
        r0.put("rsIpV4", this.e.toString());     // Catch: Exception -> L12
        r0.put("rsIpV6", this.f.toString());     // Catch: Exception -> L12
        r0.put("cacheType", String.valueOf(this.g));     // Catch: Exception -> L12
        r0.put("ts", String.valueOf(this.h));     // Catch: Exception -> L12
        r0.put("requestTs", String.valueOf(this.i));     // Catch: Exception -> L12
        r0.put("waitTs", String.valueOf(this.j));     // Catch: Exception -> L12
        List<String> r1 = this.k;     // Catch: Exception -> L12
        monitor-enter(r1);     // Catch: Exception -> L12
        r0.put("srvIp", this.k.toString());     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
        r0.put("async", String.valueOf(this.m));     // Catch: Exception -> L12
        r0.put("http", String.valueOf(this.n));     // Catch: Exception -> L12
        r0.put("httpErrCode", String.valueOf(this.o));     // Catch: Exception -> L12
        r0.put("httpErrMsg", this.p);     // Catch: Exception -> L12
        r0.put("netType", String.valueOf(this.q));     // Catch: Exception -> L12
        r0.put("network", this.r);     // Catch: Exception -> L12
        r0.putAll(this.l.a());     // Catch: Exception -> L12
    L14:
        return r0;
    L9:
        th = move-exception;
        throw th;     // Catch: Exception -> L12
    L12:
        e = move-exception;
        e.g("DnsStatInfo", e);
        goto L14
    }
}
