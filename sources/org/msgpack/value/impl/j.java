package org.msgpack.value.impl;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.msgpack.value.ValueType;
import org.msgpack.value.n;
import org.msgpack.value.q;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class j extends org.msgpack.value.impl.b implements org.msgpack.value.l {
    private static final j b = null;
    private final u[] a;

    private static class a extends AbstractSet<Map.Entry<u, u>> {
        private final u[] a;

        a(u[] r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<u, u>> iterator() {
            return new b(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.length / 2;
        }
    }

    private static class b implements Iterator<Map.Entry<u, u>> {
        private final u[] a;
        private int b;

        b(u[] r1) {
            this.a = r1;
        }

        public Map.Entry<u, u> a() {
            int r0 = this.b;
            u[] r1 = this.a;
            if (r0 >= r1.length) goto L7;
            AbstractMap.SimpleImmutableEntry r2 = new AbstractMap.SimpleImmutableEntry(r1[r0], r1[r0 + 1]);
            this.b += 2;
            return r2;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b >= this.a.length) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Map.Entry<u, u> next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static class c extends AbstractMap<u, u> {
        private final u[] a;

        public c(u[] r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<u, u>> entrySet() {
            return new a(this.a);
        }
    }

    static {
        b = new j(new u[0]);
    }

    public j(u[] r1) {
        this.a = r1;
    }

    private static void J(StringBuilder r1, u r2) {
        if (r2.r() == false) goto L5;
        r1.append(r2.toJson());
        return;
    L5:
        org.msgpack.value.impl.a.J(r1, r2.toString());
    }

    private static void K(StringBuilder r1, u r2) {
        if (r2.r() == false) goto L5;
        String r3 = r2.toJson();
    L6:
        r1.append(r3);
        return;
    L5:
        r3 = r2.toString();
        goto L6
    }

    public static org.msgpack.value.l L() {
        return b;
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.f B() {
        return super.B();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.g C() {
        return super.C();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.h D() {
        return super.D();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.i E() {
        return super.E();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.j F() {
        return super.F();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.k G() {
        return super.G();
    }

    @Override // org.msgpack.value.impl.b
    public org.msgpack.value.l H() {
        return this;
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ n I() {
        return super.I();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ q b() {
        return H();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean e() {
        return super.e();
    }

    @Override // org.msgpack.value.u
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof u) == true) goto L8;
        return false;
    L8:
        u r4 = (u) r3;
        if (r4.z() == true) goto L11;
        return false;
    L11:
        q r5 = r4.b();
        return f().equals(r5.f());
    }

    @Override // org.msgpack.value.q
    public Map<u, u> f() {
        return new c(this.a);
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    public int hashCode() {
        int r0 = 0;
        int r1 = 0;
    L3:
        u[] r2 = this.a;
        if (r0 >= r2.length) goto L6;
        r1 = r1 + (r2[r0].hashCode() ^ this.a[r0 + 1].hashCode());
        r0 = r0 + 2;
        goto L3
    L6:
        return r1;
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.MAP;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean n() {
        return super.n();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean r() {
        return super.r();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean s() {
        return super.s();
    }

    @Override // org.msgpack.value.u
    public String toJson() {
        if (this.a.length != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("{");
        J(r0, this.a[0]);
        r0.append(":");
        r0.append(this.a[1].toJson());
        int r2 = 2;
    L8:
        if (r2 >= this.a.length) goto L10;
        r0.append(",");
        J(r0, this.a[r2]);
        r0.append(":");
        r0.append(this.a[r2 + 1].toJson());
        r2 = r2 + 2;
        goto L8
    L10:
        r0.append("}");
        return r0.toString();
    }

    public String toString() {
        if (this.a.length != 0) goto L6;
        return "{}";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("{");
        K(r0, this.a[0]);
        r0.append(":");
        K(r0, this.a[1]);
        int r2 = 2;
    L8:
        if (r2 >= this.a.length) goto L10;
        r0.append(",");
        K(r0, this.a[r2]);
        r0.append(":");
        K(r0, this.a[r2 + 1]);
        r2 = r2 + 2;
        goto L8
    L10:
        r0.append("}");
        return r0.toString();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean x() {
        return super.x();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean y() {
        return super.y();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean z() {
        return super.z();
    }
}
