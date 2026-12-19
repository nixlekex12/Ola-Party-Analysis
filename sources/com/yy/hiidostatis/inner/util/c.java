package com.yy.hiidostatis.inner.util;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static final Object b = null;
    private static c c = null;
    private static String d = "hdcommon_default_pref";
    private g a;

    static {
        b = new Object();
    }

    private c() {
        this.a = new g(d, false);
    }

    private static c a() {
        if (c != null) goto L15;
        Object r0 = b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new c();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public static g b() {
        return a().a;
    }

    public static void c(String r0) {
        d = r0;
    }
}
