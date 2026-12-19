package com.yy.hiidostatis.message.module.sessionreport;

import com.yy.hiidostatis.message.i;
import com.yy.hiidostatis.message.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class g implements j, i.a, i.b {
    private i a;
    private com.yy.hiidostatis.inner.util.i b;
    private Map<String, Set<String>> c;
    private Map<Long, a> d;
    private Set<String> e;

    public class a extends com.yy.hiidostatis.inner.util.j {
        Map<String, List<String>> f;
        Set<String> g;
        final /* synthetic */ g h;

        public a(g r1) {
            this.h = r1;
            this.f = new HashMap();
            this.g = new HashSet();
        }

        public synchronized void b(String r3, String r4) {
            monitor-enter(this);
            List<String> r0 = this.f.get(r3);     // Catch: Throwable -> L9
            if (r0 != null) goto L6;
            r0 = new ArrayList();     // Catch: Throwable -> L9
            this.f.put(r3, r0);     // Catch: Throwable -> L9
        L6:
            r0.add(r4);     // Catch: Throwable -> L9
            monitor-exit(this);
            return;
        L9:
            th = move-exception;
            throw th;
        }

        public synchronized void c(String r2) {
            monitor-enter(this);
            this.g.add(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            monitor-enter(this);
            ArrayList r0 = new ArrayList();     // Catch: Throwable -> L27
            Iterator<String> r1 = this.g.iterator();     // Catch: Throwable -> L27
        L5:
            if (r1.hasNext() == false) goto L10;
            String r2 = r1.next();     // Catch: Throwable -> L27
            if (g.h(this.h, r2) == true) goto L8;
            Set<String> r3 = (Set) g.i(this.h).get(r2);     // Catch: Throwable -> L27
            g.j(this.h).d(r2, r3);     // Catch: Throwable -> L27
            goto L5
        L8:
            r0.add(r2);     // Catch: Throwable -> L27
            goto L5
        L10:
            Iterator<Map.Entry<String, List<String>>> r4 = this.f.entrySet().iterator();     // Catch: Throwable -> L27
        L12:
            if (r4.hasNext() == false) goto L20;
            Map.Entry<String, List<String>> r5 = r4.next();     // Catch: Throwable -> L27
            if (g.h(this.h, r5.getKey()) == true) goto L15;
            Iterator<String> r6 = r5.getValue().iterator();     // Catch: Throwable -> L27
        L18:
            if (r6.hasNext() == false) goto L12;
            String r7 = r6.next();     // Catch: Throwable -> L27
            g.j(this.h).c(r5.getKey(), r7);     // Catch: Throwable -> L27
            goto L18
        L15:
            r0.add(r5.getKey());     // Catch: Throwable -> L27
            goto L12
        L20:
            Iterator r8 = r0.iterator();     // Catch: Throwable -> L27
        L21:
            if (r8.hasNext() == false) goto L25;
            String r9 = (String) r8.next();     // Catch: Throwable -> L27
            this.g.remove(r9);     // Catch: Throwable -> L27
            this.f.remove(r9);     // Catch: Throwable -> L27
            goto L21
        L25:
            monitor-exit(this);
            return;
        L27:
            th = move-exception;
            throw th;
        }
    }

    public g(i r2) {
        this.c = new ConcurrentHashMap();
        this.d = new HashMap();
        this.e = new HashSet();
        this.a = r2;
    }

    static /* synthetic */ boolean h(g r0, String r1) {
        return r0.l(r1);
    }

    static /* synthetic */ Map i(g r0) {
        return r0.c;
    }

    static /* synthetic */ i j(g r0) {
        return r0.a;
    }

    private synchronized void k(String r2) {
        monitor-enter(this);
        this.e.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized boolean l(String r2) {
        monitor-enter(this);
        boolean r3 = !this.e.contains(r2);
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiidostatis.message.i.b
    public i.c a(i.c r4, String r5, Object r6) {
        e r7 = (e) r6;
        c r8 = (c) r4;
        if (r8 != null) goto L5;
        r8 = new c();
    L5:
        String r9 = r7.a();
        b r0 = r8.b(r9, r7.b);
        if (r0 != null) goto L8;
        r0 = new b();
    L8:
        b r1 = r7.a.a(r7.c, r0);
        r8.c(r9, r7.b, r1, r7.e);
        return r8;
    }

    @Override // com.yy.hiidostatis.message.j
    public void b(String r2) {
        this.a.b(r2);
        this.c.remove(r2);
        k(r2);
    }

    @Override // com.yy.hiidostatis.message.j
    public boolean c(String r2, String r3) {
        return this.a.c(r2, r3);
    }

    @Override // com.yy.hiidostatis.message.j
    public boolean d(String r2, Set<String> r3) {
        return this.a.d(r2, r3);
    }

    @Override // com.yy.hiidostatis.message.i.a
    public i.c e(String r1, i.c r2) {
        return null;
    }

    @Override // com.yy.hiidostatis.message.j
    public boolean f(String r3, String r4, List<e> r5, Map<String, String> r6, Map<String, String> r7) {
        Iterator<e> r8 = r5.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        e r0 = r8.next();
        r0.d = r6;
        r0.e = r7;
        this.a.e(r3, r4, r0);
        goto L4
    L6:
        return true;
    }

    @Override // com.yy.hiidostatis.message.j
    public synchronized void g(String r8, String r9, long r10, Map<String, Long> r12) {
        monitor-enter(this);
        this.a.a(r8, r9, this, this);     // Catch: Throwable -> L32
        this.e.add(r8);     // Catch: Throwable -> L32
        if (r10 <= 0) goto L12;
        a r0 = this.d.get(Long.valueOf(r10));     // Catch: Throwable -> L32
        if (r0 != null) goto L11;
        a r2 = new a(this);     // Catch: Throwable -> L32
        r2.c(r8);     // Catch: Throwable -> L32
        this.d.put(Long.valueOf(r10), r2);     // Catch: Throwable -> L32
        if (this.b != null) goto L10;
        this.b = new com.yy.hiidostatis.inner.util.i();     // Catch: Throwable -> L32
    L10:
        this.b.c(r2, r10, r10);     // Catch: Throwable -> L32
        goto L12
    L11:
        r0.c(r8);     // Catch: Throwable -> L32
    L12:
        if (r12 == null) goto L30;
        HashMap r11 = new HashMap();     // Catch: Throwable -> L32
        HashSet r13 = new HashSet();     // Catch: Throwable -> L32
        Iterator<Map.Entry<String, Long>> r14 = r12.entrySet().iterator();     // Catch: Throwable -> L32
    L15:
        if (r14.hasNext() == false) goto L20;
        Map.Entry<String, Long> r1 = r14.next();     // Catch: Throwable -> L32
        a r3 = this.d.get(r1.getValue());     // Catch: Throwable -> L32
        if (r3 != null) goto L19;
        r3 = new a(this);     // Catch: Throwable -> L32
        this.d.put(r1.getValue(), r3);     // Catch: Throwable -> L32
        r11.put(r1.getValue(), r3);     // Catch: Throwable -> L32
    L19:
        r3.b(r8, r1.getKey());     // Catch: Throwable -> L32
        r13.add(r1.getKey());     // Catch: Throwable -> L32
        goto L15
    L20:
        if (r10 <= 0) goto L23;
        this.c.put(r8, r13);     // Catch: Throwable -> L32
    L23:
        if (this.b != null) goto L25;
        this.b = new com.yy.hiidostatis.inner.util.i();     // Catch: Throwable -> L32
    L25:
        Iterator r15 = r11.entrySet().iterator();     // Catch: Throwable -> L32
    L26:
        if (r15.hasNext() == false) goto L30;
        Map.Entry r16 = (Map.Entry) r15.next();     // Catch: Throwable -> L32
        this.b.c((com.yy.hiidostatis.inner.util.j) r16.getValue(), ((Long) r16.getKey()).longValue(), ((Long) r16.getKey()).longValue());     // Catch: Throwable -> L32
    L30:
        monitor-exit(this);
        return;
    L32:
        th = move-exception;
        throw th;
    }
}
