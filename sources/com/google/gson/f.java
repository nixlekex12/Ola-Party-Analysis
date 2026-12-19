package com.google.gson;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private com.google.gson.internal.c a;
    private LongSerializationPolicy b;
    private d c;
    private final Map<Type, g<?>> d;
    private final List<s> e;
    private final List<s> f;
    private boolean g;
    private String h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;

    public f() {
        this.a = com.google.gson.internal.c.h;
        this.b = LongSerializationPolicy.DEFAULT;
        this.c = FieldNamingPolicy.IDENTITY;
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = false;
        this.i = 2;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
    }

    private void a(String r4, int r5, int r6, List<s> r7) {
        if (r4 == null) goto L7;
        if ("".equals(r4.trim()) == true) goto L7;
        a r8 = new a(Date.class, r4);
        a r9 = new a(Timestamp.class, r4);
        a r0 = new a(java.sql.Date.class, r4);
    L10:
        r7.add(com.google.gson.internal.bind.n.b(Date.class, r8));
        r7.add(com.google.gson.internal.bind.n.b(Timestamp.class, r9));
        r7.add(com.google.gson.internal.bind.n.b(java.sql.Date.class, r0));
        return;
    L7:
        if (r5 == 2) goto L12;
        if (r6 == 2) goto L13;
        a r10 = new a(Date.class, r5, r6);
        a r1 = new a(Timestamp.class, r5, r6);
        a r2 = new a(java.sql.Date.class, r5, r6);
        r8 = r10;
        r9 = r1;
        r0 = r2;
        goto L10
    L13:
        return;
    }

    public e b() {
        List<s> r1 = new ArrayList((this.e.size() + this.f.size()) + 3);
        r1.addAll(this.e);
        Collections.reverse(r1);
        ArrayList r2 = new ArrayList(this.f);
        Collections.reverse(r2);
        r1.addAll(r2);
        a(this.h, this.i, this.j, r1);
        return new e(this.a, this.c, this.d, this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.b, this.h, this.i, this.j, this.e, this.f, r1);
    }

    public f c() {
        this.m = false;
        return this;
    }

    public f d(int... r2) {
        this.a = this.a.o(r2);
        return this;
    }

    public f e(Type r4, Object r5) {
        boolean r0 = r5 instanceof q;
        if (r0 == false) goto L5;
    L12:
        boolean r1 = true;
    L13:
        com.google.gson.internal.a.a(r1);
        if ((r5 instanceof g) == false) goto L16;
        this.d.put(r4, (g) r5);
    L16:
        if (r0 == false) goto L18;
    L19:
        com.google.gson.reflect.a<?> r2 = com.google.gson.reflect.a.get(r4);
        this.e.add(com.google.gson.internal.bind.l.b(r2, r5));
    L21:
        if ((r5 instanceof r) == false) goto L23;
        this.e.add(com.google.gson.internal.bind.n.a(com.google.gson.reflect.a.get(r4), (r) r5));
    L23:
        return this;
    L18:
        if ((r5 instanceof j) == false) goto L21;
    L5:
        if ((r5 instanceof j) == true) goto L12;
        if ((r5 instanceof g) == true) goto L12;
        if ((r5 instanceof r) == true) goto L12;
        r1 = false;
        goto L13
    }

    public f f(s r2) {
        this.e.add(r2);
        return this;
    }

    public f g() {
        this.l = true;
        return this;
    }

    public f h(b... r6) {
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        b r2 = r6[r1];
        this.a = this.a.n(r2, true, true);
        r1 = r1 + 1;
        goto L3
    L5:
        return this;
    }

    public f i(FieldNamingPolicy r1) {
        this.c = r1;
        return this;
    }

    public f j() {
        this.n = true;
        return this;
    }
}
