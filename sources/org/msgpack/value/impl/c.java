package org.msgpack.value.impl;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.msgpack.value.ValueType;
import org.msgpack.value.n;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class c extends b implements org.msgpack.value.f {
    private static final c b = null;
    private final u[] a;

    private static class a implements Iterator<u> {
        private final u[] a;
        private int b;

        public a(u[] r1) {
            this.a = r1;
        }

        public u a() {
            int r0 = this.b;
            u[] r1 = this.a;
            if (r0 >= r1.length) goto L7;
            this.b = r0 + 1;
            return r1[r0];
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == this.a.length) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ u next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        b = new c(new u[0]);
    }

    public c(u[] r1) {
        this.a = r1;
    }

    private static void J(StringBuilder r1, u r2) {
        if (r2.r() == false) goto L5;
        String r3 = r2.toJson();
    L6:
        r1.append(r3);
        return;
    L5:
        r3 = r2.toString();
        goto L6
    }

    public static org.msgpack.value.f K() {
        return b;
    }

    @Override // org.msgpack.value.impl.b
    public org.msgpack.value.f B() {
        return this;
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
    public /* bridge */ /* synthetic */ org.msgpack.value.l H() {
        return super.H();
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
    public /* bridge */ /* synthetic */ boolean e() {
        return super.e();
    }

    @Override // org.msgpack.value.u
    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof u) == true) goto L8;
        return false;
    L8:
        u r7 = (u) r6;
        if ((r7 instanceof c) == false) goto L13;
        return Arrays.equals(this.a, ((c) r7).a);
    L13:
        if (r7.m() == true) goto L15;
        return false;
    L15:
        org.msgpack.value.a r8 = r7.q();
        if (size() == r8.size()) goto L18;
        return false;
    L18:
        Iterator<u> r9 = r8.iterator();
        int r1 = 0;
    L20:
        if (r1 >= this.a.length) goto L28;
        if (r9.hasNext() == false) goto L27;
        if (this.a[r1].equals(r9.next()) == false) goto L27;
        r1 = r1 + 1;
    L27:
        return false;
    L28:
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    public int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L3:
        u[] r2 = this.a;
        if (r1 >= r2.length) goto L6;
        r0 = (r0 * 31) + r2[r1].hashCode();
        r1 = r1 + 1;
        goto L3
    L6:
        return r0;
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.ARRAY;
    }

    @Override // org.msgpack.value.a, java.lang.Iterable
    public Iterator<u> iterator() {
        return new a(this.a);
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
    public /* bridge */ /* synthetic */ org.msgpack.value.a q() {
        return B();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean r() {
        return super.r();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean s() {
        return super.s();
    }

    @Override // org.msgpack.value.a
    public int size() {
        return this.a.length;
    }

    @Override // org.msgpack.value.u
    public String toJson() {
        if (this.a.length != 0) goto L6;
        return "[]";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        r0.append(this.a[0].toJson());
        int r1 = 1;
    L8:
        if (r1 >= this.a.length) goto L10;
        r0.append(",");
        r0.append(this.a[r1].toJson());
        r1 = r1 + 1;
        goto L8
    L10:
        r0.append("]");
        return r0.toString();
    }

    public String toString() {
        if (this.a.length != 0) goto L6;
        return "[]";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        J(r0, this.a[0]);
        int r1 = 1;
    L8:
        if (r1 >= this.a.length) goto L10;
        r0.append(",");
        J(r0, this.a[r1]);
        r1 = r1 + 1;
        goto L8
    L10:
        r0.append("]");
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
