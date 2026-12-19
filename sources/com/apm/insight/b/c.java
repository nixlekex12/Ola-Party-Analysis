package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.p;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static long b;
    private final b a;
    private boolean c;
    private final Runnable d;

    static {
    }

    c(b r4) {
        Runnable r0 = new AnonymousClass1(this);
        this.d = r0;
        this.a = r4;
        p.b().a(r0, 5000);
    }

    static /* synthetic */ long a(long r0) {
        b = r0;
        return r0;
    }

    static /* synthetic */ boolean a(c r0) {
        return r0.c;
    }

    static /* synthetic */ b b(c r0) {
        return r0.a;
    }

    static /* synthetic */ Runnable c(c r0) {
        return r0.d;
    }

    public static boolean c() {
        if ((SystemClock.uptimeMillis() - b) > 15000) goto L5;
        return true;
    L5:
        return false;
    }

    static /* synthetic */ long d() {
        return b;
    }

    public void a() {
        if (this.c == false) goto L5;
        return;
    L5:
        p.b().a(this.d, 5000);
    }

    public void b() {
        this.c = true;
    }
}
