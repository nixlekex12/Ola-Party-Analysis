package com.applovin.impl;

import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class ae {
    private final List a;
    private final IdentityHashMap b;
    private final Map c;
    private final d d;
    private final xd.a e;
    private final y6.a f;
    private final HashMap g;
    private final Set h;
    private tj i;
    private boolean j;
    private yo k;

    private final class a implements xd, y6 {
        private final c a;
        private xd.a b;
        private y6.a c;
        final /* synthetic */ ae d;

        public a(ae r2, c r3) {
            this.d = r2;
            this.b = ae.a(r2);
            this.c = ae.b(r2);
            this.a = r3;
        }

        private boolean f(int r4, wd.a r5) {
            if (r5 == null) goto L7;
            wd.a r6 = ae.a(this.a, r5);
            if (r6 != null) goto L8;
            return false;
        L8:
            int r7 = ae.a(this.a, r4);
            xd.a r0 = this.b;
            if (r0.a == r7) goto L11;
        L12:
            this.b = ae.a(this.d).a(r7, r6, 0);
        L13:
            y6.a r1 = this.c;
            if (r1.a == r7) goto L16;
        L17:
            this.c = ae.b(this.d).a(r7, r6);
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
            this.b.a(r3, r4);
            return;
        }

        @Override // com.applovin.impl.xd
        public void a(int r1, wd.a r2, ic r3, pd r4, IOException r5, boolean r6) {
            if (f(r1, r2) == false) goto L6;
            this.b.a(r3, r4, r5, r6);
            return;
        }

        @Override // com.applovin.impl.xd
        public void a(int r1, wd.a r2, pd r3) {
            if (f(r1, r2) == false) goto L6;
            this.b.a(r3);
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
            this.b.c(r3, r4);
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
            this.b.b(r3, r4);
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

    static final class c implements zd {
        public final sc a;
        public final Object b;
        public final List c;
        public int d;
        public boolean e;

        public c(wd r2, boolean r3) {
            this.a = new sc(r2, r3);
            this.c = new ArrayList();
            this.b = new Object();
        }

        @Override // com.applovin.impl.zd
        public Object a() {
            return this.b;
        }

        public void a(int r1) {
            this.d = r1;
            this.e = false;
            this.c.clear();
        }

        @Override // com.applovin.impl.zd
        public go b() {
            return this.a.i();
        }
    }

    public interface d {
        void a();
    }

    public ae(d r3, r0 r4, Handler r5) {
        this.d = r3;
        this.i = new tj.a(0);
        this.b = new IdentityHashMap();
        this.c = new HashMap();
        this.a = new ArrayList();
        xd.a r6 = new xd.a();
        this.e = r6;
        y6.a r0 = new y6.a();
        this.f = r0;
        this.g = new HashMap();
        this.h = new HashSet();
        if (r4 == null) goto L6;
        r6.a(r5, r4);
        r0.a(r5, r4);
        return;
    }

    static /* synthetic */ int a(c r0, int r1) {
        return b(r0, r1);
    }

    static /* synthetic */ wd.a a(c r0, wd.a r1) {
        return b(r0, r1);
    }

    static /* synthetic */ xd.a a(ae r0) {
        return r0.e;
    }

    private static Object a(c r0, Object r1) {
        return com.applovin.impl.b.a(r0.b, r1);
    }

    private static Object a(Object r0) {
        return com.applovin.impl.b.c(r0);
    }

    private void a(int r3, int r4) {
    L3:
        if (r3 >= this.a.size()) goto L5;
        ((c) this.a.get(r3)).d += r4;
        r3 = r3 + 1;
        goto L3
    }

    private void a(c r2) {
        b r3 = (b) this.g.get(r2);
        if (r3 == null) goto L6;
        r3.a.a(r3.b);
        return;
    }

    public static /* synthetic */ void a(ae r0, wd r1, go r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(wd r1, go r2) {
        this.d.a();
    }

    private static int b(c r0, int r1) {
        return r1 + r0.d;
    }

    private static wd.a b(c r6, wd.a r7) {
        int r0 = 0;
    L4:
        if (r0 >= r6.c.size()) goto L10;
        if (((wd.a) r6.c.get(r0)).d == r7.d) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r7.b(a(r6, r7.a));
    L10:
        return null;
    }

    static /* synthetic */ y6.a b(ae r0) {
        return r0.f;
    }

    private static Object b(Object r0) {
        return com.applovin.impl.b.d(r0);
    }

    private void b() {
        Iterator r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        c r1 = (c) r0.next();
        if (r1.c.isEmpty() == false) goto L4;
        a(r1);
        r0.remove();
        goto L4
    }

    private void b(int r5, int r6) {
        int r7 = r6 - 1;
    L3:
        if (r7 < r5) goto L8;
        c r1 = (c) this.a.remove(r7);
        this.c.remove(r1.b);
        a(r7, -r1.a.i().b());
        r1.e = true;
        if (this.j == false) goto L7;
        c(r1);
    L7:
        r7 = r7 - 1;
        goto L3
    }

    private void b(c r2) {
        this.h.add(r2);
        b r3 = (b) this.g.get(r2);
        if (r3 == null) goto L6;
        r3.a.b(r3.b);
        return;
    }

    private void c(c r4) {
        if (r4.e == true) goto L5;
        return;
    L5:
        if (r4.c.isEmpty() == false) goto L9;
        b r0 = (b) a1.a((b) this.g.remove(r4));
        r0.a.c(r0.b);
        r0.a.a(r0.c);
        r0.a.a(r0.c);
        this.h.remove(r4);
        return;
    }

    private void d(c r6) {
        sc r0 = r6.a;
        wd.b r1 = new gt(this);
        a r2 = new a(this, r6);
        this.g.put(r6, new b(r0, r1, r2));
        r0.a(yp.b(), r2);
        r0.a(yp.b(), r2);
        r0.a(r1, this.k);
    }

    public go a() {
        if (this.a.isEmpty() == true) goto L5;
        int r0 = 0;
        int r1 = 0;
    L8:
        if (r0 >= this.a.size()) goto L11;
        c r2 = (c) this.a.get(r0);
        r2.d = r1;
        r1 = r1 + r2.a.i().b();
        r0 = r0 + 1;
        goto L8
    L11:
        return new ph(this.a, this.i);
    L5:
        return go.a;
    }

    public go a(int r2, int r3, tj r4) {
        if (r2 < 0) goto L7;
        if (r2 > r3) goto L7;
        if (r3 > c()) goto L7;
        boolean r0 = true;
    L8:
        a1.a(r0);
        this.i = r4;
        b(r2, r3);
        return a();
    L7:
        r0 = false;
        goto L8
    }

    public go a(int r4, List r5, tj r6) {
        if (r5.isEmpty() == true) goto L19;
        this.i = r6;
        int r7 = r4;
    L6:
        if (r7 >= (r5.size() + r4)) goto L19;
        c r0 = (c) r5.get(r7 - r4);
        if (r7 <= 0) goto L10;
        c r1 = (c) this.a.get(r7 - 1);
        int r2 = r1.d + r1.a.i().b();
    L11:
        r0.a(r2);
        a(r7, r0.a.i().b());
        this.a.add(r7, r0);
        this.c.put(r0.b, r0);
        if (this.j == false) goto L17;
        d(r0);
        if (this.b.isEmpty() == false) goto L16;
        this.h.add(r0);
        goto L17
    L16:
        a(r0);
    L17:
        r7 = r7 + 1;
        goto L6
    L10:
        r2 = 0;
    L19:
        return a();
    }

    public go a(tj r3) {
        int r0 = c();
        if (r3.a() == r0) goto L5;
        r3 = r3.d().b(0, r0);
    L5:
        this.i = r3;
        return a();
    }

    public go a(List r3, tj r4) {
        b(0, this.a.size());
        return a(this.a.size(), r3, r4);
    }

    public rd a(wd.a r3, n0 r4, long r5) {
        Object r0 = b(r3.a);
        wd.a r6 = r3.b(a(r3.a));
        c r1 = (c) a1.a((c) this.c.get(r0));
        b(r1);
        r1.c.add(r6);
        rc r7 = r1.a.b(r6, r4, r5);
        this.b.put(r7, r1);
        b();
        return r7;
    }

    public void a(rd r3) {
        c r0 = (c) a1.a((c) this.b.remove(r3));
        r0.a.a(r3);
        r0.c.remove(((rc) r3).a);
        if (this.b.isEmpty() == true) goto L5;
        b();
    L5:
        c(r0);
    }

    public void a(yo r4) {
        a1.b(!this.j);
        this.k = r4;
        int r5 = 0;
    L4:
        if (r5 >= this.a.size()) goto L6;
        c r0 = (c) this.a.get(r5);
        d(r0);
        this.h.add(r0);
        r5 = r5 + 1;
        goto L4
    L6:
        this.j = true;
    }

    public int c() {
        return this.a.size();
    }

    public boolean d() {
        return this.j;
    }

    public void e() {
        Iterator r0 = this.g.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        b r1 = (b) r0.next();
        r1.a.c(r1.b);     // Catch: RuntimeException -> L8
    L10:
        r1.a.a(r1.c);
        r1.a.a(r1.c);
    L8:
        e = move-exception;
        kc.a("MediaSourceList", "Failed to release child source.", e);
        goto L10
    L11:
        this.g.clear();
        this.h.clear();
        this.j = false;
    }
}
