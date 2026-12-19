package com.applovin.impl;

import android.os.Process;
import android.os.SystemClock;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class zf {
    private final PriorityBlockingQueue a;
    private final com.applovin.impl.sdk.k b;

    static /* synthetic */ class a {
    }

    private static class b extends Thread {
        private final BlockingQueue a;
        private final com.applovin.impl.sdk.k b;

        private b(BlockingQueue r2, int r3, com.applovin.impl.sdk.k r4) {
            super(com.yy.base.taskexecutor.hook.f.f("AppLovinSdk:network", "\u200bcom.applovin.impl.zf$b"));
            if (r2 == null) goto L10;
            if (r4 == null) goto L8;
            this.a = r2;
            this.b = r4;
            setPriority(((Integer) r4.a(oj.T)).intValue());
            return;
        L8:
            throw new IllegalArgumentException("No sdk specified");
        L10:
            throw new IllegalArgumentException("No request queue specified");
        }

        /* synthetic */ b(BlockingQueue r1, int r2, com.applovin.impl.sdk.k r3, a r4) {
            this(r1, r2, r3);
        }

        private HttpURLConnection a(c r4) {
            HttpURLConnection r0 = (HttpURLConnection) new URL(c.c(r4)).openConnection();
            r0.setRequestMethod(c.d(r4));
            r0.setConnectTimeout(c.e(r4));
            r0.setReadTimeout(c.e(r4));
            r0.setDefaultUseCaches(false);
            r0.setAllowUserInteraction(false);
            r0.setUseCaches(false);
            r0.setInstanceFollowRedirects(true);
            r0.setDoInput(true);
            if (c.f(r4).isEmpty() == true) goto L8;
            Iterator r5 = c.f(r4).entrySet().iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            Map.Entry r1 = (Map.Entry) r5.next();
            r0.setRequestProperty((String) r1.getKey(), (String) r1.getValue());
        L8:
            return r0;
        }

        private void a() {
            b((c) this.a.take());
        }

        private static /* synthetic */ void a(c r0, d r1) {
            c.g(r0).accept(r1);
        }

        private void b(final c r18) {
            boolean r0 = ((Boolean) this.b.a(oj.M)).booleanValue();
            int r6 = 0;
            byte[] r8 = null;
            r8 = null;
            r8 = null;
            InputStream r9 = null;
            r9 = null;
            r9 = null;
            byte[] r10 = null;
            r8 = null;
            r8 = null;
            long r11 = SystemClock.elapsedRealtime();
            if (r0 == true) goto L152;
            HttpURLConnection r3 = a(r18);     // Catch: Throwable -> L97
        L95:
            th = th;
            InputStream r5 = null;
        L121:
            long r12 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L112
            this.b.L();     // Catch: Throwable -> L112
            if (com.applovin.impl.sdk.t.a() == false) goto L102;
            this.b.L().d("NetworkCommunicationThread", "Failed to make HTTP request", th);     // Catch: Throwable -> L112
        L102:
            if (r3 != null) goto L117;
            Throwable r4 = th;
            byte[] r1 = null;
            byte[] r7 = null;
        L109:
            zp.a(r5, this.b);
            zp.a(r9, this.b);
            zp.a(r3, this.b);
            final d r2 = d.a().a(r6).a(r1).b(r7).a(r12 - r11).a(r4).a();
            Executor r13 = c.b(r18);
            Runnable r14 = new pb0(r18, r2);
        L110:
            r13.execute(r14);
            return;
        L117:
            InputStream r15 = r3.getErrorStream();     // Catch: Throwable -> L106
            r7 = c4.a(r15, this.b);     // Catch: Throwable -> L116
            r4 = th;
            r1 = null;
            r9 = r15;
        L107:
            r7 = null;
            r9 = r15;
            r4 = th;
            r1 = null;
        L106:
            r15 = null;
        L112:
            th = move-exception;
            zp.a(r5, this.b);
            zp.a(null, this.b);
            zp.a(r3, this.b);
            throw th;
        L83:
            if (c.a(r18) != null) goto L85;
        L87:
            r11 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L95
            r6 = r3.getResponseCode();     // Catch: Throwable -> L95
            r12 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L95
            if (r6 <= 0) goto L94;
            r5 = r3.getInputStream();     // Catch: Throwable -> L95
            r1 = c4.a(r5, this.b);     // Catch: Throwable -> L92
            r4 = null;
            r7 = null;
        L92:
            th = th;
            goto L121
        L94:
            r1 = null;
            r4 = null;
            r5 = null;
            r7 = null;
            goto L109
        L85:
            if (c.a(r18).length <= 0) goto L87;
            r3.setDoOutput(true);     // Catch: Throwable -> L95
            r3.setFixedLengthStreamingMode(c.a(r18).length);     // Catch: Throwable -> L95
            OutputStream r16 = r3.getOutputStream();     // Catch: Throwable -> L95
            r16.write(c.a(r18));     // Catch: Throwable -> L95
            r16.close();     // Catch: Throwable -> L95
        L97:
            th = th;
            r3 = null;
            r5 = null;
            goto L121
        L152:
            HttpURLConnection r17 = a(r18);     // Catch: Throwable -> L53
        L51:
            th = move-exception;
            Throwable r19 = th;
            byte[] r110 = null;
        L150:
            long r111 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L78
            this.b.L();     // Catch: Throwable -> L78
            if (com.applovin.impl.sdk.t.a() == false) goto L58;
            this.b.L().d("NetworkCommunicationThread", "Failed to make HTTP request", r19);     // Catch: Throwable -> L78
        L58:
            if (r17 != null) goto L147;
        L75:
            byte[] r20 = r8;
        L76:
            r10 = r110;
        L77:
            zp.a(r17, this.b);
            final d r21 = d.a().a(r6).a(r10).b(r20).a(r111 - r11).a(r19).a();
            r13 = c.b(r18);
            r14 = new ob0(r18, r21);
            goto L110
        L147:
            InputStream r22 = r17.getErrorStream();     // Catch: Throwable -> L73
            r8 = c4.a(r22, this.b);     // Catch: Throwable -> L64
            if (r22 == null) goto L75;
            r22.close();     // Catch: Throwable -> L73
            goto L75
        L64:
            th = move-exception;
            if (r22 == null) goto L160;
            r22.close();     // Catch: Throwable -> L69
        L161:
            throw th;     // Catch: Throwable -> L73
        L69:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L73
            throw th;     // Catch: Throwable -> L73
        L160:
            throw th;     // Catch: Throwable -> L73
        L73:
            th = move-exception;
            this.b.L().a("NetworkCommunicationThread", r19);     // Catch: Throwable -> L115
            this.b.B().a("NetworkCommunicationThread", "processRequest", th);     // Catch: Throwable -> L115
        L78:
            th = move-exception;
            zp.a(r17, this.b);
            throw th;
        L6:
            if (c.a(r18) != null) goto L8;
        L25:
            r11 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L51
            r6 = r17.getResponseCode();     // Catch: Throwable -> L51
            r111 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L51
            if (r6 > 0) goto L154;
            r20 = null;
            r19 = null;
            goto L77
        L154:
            InputStream r23 = r17.getInputStream();     // Catch: Throwable -> L44
            r110 = c4.a(r23, this.b);     // Catch: Throwable -> L35
            if (r23 != null) goto L125;
        L34:
            r20 = null;
            r19 = null;
            goto L76
        L125:
            r23.close();     // Catch: Throwable -> L32
        L32:
            th = th;
        L141:
            this.b.L().a("NetworkCommunicationThread", th);     // Catch: Throwable -> L48
            this.b.B().a("NetworkCommunicationThread", "processRequest", th);     // Catch: Throwable -> L48
        L48:
            th = move-exception;
            r19 = th;
            goto L150
        L35:
            th = move-exception;
            if (r23 == null) goto L158;
            r23.close();     // Catch: Throwable -> L40
        L159:
            throw th;     // Catch: Throwable -> L44
        L40:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L44
            throw th;     // Catch: Throwable -> L44
        L158:
            throw th;     // Catch: Throwable -> L44
        L44:
            th = th;
            r110 = null;
            goto L141
        L8:
            if (c.a(r18).length <= 0) goto L25;
            r17.setDoOutput(true);     // Catch: Throwable -> L51
            r17.setFixedLengthStreamingMode(c.a(r18).length);     // Catch: Throwable -> L51
            OutputStream r24 = r17.getOutputStream();     // Catch: Throwable -> L23
            r24.write(c.a(r18));     // Catch: Throwable -> L14
            r24.close();     // Catch: Throwable -> L23
            goto L25
        L14:
            th = move-exception;
            if (r24 == null) goto L156;
            r24.close();     // Catch: Throwable -> L19
        L157:
            throw th;     // Catch: Throwable -> L23
        L19:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L23
            throw th;     // Catch: Throwable -> L23
        L156:
            throw th;     // Catch: Throwable -> L23
        L23:
            th = move-exception;
            this.b.L().a("NetworkCommunicationThread", th);     // Catch: Throwable -> L51
            this.b.B().a("NetworkCommunicationThread", "processRequest", th);     // Catch: Throwable -> L51
        L53:
            th = move-exception;
            r19 = th;
            r17 = null;
            r110 = null;
            goto L150
        }

        private static /* synthetic */ void b(c r0, d r1) {
            c.g(r0).accept(r1);
        }

        public static /* synthetic */ void c(c r0, d r1) {
            a(r0, r1);
        }

        public static /* synthetic */ void d(c r0, d r1) {
            b(r0, r1);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
        L6:
            a();     // Catch: InterruptedException -> L5
        L5:
            Thread.currentThread().interrupt();
            goto L6
        }
    }

    public static class c implements Comparable {
        private static final AtomicInteger j = null;
        private final String a;
        private final String b;
        private final Map c;
        private final byte[] d;
        private final int f;
        private final androidx.core.util.a g;
        private final Executor h;
        private final int i;

        public static class a {
            private String a;
            private String b;
            private Map c;
            private byte[] d;
            private int e;
            private androidx.core.util.a f;
            private Executor g;

            public a() {
                this.c = new HashMap();
            }

            static /* synthetic */ Map a(a r0) {
                return r0.c;
            }

            static /* synthetic */ byte[] b(a r0) {
                return r0.d;
            }

            static /* synthetic */ int c(a r0) {
                return r0.e;
            }

            static /* synthetic */ androidx.core.util.a d(a r0) {
                return r0.f;
            }

            static /* synthetic */ Executor e(a r0) {
                return r0.g;
            }

            static /* synthetic */ String f(a r0) {
                return r0.a;
            }

            static /* synthetic */ String g(a r0) {
                return r0.b;
            }

            public a a(int r1) {
                this.e = r1;
                return this;
            }

            public a a(androidx.core.util.a r1) {
                this.f = r1;
                return this;
            }

            public a a(String r1) {
                this.a = r1;
                return this;
            }

            public a a(String r2, String r3) {
                this.c.put(r2, r3);
                return this;
            }

            public a a(Map r1) {
                if (r1 != null) goto L5;
                r1 = new HashMap();
            L5:
                this.c = r1;
                return this;
            }

            public a a(Executor r1) {
                this.g = r1;
                return this;
            }

            public a a(byte[] r1) {
                this.d = r1;
                return this;
            }

            public c a() {
                return new c(this, null);
            }

            public a b(String r1) {
                this.b = r1;
                return this;
            }
        }

        static {
            j = new AtomicInteger();
        }

        private c(a r2) {
            this.a = a.f(r2);
            this.b = a.g(r2);
            if (a.a(r2) == null) goto L5;
            Map r0 = a.a(r2);
        L6:
            this.c = r0;
            this.d = a.b(r2);
            this.f = a.c(r2);
            this.g = a.d(r2);
            this.h = a.e(r2);
            this.i = j.incrementAndGet();
            return;
        L5:
            r0 = Collections.emptyMap();
            goto L6
        }

        /* synthetic */ c(a r1, a r2) {
            this(r1);
        }

        static /* synthetic */ byte[] a(c r0) {
            return r0.d;
        }

        static /* synthetic */ Executor b(c r0) {
            return r0.h;
        }

        static /* synthetic */ String c(c r0) {
            return r0.a;
        }

        static /* synthetic */ String d(c r0) {
            return r0.b;
        }

        static /* synthetic */ int e(c r0) {
            return r0.f;
        }

        static /* synthetic */ Map f(c r0) {
            return r0.c;
        }

        static /* synthetic */ androidx.core.util.a g(c r0) {
            return r0.g;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return h((c) r1);
        }

        public int h(c r2) {
            return this.i - r2.i;
        }
    }

    public static class d {
        private final int a;
        private final byte[] b;
        private final byte[] c;
        private final long d;
        private final Throwable e;

        public static class a {
            private int a;
            private byte[] b;
            private byte[] c;
            private long d;
            private Throwable e;

            public a() {
            }

            static /* synthetic */ int a(a r0) {
                return r0.a;
            }

            static /* synthetic */ byte[] b(a r0) {
                return r0.b;
            }

            static /* synthetic */ byte[] c(a r0) {
                return r0.c;
            }

            static /* synthetic */ long d(a r2) {
                return r2.d;
            }

            static /* synthetic */ Throwable e(a r0) {
                return r0.e;
            }

            public a a(int r1) {
                this.a = r1;
                return this;
            }

            public a a(long r1) {
                this.d = r1;
                return this;
            }

            public a a(Throwable r1) {
                this.e = r1;
                return this;
            }

            public a a(byte[] r1) {
                this.b = r1;
                return this;
            }

            public d a() {
                return new d(this, null);
            }

            public a b(byte[] r1) {
                this.c = r1;
                return this;
            }
        }

        private d(a r3) {
            this.a = a.a(r3);
            this.b = a.b(r3);
            this.c = a.c(r3);
            this.d = a.d(r3);
            this.e = a.e(r3);
        }

        /* synthetic */ d(a r1, a r2) {
            this(r1);
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.a;
        }

        public int c() {
            Throwable r0 = this.e;
            if (r0 == null) goto L5;
            throw r0;
        L5:
            return this.a;
        }

        public byte[] d() {
            Throwable r0 = this.e;
            if (r0 == null) goto L5;
            throw r0;
        L5:
            return this.b;
        }

        public long e() {
            return this.d;
        }

        public byte[] f() {
            return this.c;
        }
    }

    public zf(com.applovin.impl.sdk.k r2) {
        this.a = new PriorityBlockingQueue();
        this.b = r2;
    }

    public void a() {
        int r0 = 0;
    L4:
        if (r0 >= ((Integer) this.b.a(oj.S)).intValue()) goto L6;
        com.yy.base.taskexecutor.hook.f.h(new b(this.a, r0, this.b, null), "\u200bcom.applovin.impl.zf").start();
        r0 = r0 + 1;
        goto L4
    }

    public void a(c r2) {
        if (r2 == null) goto L6;
        this.a.add(r2);
        return;
    L6:
        throw new IllegalArgumentException("No request specified");
    }
}
