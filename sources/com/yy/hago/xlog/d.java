package com.yy.hago.xlog;

import android.util.Log;
import tv.athena.klog.api.KLog;

/* JADX INFO: loaded from: classes5.dex */
public class d implements c {
    private Object[] a;

    public d() {
        this.a = new Object[0];
    }

    private String g(String r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        return r1;
    }

    @Override // com.yy.hago.xlog.c
    public void a(String r1, String r2, Object... r3) {
        if (r3 != null) goto L4;
        r3 = this.a;
    L4:
        KLog.v(r1, g(r2), r3);
    }

    @Override // com.yy.hago.xlog.c
    public void b(String r1, String r2, Object... r3) {
        if (r3 != null) goto L4;
        r3 = this.a;
    L4:
        KLog.w(r1, g(r2), r3);
    }

    @Override // com.yy.hago.xlog.c
    public void c(String r2, String r3, Object... r4) {
        if (r4 != null) goto L4;
        r4 = this.a;
    L4:
        KLog.e(r2, g(r3), null, r4);
    }

    @Override // com.yy.hago.xlog.c
    public void d(String r1, String r2, Object... r3) {
        if (r3 != null) goto L4;
        r3 = this.a;
    L4:
        KLog.d(r1, g(r2), r3);
    }

    @Override // com.yy.hago.xlog.c
    public void e(String r1, String r2, Throwable r3, Object... r4) {
        if (r4 != null) goto L9;
        r4 = this.a;
    L9:
        KLog.e(r1, g(r2), r3, r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        Log.e("KLogImpl", "", th);
    }

    @Override // com.yy.hago.xlog.c
    public void f(String r1, String r2, Object... r3) {
        if (r3 != null) goto L4;
        r3 = this.a;
    L4:
        KLog.i(r1, g(r2), r3);
    }
}
