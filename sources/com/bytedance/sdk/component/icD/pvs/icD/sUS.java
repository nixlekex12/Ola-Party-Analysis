package com.bytedance.sdk.component.icD.pvs.icD;

/* JADX INFO: loaded from: classes.dex */
final class sUS {
    static long icD;
    static NB pvs;

    private sUS() {
    }

    static NB pvs() {
        monitor-enter(sUS.class);
        NB r1 = pvs;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        pvs = r1.sUS;     // Catch: Throwable -> L12
        r1.sUS = null;     // Catch: Throwable -> L12
        icD -= 8192;     // Catch: Throwable -> L12
        monitor-exit(sUS.class);     // Catch: Throwable -> L12
        return r1;
    L9:
        monitor-exit(sUS.class);
        return new NB();
    L12:
        th = move-exception;
        throw th;
    }

    static void pvs(NB r10) {
        if (r10.sUS != null) goto L22;
        if (r10.yiw != null) goto L22;
        if (r10.Jd == false) goto L10;
        return;
    L10:
        monitor-enter(sUS.class);
        long r1 = icD;     // Catch: Throwable -> L18
        if ((r1 + 8192) <= 65536) goto L15;
        monitor-exit(sUS.class);     // Catch: Throwable -> L18
        return;
    L15:
        icD = r1 + 8192;     // Catch: Throwable -> L18
        r10.sUS = pvs;     // Catch: Throwable -> L18
        r10.vG = 0;     // Catch: Throwable -> L18
        r10.icD = 0;     // Catch: Throwable -> L18
        pvs = r10;     // Catch: Throwable -> L18
        monitor-exit(sUS.class);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    L22:
        throw new IllegalArgumentException();
    }
}
