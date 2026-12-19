package com.yy.mobile.framework.revenuesdk.baseapi.utils;

/* JADX INFO: loaded from: classes10.dex */
public class g {
    public static synchronized String a() {
        monitor-enter(g.class);
        String r1 = h.a();     // Catch: Throwable -> L7
        monitor-exit(g.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
