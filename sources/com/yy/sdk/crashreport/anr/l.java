package com.yy.sdk.crashreport.anr;

/* JADX INFO: loaded from: classes10.dex */
class l {
    private static l d;
    private static int e;
    Long a;
    StackTraceElement[] b;
    l c;

    static {
    }

    l() {
        this.a = 0L;
        this.b = null;
        this.c = null;
    }

    static l a() {
        monitor-enter(l.class);
        l r1 = d;     // Catch: Throwable -> L13
        if (r1 == null) goto L7;
        d = r1.c;     // Catch: Throwable -> L13
        r1.c = null;     // Catch: Throwable -> L13
        e--;     // Catch: Throwable -> L13
    L8:
        monitor-exit(l.class);     // Catch: Throwable -> L13
        if (r1 == null) goto L12;
        return r1;
    L12:
        return new l();
    L7:
        r1 = null;
    L13:
        th = move-exception;
        throw th;
    }

    void b() {
        this.a = 0L;
        this.b = null;
        monitor-enter(l.class);
        int r1 = e;     // Catch: Throwable -> L9
        if (r1 >= 201) goto L7;
        this.c = d;     // Catch: Throwable -> L9
        d = this;     // Catch: Throwable -> L9
        e = r1 + 1;     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
