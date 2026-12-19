package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ba {
    private final com.applovin.impl.sdk.k a;
    private final Map b;

    public ba(com.applovin.impl.sdk.k r2) {
        this.b = new HashMap();
        if (r2 == null) goto L7;
        this.a = r2;
        return;
    L7:
        throw new IllegalArgumentException("No sdk specified");
    }

    public static /* synthetic */ void a(ba r0) {
        r0.d();
    }

    private /* synthetic */ void d() {
        this.a.b(qj.z, c().toString());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.a.L().a("GlobalStatsManager", "Unable to save stats", th);
        return;
    }

    private void f() {
        this.a.l0().a(new tt(this), sm.b.f);
    }

    long a(aa r4, long r5) {
        Map r0 = this.b;
        monitor-enter(r0);
        Long r1 = (Long) this.b.get(r4.b());     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        r1 = 0L;     // Catch: Throwable -> L11
    L7:
        long r2 = r1.longValue() + r5;     // Catch: Throwable -> L11
        this.b.put(r4.b(), Long.valueOf(r2));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        f();
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    public void a() {
        Map r0 = this.b;
        monitor-enter(r0);
        this.b.clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        f();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void a(aa r3) {
        Map r0 = this.b;
        monitor-enter(r0);
        this.b.remove(r3.b());     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        f();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public long b(aa r4) {
        Map r0 = this.b;
        monitor-enter(r0);
        Long r5 = (Long) this.b.get(r4.b());     // Catch: Throwable -> L10
        if (r5 != null) goto L7;
        r5 = 0L;     // Catch: Throwable -> L10
    L7:
        long r1 = r5.longValue();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public void b() {
        Map r0 = this.b;
        monitor-enter(r0);
        Iterator r1 = aa.a().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        aa r2 = (aa) r1.next();     // Catch: Throwable -> L11
        this.b.remove(r2.b());     // Catch: Throwable -> L11
        goto L6
    L8:
        f();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void b(aa r3, long r4) {
        Map r0 = this.b;
        monitor-enter(r0);
        this.b.put(r3.b(), Long.valueOf(r4));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        f();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public long c(aa r3) {
        return a(r3, 1);
    }

    public JSONObject c() {
        Map r0 = this.b;
        monitor-enter(r0);
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L10
        Iterator r2 = this.b.entrySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r2.hasNext() == false) goto L8;
        Map.Entry r3 = (Map.Entry) r2.next();     // Catch: Throwable -> L10
        JsonUtils.putLong(r1, (String) r3.getKey(), ((Long) r3.getValue()).longValue());     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public void e() {
        JSONObject r1 = new JSONObject((String) this.a.a(qj.z, "{}"));     // Catch: Throwable -> L15
        Map r0 = this.b;     // Catch: Throwable -> L15
        monitor-enter(r0);     // Catch: Throwable -> L15
        Iterator<String> r2 = r1.keys();     // Catch: Throwable -> L12
    L7:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();     // Catch: JSONException -> L20 Throwable -> L12
        long r4 = r1.getLong(r3);     // Catch: JSONException -> L20 Throwable -> L12
        this.b.put(r3, Long.valueOf(r4));     // Catch: JSONException -> L20 Throwable -> L12
        goto L7
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
    L30:
        return;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L31;
        this.a.L().a("GlobalStatsManager", "Unable to load stats", th);
        return;
    }
}
