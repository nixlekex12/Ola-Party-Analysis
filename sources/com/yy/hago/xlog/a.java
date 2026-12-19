package com.yy.hago.xlog;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a implements c {
    public a() {
    }

    private String h(String r2, Object... r3) {
        return String.format(Locale.US, r2, r3);
    L4:
        return "";
    }

    private String i(String r2, Throwable r3, Object... r4) {
        if (r4 != null) goto L4;
    L7:
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        if (r3 != null) goto L11;
        return r2;
    L11:
        return r2 + " Exception occurs at " + Log.getStackTraceString(r3);
    L4:
        if (r4.length == 0) goto L7;
        r2 = g(r2, r4);
        goto L7
    }

    @Override // com.yy.hago.xlog.c
    public void a(String r1, String r2, Object... r3) {
    }

    @Override // com.yy.hago.xlog.c
    public void b(String r2, String r3, Object... r4) {
        Log.w(r2, i(r3, null, r4));
    }

    @Override // com.yy.hago.xlog.c
    public void c(String r2, String r3, Object... r4) {
        Log.e(r2, i(r3, null, r4));
    }

    @Override // com.yy.hago.xlog.c
    public void d(String r1, String r2, Object... r3) {
    }

    @Override // com.yy.hago.xlog.c
    public void e(String r1, String r2, Throwable r3, Object... r4) {
        Log.e(r1, i(r2, r3, r4));
    }

    @Override // com.yy.hago.xlog.c
    public void f(String r2, String r3, Object... r4) {
        Log.i(r2, i(r3, null, r4));
    }

    public String g(String r2, Object... r3) {
        if (r2 != null) goto L5;
        return "";
    L5:
        if (r3 == null) goto L14;
        if (r3.length == 0) goto L15;
        return h(r2, r3);
    L15:
        return r2;
    L16:
        return r2;
    L14:
        return r2;
    }
}
