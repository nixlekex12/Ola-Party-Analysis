package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.android.volley.f {

    @Deprecated
    protected final g a;
    private final a b;
    protected final c c;

    public b(a r3) {
        this(r3, new c(4096));
    }

    public b(a r1, c r2) {
        this.b = r1;
        this.a = r1;
        this.c = r2;
    }

    @Override // com.android.volley.f
    public com.android.volley.h a(Request<?> r19) throws VolleyError {
        long r9 = SystemClock.elapsedRealtime();
    L3:
        Collections.emptyList();
        f r3 = this.b.a(r19, e.c(r19.getCacheEntry()));     // Catch: IOException -> L23
        int r12 = r3.d();     // Catch: IOException -> L21
        List<com.android.volley.e> r0 = r3.c();     // Catch: IOException -> L21
        if (r12 == 304) goto L8;
        InputStream r4 = r3.a();     // Catch: IOException -> L21
        if (r4 == null) goto L12;
        byte[] r2 = l.c(r4, r3.b(), this.c);     // Catch: IOException -> L21
    L13:
        l.d(SystemClock.elapsedRealtime() - r9, r19, r2, r12);     // Catch: IOException -> L21
        if (r12 < 200) goto L20;
        if (r12 > 299) goto L20;
        return new com.android.volley.h(r12, r2, false, SystemClock.elapsedRealtime() - r9, r0);
    L20:
        throw new IOException();     // Catch: IOException -> L21
    L12:
        r2 = new byte[0];     // Catch: IOException -> L21
        goto L13
    L8:
        return l.b(r19, SystemClock.elapsedRealtime() - r9, r0);
    L21:
        e = move-exception;
        byte[] r7 = null;
        f r6 = r3;
        IOException r5 = e;
    L25:
        l.a(r19, l.e(r19, r5, r9, r6, r7));
    L23:
        e = move-exception;
        r5 = e;
        r6 = null;
        r7 = null;
        goto L25
    }
}
