package com.applovin.impl;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
abstract class y2 implements ll {
    private final ArrayDeque a;
    private final ArrayDeque b;
    private final PriorityQueue c;
    private b d;
    private long e;
    private long f;

    static /* synthetic */ class a {
    }

    private static final class b extends ol implements Comparable {
        private long k;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ long a(b r0, long r1) {
            r0.k = r1;
            return r1;
        }

        public int a(b r9) {
            if (e() != r9.e()) goto L5;
            long r0 = this.f - r9.f;
            if (r0 != 0) goto L16;
            r0 = this.k - r9.k;
            if (r0 != 0) goto L16;
            return 0;
        L16:
            if (r0 > 0) goto L21;
            return -1;
        L21:
            return 1;
        L5:
            if (e() == true) goto L20;
            return -1;
        L20:
            return 1;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((b) r1);
        }
    }

    private static final class c extends pl {
        private wg.a g;

        public c(wg.a r1) {
            this.g = r1;
        }

        @Override // com.applovin.impl.wg
        public final void g() {
            this.g.a(this);
        }
    }

    public y2() {
        this.a = new ArrayDeque();
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= 10) goto L6;
        this.a.add(new b(null));
        r1 = r1 + 1;
        goto L4
    L6:
        this.b = new ArrayDeque();
    L8:
        if (r0 >= 2) goto L10;
        this.b.add(new c(new pa0(this)));
        r0 = r0 + 1;
        goto L8
    L10:
        this.c = new PriorityQueue();
    }

    private void a(b r2) {
        r2.b();
        this.a.add(r2);
    }

    @Override // com.applovin.impl.k5
    public void a() {
    }

    @Override // com.applovin.impl.ll
    public void a(long r1) {
        this.e = r1;
    }

    protected abstract void a(ol r1);

    protected void a(pl r2) {
        r2.b();
        this.b.add(r2);
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ void a(Object r1) {
        b((ol) r1);
    }

    @Override // com.applovin.impl.k5
    public void b() {
        this.f = 0;
        this.e = 0;
    L4:
        if (this.c.isEmpty() == true) goto L6;
        a((b) yp.a((b) this.c.poll()));
        goto L4
    L6:
        b r0 = this.d;
        if (r0 == null) goto L11;
        a(r0);
        this.d = null;
        return;
    }

    public void b(ol r5) {
        if (r5 != this.d) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        b r6 = (b) r5;
        if (r6.d() == false) goto L9;
        a(r6);
    L10:
        this.d = null;
        return;
    L9:
        long r1 = this.f;
        this.f = 1 + r1;
        b.a(r6, r1);
        this.c.add(r6);
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object c() {
        return g();
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object d() {
        return f();
    }

    protected abstract kl e();

    public ol f() {
        if (this.d != null) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        if (this.a.isEmpty() == false) goto L10;
        return null;
    L10:
        b r1 = (b) this.a.pollFirst();
        this.d = r1;
        return r1;
    L5:
        r0 = false;
        goto L6
    }

    public pl g() {
        if (this.b.isEmpty() == false) goto L6;
        return null;
    L6:
        if (this.c.isEmpty() == true) goto L18;
        if (((b) yp.a((b) this.c.peek())).f > this.e) goto L18;
        b r0 = (b) yp.a((b) this.c.poll());
        if (r0.e() == true) goto L11;
        a(r0);
        if (j() == true) goto L16;
        a(r0);
        goto L6
    L16:
        kl r6 = e();
        pl r1 = (pl) yp.a((pl) this.b.pollFirst());
        r1.a(r0.f, r6, Long.MAX_VALUE);
    L12:
        a(r0);
        return r1;
    L11:
        r1 = (pl) yp.a((pl) this.b.pollFirst());
        r1.b(4);
    L18:
        return null;
    }

    protected final pl h() {
        return (pl) this.b.pollFirst();
    }

    protected final long i() {
        return this.e;
    }

    protected abstract boolean j();
}
