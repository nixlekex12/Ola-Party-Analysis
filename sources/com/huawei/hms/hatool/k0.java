package com.huawei.hms.hatool;

import android.content.Context;
import android.util.Pair;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class k0 implements n0 {
    public Context a;
    public String b;
    public String c;
    public String d;

    public k0(String r2, String r3, String r4) {
        this.a = b.i();
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public final void a(String r4, List<q> r5) {
        Pair<String, String> r6 = u0.a(r4);
        new t(r5, (String) r6.first, (String) r6.second, this.d).a();
    }

    @Override // java.lang.Runnable
    public void run() {
        y.c("hmsSdk", "eventReportTask is running");
        boolean r3 = q0.a(this.a);
        if (r3 == false) goto L46;
        y.c("hmsSdk", "workKey is refresh,begin report all data");
        this.c = "alltype";
    L46:
        Map<String, List<q>> r7 = w.a(this.a, this.b, this.c);     // Catch: Throwable -> L24 Exception -> L26 IllegalArgumentException -> L32
        if (r7.size() == 0) goto L9;
        Iterator<Map.Entry<String, List<q>>> r8 = r7.entrySet().iterator();     // Catch: Throwable -> L24 Exception -> L26 IllegalArgumentException -> L32
    L17:
        if (r8.hasNext() == false) goto L21;
        Map.Entry<String, List<q>> r9 = r8.next();     // Catch: Throwable -> L24 Exception -> L26 IllegalArgumentException -> L32
        a(r9.getKey(), r9.getValue());     // Catch: Throwable -> L24 Exception -> L26 IllegalArgumentException -> L32
        goto L17
    L21:
        if ("alltype".equals(this.c) == false) goto L23;
        g0.a(this.a, "stat_v2_1", new String[0]);
        g0.a(this.a, "cached_v2_1", new String[0]);
    L38:
        if (r3 == false) goto L49;
        y.c("hmsSdk", "refresh local key");
        d0.f().b();
        return;
    L49:
        return;
    L23:
        String r4 = u0.a(this.b, this.c);
        g0.a(this.a, "stat_v2_1", new String[]{r4});
        g0.a(this.a, "cached_v2_1", new String[]{r4});
        goto L38
    L9:
        y.b("hmsSdk", "no have events to report: tag:%s : type:%s", new Object[]{this.b, this.c});     // Catch: Throwable -> L24 Exception -> L26 IllegalArgumentException -> L32
        if ("alltype".equals(this.c) == false) goto L13;
        g0.a(this.a, "stat_v2_1", new String[0]);
        g0.a(this.a, "cached_v2_1", new String[0]);
        return;
    L13:
        String r2 = u0.a(this.b, this.c);
        g0.a(this.a, "stat_v2_1", new String[]{r2});
        g0.a(this.a, "cached_v2_1", new String[]{r2});
        return;
    L24:
        th = move-exception;
        if ("alltype".equals(this.c) == false) goto L44;
        g0.a(this.a, "stat_v2_1", new String[0]);
        g0.a(this.a, "cached_v2_1", new String[0]);
    L45:
        throw th;
    L44:
        String r5 = u0.a(this.b, this.c);
        g0.a(this.a, "stat_v2_1", new String[]{r5});
        g0.a(this.a, "cached_v2_1", new String[]{r5});
    L32:
        e = move-exception;
        y.e("hmsSdk", "readEventRecords handData IllegalArgumentException:" + e.getMessage());     // Catch: Throwable -> L24
        if ("alltype".equals(this.c) == false) goto L37;
        g0.a(this.a, "stat_v2_1", new String[0]);
        g0.a(this.a, "cached_v2_1", new String[0]);
        goto L38
    L37:
        String r6 = u0.a(this.b, this.c);
        g0.a(this.a, "stat_v2_1", new String[]{r6});
        g0.a(this.a, "cached_v2_1", new String[]{r6});
    L26:
        e = move-exception;
        y.e("hmsSdk", "readEventRecords handData Exception:" + e.getMessage());     // Catch: Throwable -> L24
        if ("alltype".equals(this.c) == false) goto L31;
        g0.a(this.a, "stat_v2_1", new String[0]);
        g0.a(this.a, "cached_v2_1", new String[0]);
        goto L38
    L31:
        String r10 = u0.a(this.b, this.c);
        g0.a(this.a, "stat_v2_1", new String[]{r10});
        g0.a(this.a, "cached_v2_1", new String[]{r10});
        goto L38
    }
}
