package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.xiaomi.push.df;
import com.xiaomi.push.dt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class bv implements XMPushService.n {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Map<Integer, Map<String, List<String>>> f742a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final boolean f743a = false;

    static {
        f743a = Log.isLoggable("UNDatas", 3);
        f742a = new HashMap();
    }

    public bv(Context r1) {
        a = r1;
    }

    static /* synthetic */ Context a() {
        return a;
    }

    private static dt a(String r1, String r2, String r3, String r4) {
        dt r0 = new dt();
        if (r3 == null) goto L5;
        r0.c(r3);
    L5:
        if (r1 == null) goto L7;
        r0.b(r1);
    L7:
        if (r2 == null) goto L9;
        r0.a(r2);
    L9:
        if (r4 == null) goto L11;
        r0.d(r4);
    L11:
        r0.a(false);
        return r0;
    }

    private static void a(Context r2, dt r3) {
        if (f743a == false) goto L5;
        com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload message notification:" + r3);
    L5:
        com.xiaomi.push.o.a(r2).a(new bw(r3));
    }

    private static void b() {
        HashMap r0 = new HashMap();
        r0.putAll(f742a);
        if (r0.size() <= 0) goto L25;
        Iterator r1 = r0.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L35;
        Integer r2 = (Integer) r1.next();
        Map r3 = (Map) r0.get(r2);
        if (r3 == null) goto L24;
        if (r3.size() <= 0) goto L24;
        StringBuilder r4 = new StringBuilder();
        Iterator r5 = r3.keySet().iterator();
    L13:
        if (r5.hasNext() == false) goto L23;
        String r6 = (String) r5.next();
        r4.append(r6);
        r4.append(":");
        List r7 = (List) r3.get(r6);
        if (com.xiaomi.channel.commonutils.android.k.a(r7) == true) goto L22;
        int r8 = 0;
    L18:
        if (r8 >= r7.size()) goto L22;
        if (r8 == 0) goto L21;
        r4.append(",");
    L21:
        r4.append((String) r7.get(r8));
        r8 = r8 + 1;
    L22:
        r4.append(";");
        goto L13
    L23:
        dt r9 = a(null, aw.a(), df.Y.f298a, null);
        r9.a("removed_reason", String.valueOf(r2));
        r9.a("all_delete_msgId_appId", r4.toString());
        com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload all removed messages reason: " + r2 + " allIds: " + r4.toString());
        a(a, r9);
    L24:
        f742a.remove(r2);
        goto L6
    L35:
        return;
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo672a() {
        Map<Integer, Map<String, List<String>>> r0 = f742a;
        if (r0.size() <= 0) goto L11;
        monitor-enter(r0);
        b();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
