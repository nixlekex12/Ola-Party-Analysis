package com.xiaomi.push.service;

import android.os.SystemClock;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    private static long a;
    private static long b;
    private static long c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final a f766a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final c f767a;

    private static final class a {
        private final c a;

        a(c r1) {
            this.a = r1;
        }

        protected void finalize() {
            c r0 = this.a;     // Catch: Throwable -> L11
            monitor-enter(r0);     // Catch: Throwable -> L11
            c.a(this.a, true);     // Catch: Throwable -> L8
            this.a.notify();     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            super.finalize();
            return;
        L8:
            th = move-exception;
            throw th;     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            super.finalize();
            throw th;
        }
    }

    public static abstract class b implements Runnable {
        protected int a;

        public b(int r1) {
            this.a = r1;
        }
    }

    private static final class c extends Thread {
        private volatile long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f768a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private volatile boolean f769a;
        private long b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f770b;
        private boolean c;

        private static final class a {
            private int a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private d[] f771a;
            private int b;
            private int c;

            private a() {
                this.a = 256;
                this.f771a = new d[256];
            }

            /* synthetic */ a(p r1) {
                this();
            }

            static /* synthetic */ int a(a r0, d r1) {
                return r0.a(r1);
            }

            private int a(d r4) {
                int r0 = 0;
            L3:
                d[] r1 = this.f771a;
                if (r0 >= r1.length) goto L9;
                if (r1[r0] == r4) goto L7;
                r0 = r0 + 1;
                goto L3
            L7:
                return r0;
            L9:
                return -1;
            }

            private void c() {
                int r0 = this.b - 1;
                int r1 = (r0 - 1) / 2;
            L3:
                d[] r2 = this.f771a;
                d r3 = r2[r0];
                long r4 = r3.f772a;
                d r6 = r2[r1];
                if (r4 >= r6.f772a) goto L6;
                r2[r0] = r6;
                r2[r1] = r3;
                int r10 = r1;
                r1 = (r1 - 1) / 2;
                r0 = r10;
                goto L3
            }

            private void c(int r11) {
                int r0 = (r11 * 2) + 1;
            L3:
                int r1 = this.b;
                if (r0 >= r1) goto L15;
                if (r1 <= 0) goto L19;
                int r2 = r0 + 1;
                if (r2 >= r1) goto L11;
                d[] r3 = this.f771a;
                if (r3[r2].f772a >= r3[r0].f772a) goto L11;
                r0 = r2;
            L11:
                d[] r4 = this.f771a;
                d r5 = r4[r11];
                long r6 = r5.f772a;
                d r7 = r4[r0];
                if (r6 < r7.f772a) goto L20;
                r4[r11] = r7;
                r4[r0] = r5;
                int r9 = r0;
                r0 = (r0 * 2) + 1;
                r11 = r9;
                goto L3
            L20:
                return;
            L19:
                return;
            }

            public d a() {
                return this.f771a[0];
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m690a() {
                this.f771a = new d[this.a];
                this.b = 0;
            }

            public void a(int r4) {
                int r0 = 0;
            L4:
                if (r0 >= this.b) goto L9;
                d r1 = this.f771a[r0];
                if (r1.a != r4) goto L8;
                r1.a();
            L8:
                r0 = r0 + 1;
                goto L4
            L9:
                b();
            }

            public void a(int r3, b r4) {
                int r5 = 0;
            L4:
                if (r5 >= this.b) goto L9;
                d r0 = this.f771a[r5];
                if (r0.f773a != r4) goto L8;
                r0.a();
            L8:
                r5 = r5 + 1;
                goto L4
            L9:
                b();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m691a(d r5) {
                d[] r0 = this.f771a;
                int r1 = r0.length;
                int r2 = this.b;
                if (r1 != r2) goto L5;
                d[] r3 = new d[r2 * 2];
                System.arraycopy(r0, 0, r3, 0, r2);
                this.f771a = r3;
            L5:
                d[] r4 = this.f771a;
                int r6 = this.b;
                this.b = r6 + 1;
                r4[r6] = r5;
                c();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m692a() {
                if (this.b != 0) goto L5;
                return true;
            L5:
                return false;
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m693a(int r4) {
                int r1 = 0;
            L4:
                if (r1 >= this.b) goto L10;
                if (this.f771a[r1].a == r4) goto L7;
                r1 = r1 + 1;
                goto L4
            L7:
                return true;
            L10:
                return false;
            }

            public void b() {
                int r0 = 0;
            L4:
                if (r0 >= this.b) goto L9;
                if (this.f771a[r0].f775a == false) goto L8;
                this.c++;
                b(r0);
                r0 = r0 - 1;
            L8:
                r0 = r0 + 1;
                goto L4
            }

            public void b(int r4) {
                if (r4 < 0) goto L7;
                int r0 = this.b;
                if (r4 >= r0) goto L8;
                d[] r1 = this.f771a;
                int r2 = r0 - 1;
                this.b = r2;
                r1[r4] = r1[r2];
                r1[r2] = null;
                c(r4);
                return;
            L8:
                return;
            }
        }

        c(String r4, boolean r5) {
            super("\u200bcom.xiaomi.push.service.o$c");
            this.b = 50;
            this.f768a = new a(null);
            setName(com.yy.base.taskexecutor.hook.f.f(r4, "\u200bcom.xiaomi.push.service.o$c"));
            setDaemon(r5);
            com.yy.base.taskexecutor.hook.f.h(this, "\u200bcom.xiaomi.push.service.o$c").start();
        }

        static /* synthetic */ a a(c r0) {
            return r0.f768a;
        }

        static /* synthetic */ void a(c r0, d r1) {
            r0.a(r1);
        }

        private void a(d r2) {
            this.f768a.m691a(r2);
            notify();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        static /* synthetic */ boolean m688a(c r0) {
            return r0.f770b;
        }

        static /* synthetic */ boolean a(c r0, boolean r1) {
            r0.c = r1;
            return r1;
        }

        public synchronized void a() {
            monitor-enter(this);
            this.f770b = true;     // Catch: Throwable -> L7
            this.f768a.m690a();     // Catch: Throwable -> L7
            notify();     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m689a() {
            if (this.f769a == true) goto L5;
        L7:
            return false;
        L5:
            if ((SystemClock.uptimeMillis() - this.a) <= 600000) goto L7;
            return true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L2:
            monitor-enter(this);
        L66:
            th = move-exception;
            throw th;
        L4:
            if (this.f770b == true) goto L5;
            if (this.f768a.m692a() == true) goto L10;
            long r0 = o.a();     // Catch: Throwable -> L66
            d r2 = this.f768a.a();     // Catch: Throwable -> L66
            Object r3 = r2.f774a;     // Catch: Throwable -> L66
            monitor-enter(r3);     // Catch: Throwable -> L66
            if (r2.f775a == true) goto L20;
            long r6 = r2.f772a - r0;     // Catch: Throwable -> L63
            monitor-exit(r3);     // Catch: Throwable -> L63
            if (r6 > 0) goto L27;
            this.b = 50;     // Catch: Throwable -> L66
            Object r1 = r2.f774a;     // Catch: Throwable -> L66
            monitor-enter(r1);     // Catch: Throwable -> L66
            if (this.f768a.a().f772a == r2.f772a) goto L40;
            int r4 = a.a(this.f768a, r2);     // Catch: Throwable -> L60
        L42:
            if (r2.f775a == true) goto L43;
            r2.a(r2.f772a);     // Catch: Throwable -> L60
            this.f768a.b(r4);     // Catch: Throwable -> L60
            r2.f772a = 0;     // Catch: Throwable -> L60
            monitor-exit(r1);     // Catch: Throwable -> L60
            monitor-exit(this);     // Catch: Throwable -> L66
            this.a = SystemClock.uptimeMillis();     // Catch: Throwable -> L52
            this.f769a = true;     // Catch: Throwable -> L52
            r2.f773a.run();     // Catch: Throwable -> L52
            this.f769a = false;     // Catch: Throwable -> L52
        L52:
            th = move-exception;
            monitor-enter(this);
            this.f770b = true;     // Catch: Throwable -> L57
            throw th;
        L57:
            th = move-exception;
            throw th;
        L43:
            a r5 = this.f768a;     // Catch: Throwable -> L60
            r5.b(a.a(r5, r2));     // Catch: Throwable -> L60
            monitor-exit(r1);     // Catch: Throwable -> L60
        L14:
            monitor-exit(this);     // Catch: Throwable -> L66
            goto L2
        L40:
            r4 = 0;
            goto L42
        L60:
            th = move-exception;
            throw th;     // Catch: Throwable -> L66
        L27:
            long r7 = this.b;     // Catch: Throwable -> L66
            if (r6 <= r7) goto L30;
            r6 = r7;
        L30:
            long r8 = r7 + 50;     // Catch: Throwable -> L66
            this.b = r8;     // Catch: Throwable -> L66
            if (r8 <= 500) goto L33;
            this.b = 500;     // Catch: Throwable -> L66
        L33:
            wait(r6);     // Catch: InterruptedException -> L69 Throwable -> L66
            goto L14
        L20:
            this.f768a.b(0);     // Catch: Throwable -> L63
            monitor-exit(r3);     // Catch: Throwable -> L63
            goto L14
        L63:
            th = move-exception;
            throw th;     // Catch: Throwable -> L66
        L10:
            if (this.c == true) goto L11;
            wait();     // Catch: InterruptedException -> L69 Throwable -> L66
            goto L14
        L11:
            monitor-exit(this);     // Catch: Throwable -> L66
            return;
        L5:
            monitor-exit(this);     // Catch: Throwable -> L66
        }
    }

    static class d {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        long f772a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        b f773a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final Object f774a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f775a;
        private long b;

        d() {
            this.f774a = new Object();
        }

        void a(long r2) {
            Object r0 = this.f774a;
            monitor-enter(r0);
            this.b = r2;     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean a() {
            Object r0 = this.f774a;
            monitor-enter(r0);
        L13:
            th = move-exception;
            throw th;
        L5:
            if (this.f775a == false) goto L7;
        L9:
            boolean r1 = false;
        L10:
            this.f775a = true;     // Catch: Throwable -> L13
            monitor-exit(r0);     // Catch: Throwable -> L13
            return r1;
        L7:
            if (this.f772a <= 0) goto L9;
            r1 = true;
            goto L10
        }
    }

    static {
        long r2 = 0;
        if (SystemClock.elapsedRealtime() <= 0) goto L5;
        r2 = SystemClock.elapsedRealtime();
    L5:
        a = r2;
        b = r2;
    }

    public o() {
        this(false);
    }

    public o(String r2) {
        this(r2, false);
    }

    public o(String r2, boolean r3) {
        if (r2 == null) goto L7;
        c r0 = new c(r2, r3);
        this.f767a = r0;
        this.f766a = new a(r0);
        return;
    L7:
        throw new NullPointerException("name == null");
    }

    public o(boolean r4) {
        this("Timer-" + b(), r4);
    }

    static synchronized long a() {
        monitor-enter(o.class);
        long r1 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L10
        long r3 = b;     // Catch: Throwable -> L10
        if (r1 <= r3) goto L7;
        a += r1 - r3;     // Catch: Throwable -> L10
    L7:
        b = r1;     // Catch: Throwable -> L10
        long r2 = a;     // Catch: Throwable -> L10
        monitor-exit(o.class);
        return r2;
    L10:
        th = move-exception;
        throw th;
    }

    private static synchronized long b() {
        monitor-enter(o.class);
        long r1 = c;     // Catch: Throwable -> L7
        c = 1 + r1;     // Catch: Throwable -> L7
        monitor-exit(o.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private void b(b r5, long r6) {
        c r0 = this.f767a;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (c.m688a(this.f767a) == true) goto L14;
        long r7 = r6 + a();     // Catch: Throwable -> L15
        if (r7 < 0) goto L12;
        d r1 = new d();     // Catch: Throwable -> L15
        r1.a = r5.a;     // Catch: Throwable -> L15
        r1.f773a = r5;     // Catch: Throwable -> L15
        r1.f772a = r7;     // Catch: Throwable -> L15
        c.a(this.f767a, r1);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + r7);     // Catch: Throwable -> L15
    L14:
        throw new IllegalStateException("Timer was canceled");     // Catch: Throwable -> L15
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m684a() {
        com.xiaomi.channel.commonutils.logger.b.m189a("quit. finalizer:" + this.f766a);
        this.f767a.a();
    }

    public void a(int r3) {
        c r0 = this.f767a;
        monitor-enter(r0);
        c.a(this.f767a).a(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(int r3, b r4) {
        c r0 = this.f767a;
        monitor-enter(r0);
        c.a(this.f767a).a(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(b r3) {
        if (com.xiaomi.channel.commonutils.logger.b.a() < 1) goto L5;
    L9:
        r3.run();
        return;
    L5:
        if (Thread.currentThread() == this.f767a) goto L9;
        com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
        throw new RejectedExecutionException("Run job outside job thread");
    }

    public void a(b r4, long r5) {
        if (r5 < 0) goto L7;
        b(r4, r5);
        return;
    L7:
        throw new IllegalArgumentException("delay < 0: " + r5);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m685a() {
        return this.f767a.m689a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m686a(int r3) {
        c r0 = this.f767a;
        monitor-enter(r0);
        boolean r4 = c.a(this.f767a).m693a(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m687b() {
        c r0 = this.f767a;
        monitor-enter(r0);
        c.a(this.f767a).m690a();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
