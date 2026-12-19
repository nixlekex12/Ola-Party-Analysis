package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static Map<String, m> b;
    public static i c;
    public l a;

    static {
        b = new HashMap();
    }

    public i() {
        this.a = new l();
    }

    public static i c() {
        if (c != null) goto L6;
        d();
    L6:
        return c;
    }

    public static synchronized void d() {
        monitor-enter(i.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new i();     // Catch: Throwable -> L9
    L7:
        monitor-exit(i.class);
    }

    public m a(String r2) {
        return b.get(r2);
    }

    public Set<String> a() {
        return b.keySet();
    }

    public void a(String r2, m r3) {
        b.put(r2, r3);
    }

    public l b() {
        return this.a;
    }
}
