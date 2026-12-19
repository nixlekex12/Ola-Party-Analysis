package com.yy.base.timing;

import android.text.TextUtils;
import com.yy.base.logger.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static Map<String, a> a;

    public static void a(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        m.d("TimingTracer", "addSplit: the trace tag shouldn't be empty", new Object[0]);
        return;
    L6:
        Map<String, a> r0 = a;
        if (r0 != null) goto L10;
        m.d("TimingTracer", "addSplit: mTracings null, Did you have called the beginTrace?", new Object[0]);
        return;
    L10:
        a r5 = r0.get(r3);
        if (r5 == null) goto L13;
        r5.a(r4);
        return;
    L13:
        m.d("TimingTracer", "addSplit: Did you have called the beginTrace?", new Object[0]);
    }

    public static void b(String r2) {
        if (a != null) goto L6;
        a = new ConcurrentHashMap();
    L6:
        if (TextUtils.isEmpty(r2) == false) goto L9;
        m.d("TimingTracer", "beginTracing: the trace tag shouldn't be empty", new Object[0]);
        return;
    L9:
        a.put(r2, new a(r2));
    }

    public static void c(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L15;
        m.d("TimingTracer", "stopTracing: the trace tag shouldn't be empty", new Object[0]);
        return;
    L15:
        a r0 = a.get(r4);     // Catch: Exception -> L11
        if (r0 == null) goto L9;
        a.remove(r4);     // Catch: Exception -> L11
        r0.b();     // Catch: Exception -> L11
    L14:
        return;
    L9:
        m.d("TimingTracer", "stopTracing: Did you have called the beginTracing?", new Object[0]);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.d("TimingTracer", "stopTrace error: " + e.getStackTrace(), new Object[0]);
    }
}
