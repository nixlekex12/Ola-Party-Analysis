package com.tp.adx.common;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class j implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ m.a b;

    public j(m r1, Context r2, m.a r3) {
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.C0636a r0 = a.a(this.a);     // Catch: Throwable -> L9
        String r1 = r0.a;     // Catch: Throwable -> L9
        boolean r2 = r0.b;     // Catch: Throwable -> L9
        if (r2 != true) goto L5;
        r1 = "";
    L5:
        m.a r3 = this.b;     // Catch: Throwable -> L9
        if (r3 == null) goto L12;
        r3.a(r1, r2);     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }
}
