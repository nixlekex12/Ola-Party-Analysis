package com.yy.mobile.http;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class j implements v {
    protected static int o = 4096;
    protected final Map<String, Queue<Request>> a;
    protected final Set<Request> b;
    protected final PriorityBlockingQueue<Request> c;
    protected final PriorityBlockingQueue<Request> d;
    protected final Map<String, a> e;
    protected AtomicInteger f;
    protected NetworkDispatcher[] g;
    protected e h;
    protected Handler i;
    protected final b j;
    protected final String k;
    protected final AtomicBoolean l;
    protected final List<t> m;
    protected boolean n;

    private static class a {
        TreeSet<Request> a;
        Set<Request> b;

        private a() {
            this.a = new TreeSet();
            this.b = new HashSet();
        }

        /* synthetic */ a(i r1) {
            this();
        }
    }

    static {
    }

    public j(int r4, Handler r5, String r6) {
        this.a = new HashMap(8);
        this.b = new HashSet(10);
        this.c = new PriorityBlockingQueue(32);
        this.d = new PriorityBlockingQueue(32);
        this.e = new HashMap(8);
        this.f = new AtomicInteger();
        this.l = new AtomicBoolean(false);
        this.m = new ArrayList(2);
        this.n = false;
        this.g = new NetworkDispatcher[r4];
        this.i = r5;
        this.j = new b(o);
        this.k = r6;
    }

    public j(int r3, String r4) {
        this(r3, new b0(Looper.getMainLooper()), r4);
    }

    @Override // com.yy.mobile.http.v
    public boolean a() {
        return this.n;
    }

    @Override // com.yy.mobile.http.v
    public Request b(Request r5) {
        if (r5 != null) goto L4;
        return r5;
    L4:
        int r0 = 0;
    L6:
        if (r0 >= this.m.size()) goto L11;
        if (this.m.get(r0).a(r5) == false) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return r5;
    L11:
        r5.n(this);
        Set<Request> r1 = this.b;
        monitor-enter(r1);
        this.b.add(r5);     // Catch: Throwable -> L37
        monitor-exit(r1);     // Catch: Throwable -> L37
        r5.j(j());
        if (r5.shouldCache() == false) goto L18;
        Map<String, Queue<Request>> r2 = this.a;
        monitor-enter(r2);
        String r3 = r5.getKey();     // Catch: Throwable -> L34
        if (this.a.containsKey(r3) == false) goto L30;
        Queue<Request> r4 = this.a.get(r3);     // Catch: Throwable -> L34
        if (r4 != null) goto L28;
        r4 = new LinkedList();     // Catch: Throwable -> L34
    L28:
        r4.add(r5);     // Catch: Throwable -> L34
        this.a.put(r3, r4);     // Catch: Throwable -> L34
    L32:
        monitor-exit(r2);     // Catch: Throwable -> L34
        return r5;
    L30:
        if (k(r5) == true) goto L32;
        this.a.put(r3, null);     // Catch: Throwable -> L34
        this.c.add(r5);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    L18:
        if (k(r5) == true) goto L20;
        this.d.add(r5);
    L20:
        return r5;
    L37:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.http.v
    public void c(boolean r4) {
        if (n.e() == false) goto L5;
        n.a("Set debug to %b", new Object[]{Boolean.valueOf(r4)});
    L5:
        this.n = r4;
    }

    @Override // com.yy.mobile.http.v
    public void d(t r3) {
        List<t> r0 = this.m;
        monitor-enter(r0);
        this.m.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.http.v
    public AtomicBoolean e() {
        return this.l;
    }

    @Override // com.yy.mobile.http.v
    public void f(Request r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        Set<Request> r0 = this.b;
        monitor-enter(r0);
        this.b.remove(r8);     // Catch: Throwable -> L36
        monitor-exit(r0);     // Catch: Throwable -> L36
        if (r8.shouldCache() == false) goto L20;
        Map<String, Queue<Request>> r1 = this.a;
        monitor-enter(r1);
        String r2 = r8.getKey();     // Catch: Throwable -> L17
        Queue<Request> r3 = this.a.remove(r2);     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        n.f("Releasing %d waiting requests for cacheKey=%s.", new Object[]{Integer.valueOf(r3.size()), r2});     // Catch: Throwable -> L17
        this.c.addAll(r3);     // Catch: Throwable -> L17
    L15:
        monitor-exit(r1);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L20:
        String r4 = r8.b();
        if (r8.a() <= 0) goto L35;
        if (r4 == null) goto L45;
        Map<String, a> r5 = this.e;
        monitor-enter(r5);
        a r6 = this.e.get(r4);     // Catch: Throwable -> L32
        if (r6 == null) goto L30;
        r6.b.remove(r8);     // Catch: Throwable -> L32
        r6.a.remove(r8);     // Catch: Throwable -> L32
        this.e.put(r4, r6);     // Catch: Throwable -> L32
        if (r6.a.size() <= 0) goto L30;
        h(r6.a.first());     // Catch: Throwable -> L32
    L30:
        monitor-exit(r5);     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        throw th;
    L45:
        return;
    L35:
        return;
    L36:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.http.v
    public b g() {
        return this.j;
    }

    @Override // com.yy.mobile.http.v
    public Handler getHandler() {
        return this.i;
    }

    protected Request h(Request r5) {
        if (r5 != null) goto L5;
        return r5;
    L5:
        if (r5.shouldCache() == false) goto L7;
        Map<String, Queue<Request>> r0 = this.a;
        monitor-enter(r0);
        String r1 = r5.getKey();     // Catch: Throwable -> L23
        if (this.a.containsKey(r1) == false) goto L19;
        Queue<Request> r2 = this.a.get(r1);     // Catch: Throwable -> L23
        if (r2 != null) goto L17;
        r2 = new LinkedList();     // Catch: Throwable -> L23
    L17:
        r2.add(r5);     // Catch: Throwable -> L23
        this.a.put(r1, r2);     // Catch: Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return r5;
    L19:
        if (l(r5) == true) goto L21;
        this.a.put(r1, null);     // Catch: Throwable -> L23
        this.c.add(r5);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    L7:
        if (l(r5) == true) goto L9;
        this.d.add(r5);
    L9:
        return r5;
    }

    public void i() {
        Set<Request> r0 = this.b;
        monitor-enter(r0);
        Iterator<Request> r1 = this.b.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().cancel();     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public int j() {
        return this.f.incrementAndGet();
    }

    public boolean k(Request r8) {
        String r0 = r8.b();
        boolean r2 = false;
        if (r8.a() <= 0) goto L21;
        if (r0 == null) goto L21;
        Map<String, a> r1 = this.e;
        monitor-enter(r1);
    L18:
        th = move-exception;
        throw th;
    L8:
        if (this.e.containsKey(r0) == false) goto L15;
        a r3 = this.e.get(r0);     // Catch: Throwable -> L18
        if (r3.b.size() < r8.a()) goto L12;
        r3.a.add(r8);     // Catch: Throwable -> L18
        n.f("Threshold control waiting,type=%s,url=%s,running=%s,waiting=%d", new Object[]{r0, r8.getUrl(), r3.b, Integer.valueOf(r3.a.size())});     // Catch: Throwable -> L18
        r2 = true;
    L13:
        Map<String, a> r9 = this.e;     // Catch: Throwable -> L18
    L14:
        r9.put(r0, r3);     // Catch: Throwable -> L18
        monitor-exit(r1);     // Catch: Throwable -> L18
        goto L21
    L12:
        r3.b.add(r8);     // Catch: Throwable -> L18
        r3.a.remove(r8);     // Catch: Throwable -> L18
        goto L13
    L15:
        r3 = new a(null);     // Catch: Throwable -> L18
        r3.b.add(r8);     // Catch: Throwable -> L18
        r9 = this.e;     // Catch: Throwable -> L18
    L21:
        return r2;
    }

    public boolean l(Request r6) {
        String r0 = r6.b();
        boolean r2 = false;
        if (r6.a() <= 0) goto L13;
        if (r0 == null) goto L13;
        if (this.e.containsKey(r0) == false) goto L12;
        a r1 = this.e.get(r0);
        if (r1.b.size() < r6.a()) goto L10;
        r2 = true;
        r1.a.add(r6);
    L11:
        this.e.put(r0, r1);
        goto L13
    L10:
        r1.b.add(r6);
        r1.a.remove(r6);
        goto L11
    L12:
        r1 = new a(null);
        r1.b.add(r6);
    L13:
        return r2;
    }

    public void m() {
        i();
        e r0 = this.h;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        int r1 = 0;
    L6:
        NetworkDispatcher[] r2 = this.g;
        if (r1 >= r2.length) goto L12;
        NetworkDispatcher r3 = r2[r1];
        if (r3 == null) goto L11;
        r3.d();
    L11:
        r1 = r1 + 1;
        goto L6
    }

    @Override // com.yy.mobile.http.v
    public void start() {
        m();
        e r0 = new e(this.c, this.d, this.k, this);
        this.h = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.yy.mobile.http.DefaultRequestProcessor").start();
        int r1 = 0;
    L4:
        if (r1 >= this.g.length) goto L6;
        NetworkDispatcher r2 = new NetworkDispatcher(this.d, this.k + "#" + r1, this);
        this.g[r1] = r2;
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.yy.mobile.http.DefaultRequestProcessor").start();
        r1 = r1 + 1;
        goto L4
    }
}
