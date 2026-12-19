package com.applovin.impl;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class cc {
    private final j3 a;
    private final ha b;
    private final b c;
    private final CopyOnWriteArraySet d;
    private final ArrayDeque e;
    private final ArrayDeque f;
    private boolean g;

    public interface a {
        void a(Object r1);
    }

    public interface b {
        void a(Object r1, z8 r2);
    }

    private static final class c {
        public final Object a;
        private z8.b b;
        private boolean c;
        private boolean d;

        public c(Object r1) {
            this.a = r1;
            this.b = new z8.b();
        }

        public void a(int r2, a r3) {
            if (this.d == false) goto L5;
            return;
        L5:
            if (r2 == (-1)) goto L7;
            this.b.a(r2);
        L7:
            this.c = true;
            r3.a(this.a);
        }

        public void a(b r3) {
            if (this.d == false) goto L5;
            return;
        L5:
            if (this.c == false) goto L9;
            z8 r0 = this.b.a();
            this.b = new z8.b();
            this.c = false;
            r3.a(this.a, r0);
            return;
        }

        public void b(b r3) {
            this.d = true;
            if (this.c == false) goto L6;
            r3.a(this.a, this.b.a());
            return;
        }

        public boolean equals(Object r3) {
            if (this != r3) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if (c.class == r3.getClass()) goto L10;
            return false;
        L10:
            return this.a.equals(((c) r3).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public cc(Looper r2, j3 r3, b r4) {
        this(new CopyOnWriteArraySet(), r2, r3, r4);
    }

    private cc(CopyOnWriteArraySet r1, Looper r2, j3 r3, b r4) {
        this.a = r3;
        this.d = r1;
        this.c = r4;
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.b = r3.a(r2, new yv(this));
    }

    private static /* synthetic */ void a(CopyOnWriteArraySet r1, int r2, a r3) {
        Iterator r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((c) r4.next()).a(r2, r3);
        goto L4
    }

    private boolean a(Message r3) {
        Iterator r4 = this.d.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        ((c) r4.next()).a(this.c);
        if (this.b.a(0) == false) goto L4;
        return true;
    L7:
        return true;
    }

    public static /* synthetic */ void b(CopyOnWriteArraySet r0, int r1, a r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ boolean c(cc r0, Message r1) {
        return r0.a(r1);
    }

    public cc a(Looper r4, b r5) {
        return new cc(this.d, r4, this.a, r5);
    }

    public void a() {
        if (this.f.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.b.a(0) == true) goto L8;
        ha r0 = this.b;
        r0.a(r0.d(0));
    L8:
        boolean r1 = !this.e.isEmpty();
        this.e.addAll(this.f);
        this.f.clear();
        if (r1 == false) goto L12;
        return;
    L12:
        if (this.e.isEmpty() == true) goto L14;
        ((Runnable) this.e.peekFirst()).run();
        this.e.removeFirst();
        goto L12
    }

    public void a(final int r4, final a r5) {
        final CopyOnWriteArraySet r0 = new CopyOnWriteArraySet(this.d);
        this.f.add(new xv(r0, r4, r5));
    }

    public void a(Object r3) {
        if (this.g == false) goto L5;
        return;
    L5:
        a1.a(r3);
        this.d.add(new c(r3));
    }

    public void b() {
        Iterator r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((c) r0.next()).b(this.c);
        goto L4
    L6:
        this.d.clear();
        this.g = true;
    }

    public void b(int r1, a r2) {
        a(r1, r2);
        a();
    }

    public void b(Object r4) {
        Iterator r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        c r1 = (c) r0.next();
        if (r1.a.equals(r4) == false) goto L4;
        r1.b(this.c);
        this.d.remove(r1);
        goto L4
    }
}
