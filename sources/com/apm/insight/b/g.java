package com.apm.insight.b;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static volatile g a;
    private static h c;
    private final b b;

    private g(@NonNull Context r2) {
        this.b = new b(r2);
        h r3 = new h(0);
        c = r3;
        r3.b();
    }

    public static g a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new g(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public static h b() {
        return c;
    }

    public b a() {
        return this.b;
    }

    public void c() {
        this.b.a();
    }

    public void d() {
        this.b.b();
    }
}
