package com.yy.hiidostatis.defs.handler;

import android.content.Context;
import com.yy.hiidostatis.defs.controller.g;
import com.yy.hiidostatis.inner.util.i;
import com.yy.hiidostatis.inner.util.j;
import com.yy.hiidostatis.inner.util.l;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private Map<String, com.yy.hiidostatis.api.d> a;
    private Map<String, f> b;
    private g c;
    private Context d;
    private String e;
    private String f;
    private String g;
    private String h;
    long i;

    /* JADX INFO: renamed from: com.yy.hiidostatis.defs.handler.a$a, reason: collision with other inner class name */
    class RunnableC1013a implements Runnable {
        final /* synthetic */ a a;

        RunnableC1013a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = a.a(this.a).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiidostatis.api.d) ((Map.Entry) r0.next()).getValue()).g();
            goto L4
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = a.b(this.a).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((f) ((Map.Entry) r0.next()).getValue()).c();
            goto L4
        L6:
            Iterator r1 = a.a(this.a).entrySet().iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            ((com.yy.hiidostatis.api.d) ((Map.Entry) r1.next()).getValue()).g();
            goto L8
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = a.b(this.a).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((f) ((Map.Entry) r0.next()).getValue()).b();
            goto L4
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;
        final /* synthetic */ String f;
        final /* synthetic */ Map g;
        final /* synthetic */ a h;

        d(a r1, String r2, int r3, String r4, long r5, String r7, Map r8) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r7;
            this.g = r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiidostatis.api.d r2 = a.c(this.h, this.a);
            if (r2 == null) goto L5;
            r2.f(this.b, this.c, this.d, this.f, this.g);
            return;
        L5:
            com.yy.hiidostatis.inner.util.log.c.z(this, "NOT Init %s MetricsWork", new Object[]{this.a});
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ long f;
        final /* synthetic */ a g;

        e(a r1, String r2, int r3, String r4, String r5, long r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiidostatis.api.d r2 = a.c(this.g, this.a);
            if (r2 == null) goto L5;
            r2.d(this.b, this.c, this.d, this.f);
            return;
        L5:
            com.yy.hiidostatis.inner.util.log.c.z(this, "NOT Init %s MetricsWork", new Object[]{this.a});
        }
    }

    private class f {
        private com.yy.hiidostatis.api.d a;
        private long b;
        private volatile j c;
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: com.yy.hiidostatis.defs.handler.a$f$a, reason: collision with other inner class name */
        class C1014a extends j {
            final /* synthetic */ f f;

            C1014a(f r1) {
                this.f = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.a(this.f).g();
            }
        }

        public f(a r1, com.yy.hiidostatis.api.d r2, long r3) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
        }

        static /* synthetic */ com.yy.hiidostatis.api.d a(f r0) {
            return r0.a;
        }

        public synchronized void b() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.c == null) goto L7;
            monitor-exit(this);
            return;
        L7:
            this.c = new C1014a(this);     // Catch: Throwable -> L10
            i r1 = l.d().f();     // Catch: Throwable -> L10
            j r2 = this.c;     // Catch: Throwable -> L10
            long r3 = this.b;     // Catch: Throwable -> L10
            r1.c(r2, r3 * 1000, 1000 * r3);     // Catch: Throwable -> L10
            monitor-exit(this);
        }

        public synchronized void c() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.c != null) goto L7;
            monitor-exit(this);
            return;
        L7:
            this.c.a();     // Catch: Throwable -> L10
            this.c = null;     // Catch: Throwable -> L10
            monitor-exit(this);
        }
    }

    public a(Context r2, String r3, String r4, String r5, String r6, long r7) {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.i = r7;
    }

    static /* synthetic */ Map a(a r0) {
        return r0.a;
    }

    static /* synthetic */ Map b(a r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiidostatis.api.d c(a r0, String r1) {
        return r0.i(r1);
    }

    private com.yy.hiidostatis.api.d e(String r1, long r2, long r4) {
        com.yy.hiidostatis.api.d r3 = g(r2, r4);
        if (r3 == null) goto L5;
        this.a.put(r1, r3);
        f r5 = new f(this, r3, r4);
        r5.b();
        this.b.put(r1, r5);
    L6:
        return r3;
    L5:
        com.yy.hiidostatis.inner.util.log.c.d(this, "Create %s MetricsWorker error", new Object[]{r1});
        goto L6
    }

    private com.yy.hiidostatis.api.d g(long r10, long r12) {
        return h(r10, r12, this.e, this.f, this.g, this.h);
    }

    private com.yy.hiidostatis.api.d h(long r18, long r20, String r22, String r23, String r24, String r25) {
        com.yy.hiidostatis.inner.a r1 = com.yy.hiidostatis.pref.a.l(r22);     // Catch: Throwable -> L8
        File r3 = new File(this.d.getCacheDir().getAbsolutePath() + "/hiido_metrics");     // Catch: Throwable -> L8
        r3.mkdirs();     // Catch: Throwable -> L8
        if (this.c != null) goto L6;
        this.c = new g(r1, r3, 20, 2);     // Catch: Throwable -> L8
    L6:
        return new com.yy.hiidostatis.api.d(this.d, 10, this.c, r18, r22, r23, r24, r25, r1.c());
    L8:
        return null;
    }

    private com.yy.hiidostatis.api.d i(String r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.isEmpty() == false) goto L7;
        return null;
    L7:
        return this.a.get(r2);
    }

    public com.yy.hiidostatis.api.d d(String r7, long r8) {
        if (this.a.containsKey(r7) == false) goto L7;
        return null;
    L7:
        return e(r7, this.i, r8);
    }

    public boolean f(String r2) {
        return this.a.containsKey(r2);
    }

    public void j() {
        l.d().c(new RunnableC1013a(this));
    }

    public void k() {
        l.d().c(new b(this));
    }

    public void l() {
        l.d().c(new c(this));
    }

    public void m(String r11, int r12, String r13, String r14, long r15) {
        l.d().c(new e(this, r11, r12, r13, r14, r15));
    }

    public void n(String r12, int r13, String r14, long r15, String r17, Map<String, String> r18) {
        l.d().c(new d(this, r12, r13, r14, r15, r17, r18));
    }

    public void o(String r1) {
        this.f = r1;
    }
}
