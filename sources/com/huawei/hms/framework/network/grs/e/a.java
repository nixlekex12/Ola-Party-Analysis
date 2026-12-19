package com.huawei.hms.framework.network.grs.e;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.g.d;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.h.e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String f = "a";
    private final Map<String, Map<String, Map<String, String>>> a;
    private final Map<String, Long> b;
    private final c c;
    private final c d;
    private final h e;

    public a(c r3, c r4, h r5) {
        this.a = new ConcurrentHashMap(16);
        this.b = new ConcurrentHashMap(16);
        this.d = r4;
        this.c = r3;
        this.e = r5;
        r5.a(this);
    }

    private void a(GrsBaseInfo r5, b r6, Context r7, String r8) {
        String r1 = r5.getGrsParasKey(true, true, r7);
        Long r2 = this.b.get(r1);
        if (e.a(r2) == false) goto L7;
        r6.a(2);
        return;
    L7:
        if (e.a(r2, 300000) == false) goto L9;
        com.huawei.hms.framework.network.grs.g.k.c r3 = new com.huawei.hms.framework.network.grs.g.k.c(r5, r7);
        this.e.a(r3, null, r8, this.d);
    L9:
        r6.a(1);
    }

    private void a(GrsBaseInfo r3, String r4, Context r5) {
        if (e.a(this.b.get(r4), 300000) == false) goto L6;
        com.huawei.hms.framework.network.grs.g.k.c r6 = new com.huawei.hms.framework.network.grs.g.k.c(r3, r5);
        this.e.a(r6, null, null, this.d);
        return;
    }

    public c a() {
        return this.c;
    }

    public Map<String, String> a(GrsBaseInfo r3, String r4, b r5, Context r6) {
        String r0 = r3.getGrsParasKey(true, true, r6);
        Map<String, Map<String, String>> r1 = this.a.get(r0);
        if (r1 == null) goto L10;
        if (r1.isEmpty() == true) goto L10;
        a(r3, r5, r6, r4);
        return r1.get(r4);
    L10:
        return new HashMap();
    }

    public void a(GrsBaseInfo r4, Context r5) {
        String r6 = r4.getGrsParasKey(true, true, r5);
        this.c.b(r6 + CrashHianalyticsData.TIME, "0");
        this.b.remove(r6 + CrashHianalyticsData.TIME);
        this.a.remove(r6);
        this.e.a(r6);
    }

    public void a(GrsBaseInfo r3, d r4, Context r5, com.huawei.hms.framework.network.grs.g.k.c r6) {
        if (r4.f() != 2) goto L7;
        Logger.w(f, "update cache from server failed");
        return;
    L7:
        if (r6.d().size() != 0) goto L16;
        String r7 = r3.getGrsParasKey(true, true, r5);
        if (r4.m() == false) goto L11;
        this.a.put(r7, com.huawei.hms.framework.network.grs.a.a(this.c.a(r7, "")));
    L13:
        if (TextUtils.isEmpty(r4.e()) == true) goto L15;
        this.c.b(r7 + "ETag", r4.e());
    L15:
        this.c.b(r7 + CrashHianalyticsData.TIME, r4.a());
        this.b.put(r7, Long.valueOf(Long.parseLong(r4.a())));
        return;
    L11:
        this.c.b(r7, r4.j());
        this.a.put(r7, com.huawei.hms.framework.network.grs.a.a(r4.j()));
        goto L13
    L16:
        this.c.b("geoipCountryCode", r4.j());
        this.c.b("geoipCountryCodetime", r4.a());
    }

    public h b() {
        return this.e;
    }

    public void b(GrsBaseInfo r8, Context r9) {
        String r0 = r8.getGrsParasKey(true, true, r9);
        String r1 = this.c.a(r0, "");
        String r2 = this.c.a(r0 + CrashHianalyticsData.TIME, "0");
        long r4 = 0;
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L10:
        this.a.put(r0, com.huawei.hms.framework.network.grs.a.a(r1));
        this.b.put(r0, Long.valueOf(r4));
        a(r8, r0, r9);
        return;
    L5:
        if (r2.matches("\\d+") == false) goto L10;
        r4 = Long.parseLong(r2);     // Catch: NumberFormatException -> L8
    L8:
        e = move-exception;
        Logger.w(f, "convert urlParamKey from String to Long catch NumberFormatException.", e);
        goto L10
    }

    public c c() {
        return this.d;
    }
}
