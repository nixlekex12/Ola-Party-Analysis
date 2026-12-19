package org.chromium.base;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Printer;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@MainDex
public class TraceEvent implements AutoCloseable {
    private static volatile boolean b;
    private final String a;

    static /* synthetic */ class a {
    }

    private static class b implements Printer {
        private static final int b = 0;
        private String a;

        static {
            b = 18;
        }

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        private static String c(String r3) {
            int r0 = r3.indexOf(40, b);
            if (r0 != (-1)) goto L5;
            int r2 = -1;
        L6:
            if (r2 != (-1)) goto L10;
            return "";
        L10:
            return r3.substring(r0 + 1, r2);
        L5:
            r2 = r3.indexOf(41, r0);
            goto L6
        }

        private static String d(String r3) {
            int r0 = r3.indexOf(125, b);
            if (r0 != (-1)) goto L5;
            int r2 = -1;
        L6:
            if (r2 != (-1)) goto L8;
            r2 = r3.length();
        L8:
            if (r0 != (-1)) goto L12;
            return "";
        L12:
            return r3.substring(r0 + 2, r2);
        L5:
            r2 = r3.indexOf(58, r0);
            goto L6
        }

        private static String e(String r2) {
            return "Looper.dispatch: " + c(r2) + "(" + d(r2) + ")";
        }

        void a(String r3) {
            boolean r0 = EarlyTraceEvent.e();
            if (TraceEvent.a() == true) goto L5;
            if (r0 == true) goto L5;
            return;
        L5:
            this.a = e(r3);
            if (TraceEvent.a() == false) goto L8;
            q.f().b(this.a);
            return;
        L8:
            EarlyTraceEvent.a(this.a, true);
        }

        void b(String r2) {
            boolean r3 = EarlyTraceEvent.e();
            if (TraceEvent.a() == true) goto L6;
            if (r3 == true) goto L6;
        L11:
            this.a = null;
            return;
        L6:
            if (this.a == null) goto L11;
            if (TraceEvent.a() == false) goto L10;
            q.f().a(this.a);
            goto L11
        L10:
            EarlyTraceEvent.f(this.a, true);
            goto L11
        }

        @Override // android.util.Printer
        public void println(String r2) {
            if (r2.startsWith(">") == false) goto L5;
            a(r2);
            return;
        L5:
            b(r2);
        }
    }

    private static final class c extends b implements MessageQueue.IdleHandler {
        private long c;
        private long d;
        private int f;
        private int g;
        private int h;
        private boolean i;

        private c() {
            super(null);
        }

        /* synthetic */ c(a r1) {
            this();
        }

        private final void f() {
            if (TraceEvent.a() == false) goto L9;
            if (this.i == true) goto L9;
            this.c = SystemClock.elapsedRealtime();
            Looper.myQueue().addIdleHandler(this);
            boolean r0 = true;
        L7:
            this.i = r0;
            return;
        L9:
            if (this.i == true) goto L11;
            return;
        L11:
            if (TraceEvent.a() == true) goto L15;
            Looper.myQueue().removeIdleHandler(this);
            r0 = false;
            goto L7
        }

        private static void g(int r0, String r1) {
            TraceEvent.g("TraceEvent.LooperMonitor:IdleStats", r1);
        }

        @Override // org.chromium.base.TraceEvent.b
        final void a(String r3) {
            if (this.h != 0) goto L5;
            TraceEvent.d("Looper.queueIdle");
        L5:
            this.d = SystemClock.elapsedRealtime();
            f();
            super.a(r3);
        }

        @Override // org.chromium.base.TraceEvent.b
        final void b(String r6) {
            long r0 = SystemClock.elapsedRealtime() - this.d;
            if (r0 <= 16) goto L5;
            g(5, "observed a task that took " + r0 + "ms: " + r6);
        L5:
            super.b(r6);
            f();
            this.f++;
            this.h++;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long r0 = SystemClock.elapsedRealtime();
            if (this.c != 0) goto L5;
            this.c = r0;
        L5:
            long r2 = r0 - this.c;
            this.g++;
            TraceEvent.b("Looper.queueIdle", this.h + " tasks since last idle.");
            if (r2 <= 48) goto L8;
            g(3, this.f + " tasks and " + this.g + " idles processed so far, " + this.h + " tasks bursted and " + r2 + "ms elapsed since last idle");
        L8:
            this.c = r0;
            this.h = 0;
            return true;
        }
    }

    private static final class d {
        private static final b a = null;

        static {
            a r1 = null;
            if (org.chromium.base.b.a().c("enable-idle-tracing") == false) goto L5;
            b r0 = new c(r1);
        L6:
            a = r0;
            return;
        L5:
            r0 = new b(r1);
            goto L6
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    interface e {
        void a(String r1);

        void b(String r1);

        void c(String r1, String r2);

        void d(String r1, String r2);

        void e(String r1, String r2);
    }

    private TraceEvent(String r1, String r2) {
        this.a = r1;
        b(r1, r2);
    }

    static /* synthetic */ boolean a() {
        return b;
    }

    public static void b(String r1, String r2) {
        EarlyTraceEvent.a(r1, false);
        if (b == false) goto L6;
        q.f().d(r1, r2);
        return;
    }

    public static boolean c() {
        return b;
    }

    public static void d(String r1) {
        e(r1, null);
    }

    public static void e(String r1, String r2) {
        EarlyTraceEvent.f(r1, false);
        if (b == false) goto L6;
        q.f().c(r1, r2);
        return;
    }

    public static void g(String r1, String r2) {
        if (b == false) goto L6;
        q.f().e(r1, r2);
        return;
    }

    static void h() {
    }

    public static TraceEvent i(String r1) {
        return j(r1, null);
    }

    public static TraceEvent j(String r1, String r2) {
        if (EarlyTraceEvent.e() == true) goto L9;
        if (c() == true) goto L9;
        return null;
    L9:
        return new TraceEvent(r1, r2);
    }

    @CalledByNative
    public static void setEnabled(boolean r1) {
        if (r1 == false) goto L5;
        EarlyTraceEvent.b();
    L5:
        if (b == r1) goto L12;
        b = r1;
        Looper r0 = ThreadUtils.d();
        if (r1 == false) goto L9;
        b r2 = d.a();
    L10:
        r0.setMessageLogging(r2);
        return;
    L9:
        r2 = null;
        goto L10
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        d(this.a);
    }
}
