package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import com.yy.hiidostatis.inner.util.n;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    private volatile long a;
    private volatile com.yy.hiidostatis.defs.interf.d b;
    private volatile Context c;
    private volatile com.yy.hiidostatis.api.f d;
    private volatile ConcurrentLinkedQueue<a> e;
    private volatile StringBuffer f;

    private static class a {
        private String a;
        private long b;

        public a(String r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        public String a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }
    }

    public j(com.yy.hiidostatis.defs.interf.d r3, Context r4, com.yy.hiidostatis.api.f r5) {
        this.e = new ConcurrentLinkedQueue();
        this.f = new StringBuffer(512);
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    private void c(boolean r14) {
        String r0 = this.f.toString();
        this.f.setLength(0);
        long r11 = System.currentTimeMillis() - this.a;
        if (r14 == false) goto L5;
        long r5 = 0;
    L6:
        this.a = r5;
        if (r0.length() != 0) goto L9;
        return;
    L9:
        String r10 = r0.substring(0, r0.length() - 1);
        if (this.d == null) goto L12;
        long r8 = this.d.a();
    L13:
        this.b.f(r8, r10, r11);
        return;
    L12:
        r8 = 0;
        goto L13
    L5:
        r5 = System.currentTimeMillis();
        goto L6
    }

    public void a(String r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L12;
        this.e.add(new a(r5, System.currentTimeMillis()));
        if (this.a != 0) goto L11;
        this.a = System.currentTimeMillis();
        return;
    L11:
        return;
    }

    public boolean b(String r8) {
        Iterator<a> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        a r1 = r0.next();
        if (r1.a().equals(r8) == false) goto L4;
        this.e.remove(r1);
        this.f.append(String.format("%s:%d:%d|", new Object[]{n.o(r1.a(), ":"), Long.valueOf(r1.b()), Long.valueOf(System.currentTimeMillis() - r1.b())}));
    L9:
        if (this.e.isEmpty() == false) goto L11;
    L12:
        c(this.e.isEmpty());
    L14:
        return this.e.isEmpty();
    L11:
        if (this.f.length() <= 3000) goto L14;
        goto L12
    }
}
