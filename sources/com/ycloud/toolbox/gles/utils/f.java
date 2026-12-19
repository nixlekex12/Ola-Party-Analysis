package com.ycloud.toolbox.gles.utils;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    private ConcurrentLinkedQueue<a> a;

    public class a {
        public e a;
        public AtomicInteger b;
        final /* synthetic */ f c;

        a(f r2) {
            this.c = r2;
            this.b = new AtomicInteger(0);
            this.a = null;
        }
    }

    public f() {
        this.a = new ConcurrentLinkedQueue();
    }

    public a a(int r5, int r6) {
        a r0 = null;
        Iterator<a> r1 = this.a.iterator();     // Catch: NoSuchElementException -> L13
    L5:
        if (r1.hasNext() == false) goto L15;
        a r2 = r1.next();     // Catch: NoSuchElementException -> L13
        if (r2.a.h() != r5) goto L5;
        if (r2.a.f() != r6) goto L5;
        if (r2.b.get() != 0) goto L5;
        r0 = r2;
    L15:
        if (r0 != null) goto L17;
        r0 = new a(this);
        r0.a = new e(r5, r6);
        this.a.add(r0);
        com.ycloud.toolbox.log.c.j(this, "add more framebuffer");
    L17:
        r0.b.incrementAndGet();
        return r0;
    L13:
        e = move-exception;
        com.ycloud.toolbox.log.c.j(this, "fail allocate a sample buffer, no buffer in pool, e=" + e.toString());
        goto L15
    }

    public void b() {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a.d();
        goto L4
    L6:
        this.a.clear();
    }

    public void c(a r1) {
        if (r1 == null) goto L5;
        r1.b.decrementAndGet();
        return;
    }
}
