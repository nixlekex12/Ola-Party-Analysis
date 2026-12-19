package com.yy.base.logger;

import android.os.SystemClock;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    private static final com.yy.base.taskexecutor.j a = null;
    private static volatile com.yy.base.logger.printer.transformation.a b;

    static /* synthetic */ class a {
    }

    public interface b {
        void a(String r1, Object... r2);

        void b(File r1, String r2, Object... r3);

        void c(String r1, Object... r2);
    }

    private static class c implements b {
        d a;
        private int b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ long c;
            final /* synthetic */ String d;
            final /* synthetic */ Object[] f;
            final /* synthetic */ c g;

            a(c r1, String r2, int r3, long r4, String r6, Object[] r7) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r6;
                this.f = r7;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("PathLog", "PathLogItem start:%s", new Object[]{this.a});
                this.g.a = d.h();
                c r0 = this.g;
                if (r0.a != null) goto L5;
                r0.a = new d(null);
            L5:
                this.g.a.k(this.b, this.a, this.c, this.d, this.f);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ Object[] c;
            final /* synthetic */ c d;

            b(c r1, String r2, long r3, Object[] r5) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.d.a;
                if (r0 == null) goto L6;
                r0.e(this.a, this.b, this.c);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.base.logger.o$c$c, reason: collision with other inner class name */
        class RunnableC0810c implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ Object[] c;
            final /* synthetic */ c d;

            RunnableC0810c(c r1, String r2, long r3, Object[] r5) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("PathLog", "PathLogItem end real:%s", new Object[]{this.a});
                d r0 = this.d.a;
                if (r0 == null) goto L6;
                r0.f(this.a, this.b, this.c);
                this.d.a.i();
                this.d.a = null;
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ File a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ Object[] d;
            final /* synthetic */ c f;

            d(c r1, File r2, long r3, String r5, Object[] r6) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
                this.d = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r1 = this.f.a;
                if (r1 == null) goto L6;
                r1.g(this.a, this.b, this.c, this.d);
                this.f.a.i();
                this.f.a = null;
                return;
            }
        }

        public c(int r11, String r12, String r13, Object... r14) {
            this.b = r11;
            if (r11 >= m.h()) goto L6;
            return;
        L6:
            if (com.yy.base.utils.g.e() == false) goto L8;
            long r0 = SystemClock.elapsedRealtime();
        L9:
            long r6 = r0;
            com.yy.base.taskexecutor.j r1 = o.a();
            a r2 = new a(this, r12, r11, r6, r13, r14);
            if (com.yy.base.utils.g.e() == false) goto L12;
            long r15 = 0;
        L13:
            r1.execute(r2, r15);
            return;
        L12:
            r15 = 5000;
            goto L13
        L8:
            r0 = 1;
            goto L9
        }

        @Override // com.yy.base.logger.o.b
        public void a(String r9, Object... r10) {
            if (this.b >= m.h()) goto L6;
            return;
        L6:
            if (this.a != null) goto L9;
            return;
        L9:
            if (com.yy.base.utils.g.e() == false) goto L11;
            long r0 = SystemClock.elapsedRealtime();
        L12:
            long r5 = r0;
            com.yy.base.taskexecutor.j r1 = o.a();
            b r2 = new b(this, r9, r5, r10);
            if (com.yy.base.utils.g.e() == false) goto L15;
            long r11 = 0;
        L16:
            r1.execute(r2, r11);
            return;
        L15:
            r11 = 5000;
            goto L16
        L11:
            r0 = 1;
            goto L12
        }

        @Override // com.yy.base.logger.o.b
        public void b(File r10, String r11, Object... r12) {
            if (this.b >= m.h()) goto L6;
            return;
        L6:
            if (this.a != null) goto L9;
            return;
        L9:
            if (com.yy.base.utils.g.e() == false) goto L11;
            long r0 = SystemClock.elapsedRealtime();
        L12:
            long r5 = r0;
            com.yy.base.taskexecutor.j r1 = o.a();
            d r2 = new d(this, r10, r5, r11, r12);
            if (com.yy.base.utils.g.e() == false) goto L15;
            long r13 = 0;
        L16:
            r1.execute(r2, r13);
            return;
        L15:
            r13 = 5000;
            goto L16
        L11:
            r0 = 1;
            goto L12
        }

        @Override // com.yy.base.logger.o.b
        public void c(String r9, Object... r10) {
            if (this.b >= m.h()) goto L6;
            return;
        L6:
            if (this.a != null) goto L9;
            return;
        L9:
            if (com.yy.base.utils.g.e() == false) goto L11;
            long r0 = SystemClock.elapsedRealtime();
        L12:
            long r5 = r0;
            com.yy.base.taskexecutor.j r1 = o.a();
            RunnableC0810c r2 = new RunnableC0810c(this, r9, r5, r10);
            if (com.yy.base.utils.g.e() == false) goto L15;
            long r11 = 0;
        L16:
            r1.execute(r2, r11);
            return;
        L15:
            r11 = 5000;
            goto L16
        L11:
            r0 = 1;
            goto L12
        }
    }

    private static class d implements b {
        private static final Object f = null;
        private static int g;
        private static d h;
        private StringBuilder a;
        private d b;
        private int c;
        private String d;
        private long e;

        class a implements Runnable {
            final /* synthetic */ File a;
            final /* synthetic */ d b;

            a(d r1, File r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                w1.R0(this.a, d.d(this.b).toString().getBytes(), true);     // Catch: Throwable -> L5
                m.l("PathLog", "end filesize:%s", new Object[]{Long.valueOf(this.a.length())});     // Catch: Throwable -> L5
                return;
            L5:
                th = move-exception;
                m.e("PathLog", th);
            }
        }

        static {
            f = new Object();
        }

        private d() {
            this.a = new StringBuilder();
        }

        /* synthetic */ d(a r1) {
            this();
        }

        static /* synthetic */ StringBuilder d(d r0) {
            return r0.a;
        }

        public static d h() {
            Object r0 = f;
            monitor-enter(r0);
            d r1 = h;     // Catch: Throwable -> L11
            if (r1 == null) goto L9;
            h = r1.b;     // Catch: Throwable -> L11
            r1.b = null;     // Catch: Throwable -> L11
            g--;     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r1;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return null;
        L11:
            th = move-exception;
            throw th;
        }

        private void j() {
            this.d = "";
            StringBuilder r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.length() <= 0) goto L9;
            StringBuilder r1 = this.a;
            r1.delete(0, r1.length());
            return;
        }

        @Override // com.yy.base.logger.o.b
        public void a(String r3, Object... r4) {
            e(r3, -1, r4);
        }

        @Override // com.yy.base.logger.o.b
        public void b(File r7, String r8, Object... r9) {
            g(r7, -1, r8, r9);
        }

        @Override // com.yy.base.logger.o.b
        public void c(String r3, Object... r4) {
            f(r3, -1, r4);
        }

        void e(String r4, long r5, Object... r7) {
            if (p1.G(r4) == true) goto L5;
            return;
        L5:
            if (r5 > 0) goto L8;
            r5 = SystemClock.elapsedRealtime();
        L8:
            long r6 = r5 - this.e;
            this.a.append("time:");
            this.a.append(String.valueOf(r6));
            if (r6 >= 10) goto L13;
            StringBuilder r8 = this.a;
            String r9 = "       ";
        L11:
            r8.append(r9);
            this.a.append(p.a(r4, r7));
            this.a.append("\n");
            return;
        L13:
            if (r6 >= 100) goto L15;
            r8 = this.a;
            r9 = "      ";
            goto L11
        L15:
            r8 = this.a;
            if (r6 >= 1000) goto L18;
            r9 = "     ";
            goto L11
        L18:
            r9 = "    ";
            goto L11
        }

        void f(String r4, long r5, Object... r7) {
            if (r5 > 0) goto L6;
            r5 = SystemClock.elapsedRealtime();
        L6:
            long r6 = r5 - this.e;
            if (p1.G(r4) == false) goto L9;
            this.a.append(p.a(r4, r7));
            this.a.append("   time ");
            this.a.append(String.valueOf(r6));
            this.a.append("\n");
        L9:
            int r8 = this.c;
            if (r8 != com.yy.hago.xlog.i.b) goto L13;
            m.o();
            return;
        L13:
            if (r8 != com.yy.hago.xlog.i.e) goto L15;
            m.d(this.d, this.a.toString(), new Object[0]);
            return;
        L15:
            m.l(this.d, this.a.toString(), new Object[0]);
        }

        void g(File r4, long r5, String r7, Object... r8) {
            if (r5 > 0) goto L6;
            r5 = SystemClock.elapsedRealtime();
        L6:
            long r6 = r5 - this.e;
            if (p1.G(r7) == false) goto L9;
            this.a.append(p.a(r7, r8));
            this.a.append("   time ");
            this.a.append(String.valueOf(r6));
            this.a.append("\n");
        L9:
            if (r4 == null) goto L12;
            u.q(new a(this, r4));
            return;
        }

        void i() {
            j();
            Object r0 = f;
            monitor-enter(r0);
            int r1 = g;     // Catch: Throwable -> L9
            if (r1 >= 10) goto L7;
            this.b = h;     // Catch: Throwable -> L9
            h = this;     // Catch: Throwable -> L9
            g = r1 + 1;     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        public void k(int r2, String r3, long r4, String r6, Object... r7) {
            if (o.b() != null) goto L5;
            o.c(new com.yy.base.logger.printer.transformation.a());
        L5:
            this.c = r2;
            if (r3 != null) goto L9;
            r3 = "";
        L9:
            this.d = r3;
            if (r4 <= 0) goto L12;
            this.e = r4;
        L13:
            this.a.append(p.a(r6, r7));
            this.a.append(" ");
            this.a.append(o.b().a(System.currentTimeMillis()));
            this.a.append("\n");
            return;
        L12:
            this.e = SystemClock.elapsedRealtime();
            goto L13
        }
    }

    static {
        a = u.n(true, false);
    }

    static /* synthetic */ com.yy.base.taskexecutor.j a() {
        return a;
    }

    static /* synthetic */ com.yy.base.logger.printer.transformation.a b() {
        return b;
    }

    static /* synthetic */ com.yy.base.logger.printer.transformation.a c(com.yy.base.logger.printer.transformation.a r0) {
        b = r0;
        return r0;
    }

    public static b d(String r2, String r3, Object... r4) {
        return new c(com.yy.hago.xlog.i.c, r2, r3, r4);
    }
}
