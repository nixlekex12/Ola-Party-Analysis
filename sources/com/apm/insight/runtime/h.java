package com.apm.insight.runtime;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private Context a;
    private HashMap<String, Long> b;
    private int c;
    private int d;

    public h(Context r2) {
        this.c = 50;
        this.d = 100;
        this.a = r2;
        this.b = c();
        b();
    }

    private void a(File r5) {
        File r0 = com.apm.insight.l.o.g(this.a);
        r5.renameTo(new File(r0, String.valueOf(System.currentTimeMillis())));
        String[] r6 = r0.list();
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.length <= 5) goto L9;
        Arrays.sort(r6);
        new File(r0, r6[0]).delete();
        return;
    }

    private void b() {
        this.c = a.a(this.c, new String[]{"custom_event_settings", "npth_simple_setting", "crash_limit_issue"});
        this.d = a.a(this.d, new String[]{"custom_event_settings", "npth_simple_setting", "crash_limit_all"});
    }

    private HashMap<String, Long> c() {
        File r0 = com.apm.insight.l.o.h(this.a);
        HashMap<String, Long> r1 = new HashMap();
        r1.put(CrashHianalyticsData.TIME, Long.valueOf(System.currentTimeMillis()));
        JSONArray r2 = com.apm.insight.l.i.b(r0.getAbsolutePath());     // Catch: Throwable -> L17 IOException -> L20
        if (com.apm.insight.l.l.a(r2) == false) goto L6;
        return r1;
    L6:
        Long r4 = Long.decode(r2.optString(0, null));     // Catch: Throwable -> L17 IOException -> L20
        if ((System.currentTimeMillis() - r4.longValue()) <= 86400000) goto L10;
        a(r0);     // Catch: Throwable -> L17 IOException -> L20
        return r1;
    L10:
        r1.put(CrashHianalyticsData.TIME, r4);     // Catch: Throwable -> L17 IOException -> L20
        int r3 = 1;
    L12:
        if (r3 >= r2.length()) goto L19;
        String[] r5 = r2.optString(r3, "").split(" ");     // Catch: Throwable -> L17 IOException -> L20
        if (r5.length != 2) goto L16;
        r1.put(r5[0], Long.decode(r5[1]));     // Catch: Throwable -> L17 IOException -> L20
    L16:
        r3 = r3 + 1;
    L17:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    L19:
        return r1;
    }

    public void a() {
        HashMap<String, Long> r0 = this.b;
        Long r1 = r0.remove(CrashHianalyticsData.TIME);
        if (r1 != null) goto L5;
        com.apm.insight.c.a().a("NPTH_CATCH", new RuntimeException("err times, no time"));
        return;
    L5:
        StringBuilder r2 = new StringBuilder();
        r2.append(r1);
        r2.append('\n');
        Iterator<Map.Entry<String, Long>> r3 = r0.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        Map.Entry<String, Long> r4 = r3.next();
        r2.append(r4.getKey());
        r2.append(' ');
        r2.append(r4.getValue());
        r2.append('\n');
        goto L7
    L12:
        com.apm.insight.l.i.a(com.apm.insight.l.o.h(this.a), r2.toString(), false);     // Catch: IOException -> L11
        return;
    }

    public boolean a(String r8) {
        if (r8 != null) goto L4;
        r8 = "default";
    L4:
        long r3 = com.apm.insight.l.r.a(this.b, "all", 1L).longValue();
        if (com.apm.insight.l.r.a(this.b, r8, 1L).longValue() < this.c) goto L7;
    L9:
        return false;
    L7:
        if (r3 >= this.d) goto L9;
        return true;
    }
}
