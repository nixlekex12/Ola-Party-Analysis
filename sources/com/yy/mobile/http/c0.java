package com.yy.mobile.http;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes10.dex */
public class c0<String> extends a {
    public c0(c r1, String r2, z<String> r3, y r4) {
        super(r1, r2, r3, r4);
        o(new BaseNetwork.b());
    }

    @Override // com.yy.mobile.http.Request
    public void m(x r4) {
        this.y = r4;
        n.f(getClass().getName() + " parse network response", new Object[0]);
        String r0 = new String(r4.d, m.c(r4.b));     // Catch: UnsupportedEncodingException -> L5
    L6:
        this.j = w.c(r0, m.b(r4, this.v, this));
        return;
    L5:
        r0 = new String(r4.d);
        goto L6
    }
}
