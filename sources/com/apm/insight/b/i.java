package com.apm.insight.b;

import android.os.SystemClock;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i {
    private static volatile boolean a;
    private static Printer b;
    private static final CopyOnWriteArrayList<e> c = null;
    private static e d;
    private static volatile a e;
    private static volatile boolean f;
    private static long g;
    private static int h;

    public interface a {
        void a(long r1);
    }

    static {
        c = new CopyOnWriteArrayList();
        f = false;
        g = 0;
        h = 0;
    }

    public static void a() {
        if (a == false) goto L5;
        return;
    L5:
        a = true;
        b = new AnonymousClass1();
        j.a();
        j.a(b);
    }

    public static void a(e r1) {
        CopyOnWriteArrayList<e> r0 = c;
        monitor-enter(r0);
        r0.add(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a(boolean r8, String r9) {
        long r0 = System.nanoTime();
        e.a = r0 / 1000000;
        e.b = SystemClock.currentThreadTimeMillis();
        if (r8 == false) goto L9;
        e r2 = d;
        if (r2 == null) goto L9;
        if (r2.a() == false) goto L9;
        d.a(r9);
    L9:
        CopyOnWriteArrayList<e> r3 = c;
        int r4 = 0;
    L11:
        if (r4 >= r3.size()) goto L27;
        e r5 = r3.get(r4);
        if (r5 != null) goto L15;
    L22:
        if (r8 == true) goto L26;
        if (r5.c == false) goto L26;
        r5.b("");
    L26:
        r4 = r4 + 1;
        goto L11
    L15:
        if (r5.a() == false) goto L22;
        boolean r6 = r5.c;
        if (r8 == false) goto L20;
        if (r6 == true) goto L26;
        r5.a(r9);
        goto L26
    L20:
        if (r6 == false) goto L26;
        r5.b(r9);
        goto L26
    L27:
        if (r8 == true) goto L34;
        e r10 = d;
        if (r10 == null) goto L34;
        if (r10.a() == false) goto L34;
        d.b("");
    L34:
        if (f == false) goto L50;
        g += System.nanoTime() - r0;
        int r11 = h;
        h = r11 + 1;
        if (r11 >= 1000) goto L38;
        return;
    L38:
        if (e == null) goto L40;
        e.a(g);
    L40:
        h = 0;
        g = 0;
        f = false;
        return;
    }
}
