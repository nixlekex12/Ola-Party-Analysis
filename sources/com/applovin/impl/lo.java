package com.applovin.impl;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public abstract class lo {
    public static void a() {
        if (yp.a < 18) goto L6;
        b();
        return;
    }

    public static void a(String r2) {
        if (yp.a < 18) goto L6;
        b(r2);
        return;
    }

    private static void b() {
        Trace.endSection();
    }

    private static void b(String r0) {
        Trace.beginSection(r0);
    }
}
