package com.applovin.impl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class db extends a2 implements Serializable {
    final transient cb d;
    final transient int f;

    class a extends qp {
        Iterator a;
        Iterator b;
        final /* synthetic */ db c;

        a(db r1) {
            this.c = r1;
            this.a = r1.d.i().iterator();
            this.b = sb.a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b.hasNext() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.a.hasNext() == true) goto L8;
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.b.hasNext() == true) goto L6;
            this.b = ((ya) this.a.next()).iterator();
        L6:
            return this.b.next();
        }
    }

    public static class b {
        Map a;
        Comparator b;
        Comparator c;

        public b() {
            this.a = jh.a();
        }

        public b a(Object r3, Iterable r4) {
            if (r3 == null) goto L19;
            Collection r0 = (Collection) this.a.get(r3);
            Iterator r5 = r4.iterator();
            if (r0 == null) goto L10;
        L6:
            if (r5.hasNext() == false) goto L8;
            Object r1 = r5.next();
            n3.a(r3, r1);
            r0.add(r1);
            goto L6
        L8:
            return this;
        L10:
            if (r5.hasNext() == true) goto L12;
            return this;
        L12:
            Collection r2 = b();
        L14:
            if (r5.hasNext() == false) goto L16;
            Object r6 = r5.next();
            n3.a(r3, r6);
            r2.add(r6);
            goto L14
        L16:
            this.a.put(r3, r2);
            return this;
        L19:
            throw new NullPointerException("null key in entry: null=" + rb.d(r4));
        }

        public b a(Object r1, Object... r2) {
            return a(r1, Arrays.asList(r2));
        }

        public db a() {
            Collection r0 = this.a.entrySet();
            Comparator r1 = this.b;
            if (r1 == null) goto L6;
            r0 = tg.a(r1).b().a(r0);
        L6:
            return bb.a(r0, this.c);
        }

        Collection b() {
            return new ArrayList();
        }
    }

    private static final class c extends ya {
        private final transient db b;

        c(db r1) {
            this.b = r1;
        }

        @Override // com.applovin.impl.ya
        int a(Object[] r3, int r4) {
            qp r0 = this.b.d.i().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            r4 = ((ya) r0.next()).a(r3, r4);
            goto L4
        L6:
            return r4;
        }

        @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r2) {
            return this.b.a(r2);
        }

        @Override // com.applovin.impl.ya, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public qp iterator() {
            return this.b.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.b.size();
        }
    }

    db(cb r1, int r2) {
        this.d = r1;
        this.f = r2;
    }

    @Override // com.applovin.impl.h, com.applovin.impl.pf
    public /* bridge */ /* synthetic */ Map a() {
        return g();
    }

    @Override // com.applovin.impl.h
    public boolean a(Object r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (super.a(r1) == false) goto L6;
        return true;
    }

    @Override // com.applovin.impl.h
    Map b() {
        throw new AssertionError("should never be called");
    }

    @Override // com.applovin.impl.h
    Set c() {
        throw new AssertionError("unreachable");
    }

    @Override // com.applovin.impl.pf
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.h
    /* bridge */ /* synthetic */ Collection d() {
        return h();
    }

    @Override // com.applovin.impl.h
    public /* bridge */ /* synthetic */ boolean equals(Object r1) {
        return super.equals(r1);
    }

    @Override // com.applovin.impl.h
    /* bridge */ /* synthetic */ Iterator f() {
        return i();
    }

    public cb g() {
        return this.d;
    }

    ya h() {
        return new c(this);
    }

    @Override // com.applovin.impl.h
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    qp i() {
        return new a(this);
    }

    public ya j() {
        return (ya) super.values();
    }

    @Override // com.applovin.impl.pf
    public boolean put(Object r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.pf
    public int size() {
        return this.f;
    }

    @Override // com.applovin.impl.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.applovin.impl.h, com.applovin.impl.pf
    public /* bridge */ /* synthetic */ Collection values() {
        return j();
    }
}
