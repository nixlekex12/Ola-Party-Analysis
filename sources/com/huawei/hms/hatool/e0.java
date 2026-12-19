package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 {
    public static e0 b;
    public volatile Map<String, f0> a;

    public e0() {
        this.a = new HashMap();
    }

    public static e0 a() {
        if (b != null) goto L6;
        b();
    L6:
        return b;
    }

    public static synchronized void b() {
        monitor-enter(e0.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new e0();     // Catch: Throwable -> L9
    L7:
        monitor-exit(e0.class);
    }

    public final f0 a(String r3) {
        if (this.a.containsKey(r3) == true) goto L6;
        f0 r0 = new f0();
        this.a.put(r3, r0);
    L6:
        return this.a.get(r3);
    }

    public f0 a(String r1, long r2) {
        f0 r3 = a(r1);
        r3.a(r2);
        return r3;
    }
}
