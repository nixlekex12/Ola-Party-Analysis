package com.yy.hiidostatis.defs.controller;

import com.yy.hiidostatis.inner.util.n;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private File a;
    private ThreadLocal<com.yy.hiidostatis.inner.util.http.f> b;
    private TreeMap<Long, com.yy.hiidostatis.defs.obj.e> c;
    private int d;
    private int e;
    private com.yy.hiidostatis.inner.a f;
    private Set<Long> g;
    private AtomicInteger h;

    class a extends ThreadLocal<com.yy.hiidostatis.inner.util.http.f> {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        protected com.yy.hiidostatis.inner.util.http.f a() {
            com.yy.hiidostatis.inner.util.http.g r0 = new com.yy.hiidostatis.inner.util.http.g();
            r0.k(g.a(this.a).d());
            return r0;
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ com.yy.hiidostatis.inner.util.http.f initialValue() {
            return a();
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiidostatis.defs.obj.e a;
        final /* synthetic */ g b;

        b(g r1, com.yy.hiidostatis.defs.obj.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.k(g.b(this.b));
        }
    }

    class c implements Runnable {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] r1 = g.b(this.a).listFiles();     // Catch: Throwable -> L24
            long r2 = System.currentTimeMillis();     // Catch: Throwable -> L24
            int r4 = g.h(this.a).size();     // Catch: Throwable -> L24
            int r5 = r1.length;     // Catch: Throwable -> L24
            int r6 = 0;
        L5:
            if (r6 >= r5) goto L21;
            File r9 = r1[r6];     // Catch: Throwable -> L24
            if (r4 >= g.i(this.a)) goto L8;
            long r10 = com.yy.hiidostatis.defs.obj.e.h(r9.getName());     // Catch: Throwable -> L18
            if (r10 <= 0) goto L20;
            if ((r10 / 10000) > r2) goto L15;
            r9.delete();     // Catch: Throwable -> L18
            goto L20
        L15:
            if (g.j(this.a).contains(Long.valueOf(r10)) == true) goto L20;
            com.yy.hiidostatis.defs.obj.e r7 = com.yy.hiidostatis.defs.obj.e.g(r9);     // Catch: Throwable -> L18
            g.k(this.a, r7);     // Catch: Throwable -> L18
            r4 = r4 + 1;
        L20:
            r6 = r6 + 1;     // Catch: Throwable -> L24
            goto L5
        L18:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);     // Catch: Throwable -> L24
            goto L20
        L8:
            return;
        L21:
            if (r4 <= 0) goto L38;
            g.l(this.a, 0);     // Catch: Throwable -> L24
            return;
        L38:
            return;
        L24:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiidostatis.defs.obj.e r1 = g.m(this.a);     // Catch: Throwable -> L20 Exception -> L22
            if (r1 != null) goto L8;
            g.n(this.a);     // Catch: Throwable -> L20 Exception -> L22
            g.g(this.a).decrementAndGet();
            return;
        L8:
            String r2 = String.format("%s&hd_stime=%d", new Object[]{r1.c(), Long.valueOf(n.p())});     // Catch: Throwable -> L20 Exception -> L22
            com.yy.hiidostatis.inner.util.http.f r3 = (com.yy.hiidostatis.inner.util.http.f) g.o(this.a).get();     // Catch: Throwable -> L20 Exception -> L22
            boolean r5 = r3.b(r2);     // Catch: Throwable -> L20 Exception -> L22
            com.yy.hiidostatis.inner.util.log.c.b(this, "Return value: %B to send command %s. ", new Object[]{Boolean.valueOf(r5), r2});     // Catch: Throwable -> L20 Exception -> L22
            if (r5 == false) goto L11;
            r1.b(g.b(this.a));     // Catch: Throwable -> L20 Exception -> L22
            g r4 = this.a;     // Catch: Throwable -> L20 Exception -> L22
        L17:
            g.c(r4, 0, true);     // Catch: Throwable -> L20 Exception -> L22
        L24:
            g.g(this.a).decrementAndGet();
            return;
        L11:
            if (r3.c() != 414) goto L13;
        L16:
            r1.b(g.b(this.a));     // Catch: Throwable -> L20 Exception -> L22
            com.yy.hiidostatis.inner.util.log.c.y(this, "httpUtil.getLastStatusCode()=%d,removeInvalid:%s", new Object[]{Integer.valueOf(r3.c()), r1.c()});     // Catch: Throwable -> L20 Exception -> L22
            r4 = this.a;     // Catch: Throwable -> L20 Exception -> L22
            goto L17
        L13:
            if (r3.c() == 400) goto L16;
            com.yy.hiidostatis.inner.util.log.c.b(this, "metric data:%s ; all tryTimes:%d ; createTime:%d", new Object[]{Long.valueOf(r1.d()), Integer.valueOf(r1.e()), Long.valueOf(r1.f())});     // Catch: Throwable -> L20 Exception -> L22
            r1.j();     // Catch: Throwable -> L20 Exception -> L22
            g.d(this.a, r1);     // Catch: Throwable -> L20 Exception -> L22
            g.e(this.a, r1);     // Catch: Throwable -> L20 Exception -> L22
            g.l(this.a, Math.min(180, r1.e() + 1) * g.f(this.a));     // Catch: Throwable -> L20 Exception -> L22
        L20:
            th = move-exception;
            g.g(this.a).decrementAndGet();
            throw th;
        L22:
            e = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);     // Catch: Throwable -> L20
            goto L24
        }
    }

    public g(com.yy.hiidostatis.inner.a r2, File r3, int r4, int r5) {
        this.b = new a(this);
        this.c = new TreeMap();
        this.d = 20;
        this.e = 5;
        this.g = new HashSet();
        this.h = new AtomicInteger(0);
        this.f = r2;
        this.a = r3;
        this.d = r4;
        p();
    }

    static /* synthetic */ com.yy.hiidostatis.inner.a a(g r0) {
        return r0.f;
    }

    static /* synthetic */ File b(g r0) {
        return r0.a;
    }

    static /* synthetic */ void c(g r0, long r1, boolean r3) {
        r0.w(r1, r3);
    }

    static /* synthetic */ void d(g r0, com.yy.hiidostatis.defs.obj.e r1) {
        r0.t(r1);
    }

    static /* synthetic */ void e(g r0, com.yy.hiidostatis.defs.obj.e r1) {
        r0.s(r1);
    }

    static /* synthetic */ int f(g r0) {
        return r0.e;
    }

    static /* synthetic */ AtomicInteger g(g r0) {
        return r0.h;
    }

    static /* synthetic */ TreeMap h(g r0) {
        return r0.c;
    }

    static /* synthetic */ int i(g r0) {
        return r0.d;
    }

    static /* synthetic */ Set j(g r0) {
        return r0.g;
    }

    static /* synthetic */ void k(g r0, com.yy.hiidostatis.defs.obj.e r1) {
        r0.r(r1);
    }

    static /* synthetic */ void l(g r0, long r1) {
        r0.v(r1);
    }

    static /* synthetic */ com.yy.hiidostatis.defs.obj.e m(g r0) {
        return r0.q();
    }

    static /* synthetic */ void n(g r0) {
        r0.p();
    }

    static /* synthetic */ ThreadLocal o(g r0) {
        return r0.b;
    }

    private void p() {
        com.yy.hiidostatis.inner.util.l.d().a(new c(this));
    }

    private com.yy.hiidostatis.defs.obj.e q() {
        TreeMap<Long, com.yy.hiidostatis.defs.obj.e> r0 = this.c;
        monitor-enter(r0);
        Map.Entry<Long, com.yy.hiidostatis.defs.obj.e> r1 = this.c.pollLastEntry();     // Catch: Throwable -> L12
        if (r1 == null) goto L10;
        this.g.add(r1.getKey());     // Catch: Throwable -> L12
        com.yy.hiidostatis.defs.obj.e r2 = r1.getValue();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    private void r(com.yy.hiidostatis.defs.obj.e r5) {
        TreeMap<Long, com.yy.hiidostatis.defs.obj.e> r0 = this.c;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.g.contains(Long.valueOf(r5.d())) == false) goto L7;
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L7:
        if (this.c.containsKey(Long.valueOf(r5.d())) == true) goto L18;
        this.c.put(Long.valueOf(r5.d()), r5);     // Catch: Throwable -> L20
        if (this.c.size() <= this.d) goto L16;
        Map.Entry<Long, com.yy.hiidostatis.defs.obj.e> r6 = this.c.pollFirstEntry();     // Catch: Throwable -> L20
        if (r6 == null) goto L16;
        if (r6.getValue() == null) goto L16;
        t(r6.getValue());     // Catch: Throwable -> L20
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L20
    }

    private void s(com.yy.hiidostatis.defs.obj.e r5) {
        TreeMap<Long, com.yy.hiidostatis.defs.obj.e> r0 = this.c;
        monitor-enter(r0);
        this.g.remove(Long.valueOf(r5.d()));     // Catch: Throwable -> L13
        if (this.c.containsKey(Long.valueOf(r5.d())) == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L9:
        if (this.c.size() >= this.d) goto L11;
        this.c.put(Long.valueOf(r5.d()), r5);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private void t(com.yy.hiidostatis.defs.obj.e r3) {
        com.yy.hiidostatis.inner.util.l.d().a(new b(this, r3));
    }

    private void v(long r2) {
        w(r2, false);
    }

    private void w(long r4, boolean r6) {
        if (this.h.get() <= 1) goto L5;
        return;
    L5:
        this.h.incrementAndGet();
        com.yy.hiidostatis.inner.util.l.d().b(new d(this), r4 * 1000);
    }

    public void u(String r2, long r3) {
        r(new com.yy.hiidostatis.defs.obj.e(r2, r3));
        w(0, true);
    }
}
