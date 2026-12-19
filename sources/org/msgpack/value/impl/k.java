package org.msgpack.value.impl;

import org.msgpack.value.ValueType;
import org.msgpack.value.m;
import org.msgpack.value.n;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class k extends b implements m {
    private static m a;

    static {
        a = new k();
    }

    private k() {
    }

    public static m J() {
        return a;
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
    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof u) == true) goto L10;
        return false;
    L10:
        return ((u) r2).s();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    public int hashCode() {
        return 0;
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.NIL;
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
        return "null";
    }

    public String toString() {
        return toJson();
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
