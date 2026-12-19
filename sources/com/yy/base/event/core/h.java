package com.yy.base.event.core;

import com.yy.base.logger.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class h {
    protected final TreeSet<g> a;
    protected final a b;
    private volatile d c;

    public h(a r3) {
        this.a = new TreeSet(g.g);
        this.b = r3;
    }

    private void f(d r5) {
        d r0 = new d(r5.e(), this.b, true);
        r0.k(r5.d());
        this.c = r0;
    }

    private void h() {
        int r0 = i();
        if (r0 <= 60) goto L12;
        m.w("FrameWork_Event", "too many connections: " + r0 + " add to: " + this.b, new Object[0]);
        Iterator<g> r1 = this.a.iterator();
    L6:
        if (r1.hasNext() == false) goto L19;
        g r2 = r1.next();
        if (r2 == null) goto L11;
        if (r2.e() == true) goto L6;
    L11:
        r1.remove();
        goto L6
    L19:
        return;
    }

    public synchronized void a(g r4) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if ((!this.a.add(r4)) == false) goto L9;
        m.w("FrameWork_Event", "add event destination warning, destination already exist : " + r4.toString(), new Object[0]);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L9:
        if (this.b.c() == true) goto L11;
    L13:
        d(r4);     // Catch: Throwable -> L16
        h();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L11:
        if (this.c == null) goto L13;
        b(this.c, r4);     // Catch: Throwable -> L16
        goto L13
    }

    public void b(d r1, g r2) {
        if (r2.d(r1) == true) goto L6;
        g(r2);
        return;
    }

    public void c(d r3) {
        monitor-enter(this);
        TreeSet r0 = new TreeSet(this.a);     // Catch: Throwable -> L13
        if (this.b.c() == false) goto L6;
        f(r3);     // Catch: Throwable -> L13
    L6:
        monitor-exit(this);     // Catch: Throwable -> L13
        Iterator r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L12;
        b(r3, (g) r1.next());
        if (r3.h() == false) goto L9;
        return;
    L12:
        return;
    L13:
        th = move-exception;
        throw th;
    }

    protected void d(g r1) {
    }

    synchronized void e(HashMap<a, h> r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (i() != 0) goto L6;
        r2.remove(this.b);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public synchronized boolean g(g r2) {
        monitor-enter(this);
        boolean r3 = this.a.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized int i() {
        monitor-enter(this);
        int r0 = this.a.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
