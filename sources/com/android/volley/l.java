package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static String a = "Volley";
    public static boolean b;
    private static final String c = null;

    static class a {
        public static final boolean c = false;
        private final List<C0105a> a;
        private boolean b;

        /* JADX INFO: renamed from: com.android.volley.l$a$a, reason: collision with other inner class name */
        private static class C0105a {
            public final String a;
            public final long b;
            public final long c;

            public C0105a(String r1, long r2, long r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }
        }

        static {
            c = l.b;
        }

        a() {
            this.a = new ArrayList();
            this.b = false;
        }

        private long c() {
            if (this.a.size() != 0) goto L6;
            return 0;
        L6:
            long r0 = this.a.get(0).c;
            List<C0105a> r2 = this.a;
            return r2.get(r2.size() - 1).c - r0;
        }

        public synchronized void a(String r9, long r10) {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.b == true) goto L9;
            this.a.add(new C0105a(r9, r10, SystemClock.elapsedRealtime()));     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L9:
            throw new IllegalStateException("Marker added to finished log");     // Catch: Throwable -> L10
        }

        public synchronized void b(String r11) {
            monitor-enter(this);
            this.b = true;     // Catch: Throwable -> L16
            long r1 = c();     // Catch: Throwable -> L16
            if (r1 > 0) goto L9;
            monitor-exit(this);
            return;
        L9:
            long r5 = this.a.get(0).c;     // Catch: Throwable -> L16
            l.b("(%-4d ms) %s", new Object[]{Long.valueOf(r1), r11});     // Catch: Throwable -> L16
            Iterator<C0105a> r12 = this.a.iterator();     // Catch: Throwable -> L16
        L11:
            if (r12.hasNext() == false) goto L14;
            C0105a r2 = r12.next();     // Catch: Throwable -> L16
            long r3 = r2.c;     // Catch: Throwable -> L16
            l.b("(+%-4d) [%2d] %s", new Object[]{Long.valueOf(r3 - r5), Long.valueOf(r2.b), r2.a});     // Catch: Throwable -> L16
            r5 = r3;
            goto L11
        L14:
            monitor-exit(this);
            return;
        L16:
            th = move-exception;
            throw th;
        }

        protected void finalize() throws Throwable {
            if (this.b == true) goto L6;
            b("Request on the loose");
            l.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            return;
        }
    }

    static {
        b = Log.isLoggable("Volley", 2);
        c = l.class.getName();
    }

    public l() {
    }

    private static String a(String r7, Object... r8) {
        if (r8 == null) goto L5;
        r7 = String.format(Locale.US, r7, r8);
    L5:
        StackTraceElement[] r9 = new Throwable().fillInStackTrace().getStackTrace();
        int r1 = 2;
    L7:
        if (r1 >= r9.length) goto L12;
        if (r9[r1].getClassName().equals(c) == false) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        String r2 = r9[r1].getClassName();
        String r3 = r2.substring(r2.lastIndexOf(46) + 1);
        String r10 = r3.substring(r3.lastIndexOf(36) + 1) + "." + r9[r1].getMethodName();
    L14:
        return String.format(Locale.US, "[%d] %s: %s", new Object[]{Long.valueOf(Thread.currentThread().getId()), r10, r7});
    L12:
        r10 = "<unknown>";
        goto L14
    }

    public static void b(String r0, Object... r1) {
    }

    public static void c(String r1, Object... r2) {
        Log.e(a, a(r1, r2));
    }

    public static void d(Throwable r1, String r2, Object... r3) {
        Log.e(a, a(r2, r3), r1);
    }

    public static void e(String r0, Object... r1) {
    }

    public static void f(String r1, Object... r2) {
        Log.wtf(a, a(r1, r2));
    }
}
