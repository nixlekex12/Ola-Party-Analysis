package org.msgpack.value.impl;

import org.msgpack.value.ValueType;
import org.msgpack.value.n;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class f extends b implements org.msgpack.value.h {
    public static final org.msgpack.value.h b = null;
    public static final org.msgpack.value.h c = null;
    private final boolean a;

    static {
        b = new f(true);
        c = new f(false);
    }

    private f(boolean r1) {
        this.a = r1;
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
    public org.msgpack.value.h D() {
        return this;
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
    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof u) == true) goto L8;
        return false;
    L8:
        u r5 = (u) r4;
        if (r5.n() == true) goto L12;
        return false;
    L12:
        if (this.a == r5.p().w()) goto L16;
        return false;
    L16:
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    public int hashCode() {
        if (this.a == false) goto L6;
        return 1231;
    L6:
        return 1237;
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.BOOLEAN;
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
    public /* bridge */ /* synthetic */ org.msgpack.value.c p() {
        return D();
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
        return Boolean.toString(this.a);
    }

    public String toString() {
        return toJson();
    }

    @Override // org.msgpack.value.c
    public boolean w() {
        return this.a;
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
