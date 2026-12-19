package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private static Printer a;
    private static l b;
    private static final Printer f = null;
    private long c;
    private final List<Printer> d;
    private final List<Printer> e;
    private boolean g;

    static {
        f = new AnonymousClass1();
    }

    private l() {
        this.c = -1;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = false;
    }

    public static l a() {
        if (b != null) goto L15;
        monitor-enter(l.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new l();     // Catch: Throwable -> L11
    L9:
        monitor-exit(l.class);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    private static void a(List<? extends Printer> r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L22;
        int r0 = r3.size();     // Catch: Throwable -> L13
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L23;
        Printer r2 = r3.get(r1);     // Catch: Throwable -> L13
        if (r2 == null) goto L21;
        r2.println(r4);     // Catch: Throwable -> L13
        r1 = r1 + 1;
        goto L7
    L21:
        return;
    L23:
        return;
    L13:
        th = move-exception;
        com.apm.insight.l.q.a(th);
        return;
    }

    static /* synthetic */ Printer c() {
        return a;
    }

    static /* synthetic */ Printer d() {
        return f;
    }

    void a(String r3) {
        com.apm.insight.b.f.a(false);
        this.c = -1;
        a(this.d, r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.apm.insight.l.q.a(e);
    }

    void b(String r3) {
        this.c = SystemClock.uptimeMillis();
        a(this.e, r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.apm.insight.l.q.b(e);
    }

    public boolean b() {
        if (this.c != (-1)) goto L5;
    L7:
        return false;
    L5:
        if ((SystemClock.uptimeMillis() - this.c) <= 5000) goto L7;
        return true;
    }
}
