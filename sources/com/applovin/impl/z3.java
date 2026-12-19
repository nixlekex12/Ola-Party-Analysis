package com.applovin.impl;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class z3 extends b2 {
    private final HashMap g;
    private Handler h;
    private yo i;

    private final class a implements xd, y6 {
        private final Object a;
        private xd.a b;
        private y6.a c;
        final /* synthetic */ z3 d;

        public a(z3 r3, Object r4) {
            this.d = r3;
            this.b = r3.b(null);
            this.c = r3.a(null);
            this.a = r4;
        }

        private pd a(pd r15) {
            long r10 = this.d.a(this.a, r15.f);
            long r12 = this.d.a(this.a, r15.g);
            if (r10 != r15.f) goto L8;
            if (r12 != r15.g) goto L8;
            return r15;
        L8:
            return new pd(r15.a, r15.b, r15.c, r15.d, r15.e, r10, r12);
        }

        private boolean f(int r4, wd.a r5) {
            if (r5 == null) goto L7;
            wd.a r6 = this.d.a(this.a, r5);
            if (r6 != null) goto L8;
            return false;
        L8:
            int r7 = this.d.a(this.a, r4);
            xd.a r0 = this.b;
            if (r0.a == r7) goto L11;
        L12:
            this.b = this.d.a(r7, r6, 0);
        L13:
            y6.a r1 = this.c;
            if (r1.a == r7) goto L16;
        L17:
            this.c = this.d.a(r7, r6);
            return true;
        L16:
            if (yp.a(r1.b, r6) == false) goto L17;
            return true;
        L11:
            if (yp.a(r0.b, r6) == true) goto L13;
        L7:
            r6 = null;
            goto L8
        }

        @Override // com.applovin.impl.y6
        public void a(int r1, wd.a r2) {
            if (f(r1, r2) == false) goto L6;
            this.c.b();
            return;
        }

        @Override // com.applovin.impl.y6
        public void a(int r1, wd.a r2, int r3) {
            if (f(r1, r2) == false) goto L6;
            this.c.a(r3);
            return;
        }

        @Override // com.applovin.impl.xd
        public void a(int r1, wd.a r2, ic r3, pd r4) {
            if (f(r1, r2) == false) goto L6;
            this.b.a(r3, a(r4));
            return;
        }

        @Override // com.applovin.impl.xd
        public void a(int r1, wd.a r2, ic r3, pd r4, IOException r5, boolean r6) {
            if (f(r1, r2) == false) goto L6;
            this.b.a(r3, a(r4), r5, r6);
            return;
        }

        @Override // com.applovin.impl.xd
        public void a(int r1, wd.a r2, pd r3) {
            if (f(r1, r2) == false) goto L6;
            this.b.a(a(r3));
            return;
        }

        @Override // com.applovin.impl.y6
        public void a(int r1, wd.a r2, Exception r3) {
            if (f(r1, r2) == false) goto L6;
            this.c.a(r3);
            return;
        }

        @Override // com.applovin.impl.y6
        public void b(int r1, wd.a r2) {
            if (f(r1, r2) == false) goto L6;
            this.c.d();
            return;
        }

        @Override // com.applovin.impl.xd
        public void b(int r1, wd.a r2, ic r3, pd r4) {
            if (f(r1, r2) == false) goto L6;
            this.b.c(r3, a(r4));
            return;
        }

        @Override // com.applovin.impl.y6
        public void c(int r1, wd.a r2) {
            if (f(r1, r2) == false) goto L6;
            this.c.c();
            return;
        }

        @Override // com.applovin.impl.xd
        public void c(int r1, wd.a r2, ic r3, pd r4) {
            if (f(r1, r2) == false) goto L6;
            this.b.b(r3, a(r4));
            return;
        }

        @Override // com.applovin.impl.y6
        public void d(int r1, wd.a r2) {
            if (f(r1, r2) == false) goto L6;
            this.c.a();
            return;
        }

        @Override // com.applovin.impl.y6
        public /* synthetic */ void e(int r1, wd.a r2) {
            ra0.a(this, r1, r2);
        }
    }

    private static final class b {
        public final wd a;
        public final wd.b b;
        public final a c;

        public b(wd r1, wd.b r2, a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    protected z3() {
        this.g = new HashMap();
    }

    private /* synthetic */ void a(Object r1, wd r2, go r3) {
        b(r1, r2, r3);
    }

    public static /* synthetic */ void i(z3 r0, Object r1, wd r2, go r3) {
        r0.a(r1, r2, r3);
    }

    protected int a(Object r1, int r2) {
        return r2;
    }

    protected long a(Object r1, long r2) {
        return r2;
    }

    protected abstract wd.a a(Object r1, wd.a r2);

    @Override // com.applovin.impl.b2
    protected void a(yo r1) {
        this.i = r1;
        this.h = yp.a();
    }

    protected final void a(final Object r5, wd r6) {
        a1.a(!this.g.containsKey(r5));
        wd.b r0 = new hb0(this, r5);
        a r1 = new a(this, r5);
        this.g.put(r5, new b(r6, r0, r1));
        r6.a((Handler) a1.a(this.h), r1);
        r6.a((Handler) a1.a(this.h), r1);
        r6.a(r0, this.i);
        if (g() == true) goto L6;
        r6.a(r0);
        return;
    }

    protected abstract void b(Object r1, wd r2, go r3);

    @Override // com.applovin.impl.b2
    protected void e() {
        Iterator r0 = this.g.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        b r1 = (b) r0.next();
        r1.a.a(r1.b);
        goto L4
    }

    @Override // com.applovin.impl.b2
    protected void f() {
        Iterator r0 = this.g.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        b r1 = (b) r0.next();
        r1.a.b(r1.b);
        goto L4
    }

    @Override // com.applovin.impl.b2
    protected void h() {
        Iterator r0 = this.g.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        b r1 = (b) r0.next();
        r1.a.c(r1.b);
        r1.a.a(r1.c);
        r1.a.a(r1.c);
        goto L4
    L6:
        this.g.clear();
    }
}
