package com.apm.insight.k;

import androidx.annotation.Nullable;
import com.apm.insight.l.q;
import com.apm.insight.runtime.p;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static Runnable a;
    private static int b;

    static {
        a = new AnonymousClass1();
        b = 0;
    }

    public static void a() {
        b = 40;
        p.b().a(a);
    }

    public static void b() {
        if (k.b() == true) goto L6;
        k.c();
    L6:
        if (com.apm.insight.l.p.b(com.apm.insight.i.g()) == true) goto L8;
        return;
    L8:
        if (k.a(false) == false) goto L12;
        i();
        return;
    }

    public static boolean c() {
        return false;
    }

    public static void d() {
    }

    static /* synthetic */ void e() {
        i();
    }

    static /* synthetic */ int f() {
        return b;
    }

    static /* synthetic */ Runnable g() {
        return a;
    }

    @Nullable
    private static byte[] h() {
        return e.a(com.apm.insight.i.i().getConfigUrl(), null, com.apm.insight.entity.b.a().toString().getBytes());
    L5:
        th = move-exception;
        q.a(th);
        return null;
    }

    private static synchronized void i() {
        monitor-enter(a.class);
        int r1 = b;     // Catch: Throwable -> L27
        if (r1 <= 0) goto L7;
        b = r1 - 1;     // Catch: Throwable -> L27
    L7:
        q.a("try fetchApmConfig");     // Catch: Throwable -> L27
        if (com.apm.insight.l.a.b(com.apm.insight.i.g()) == false) goto L22;
        JSONArray r2 = null;
        byte[] r4 = h();     // Catch: Throwable -> L15
        if (r4 == null) goto L17;
        r2 = new JSONObject(new String(r4)).optJSONArray(RemoteMessageConst.DATA);     // Catch: Throwable -> L15
    L17:
        q.a("after fetchApmConfig net " + r2);     // Catch: Throwable -> L27
        if (r2 == null) goto L21;
        com.apm.insight.runtime.a.a(r2, true);     // Catch: Throwable -> L27
    L20:
        b = 0;     // Catch: Throwable -> L27
    L25:
        monitor-exit(a.class);
        return;
    L21:
        b -= 10;     // Catch: Throwable -> L27
    L15:
        th = move-exception;
        q.a("npth", th);     // Catch: Throwable -> L27
        goto L17
    L22:
        k.c();     // Catch: Throwable -> L27
        if (k.a() == false) goto L25;
    L27:
        th = move-exception;
        throw th;
    }
}
