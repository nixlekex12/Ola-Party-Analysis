package org.msgpack.value.impl;

import org.msgpack.core.MessageTypeCastException;
import org.msgpack.value.n;
import org.msgpack.value.o;
import org.msgpack.value.p;
import org.msgpack.value.q;
import org.msgpack.value.t;

/* JADX INFO: loaded from: classes12.dex */
abstract class b implements o {
    b() {
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.e A() {
        return F();
    }

    public org.msgpack.value.f B() {
        throw new MessageTypeCastException();
    }

    public org.msgpack.value.g C() {
        throw new MessageTypeCastException();
    }

    public org.msgpack.value.h D() {
        throw new MessageTypeCastException();
    }

    public org.msgpack.value.i E() {
        throw new MessageTypeCastException();
    }

    public org.msgpack.value.j F() {
        throw new MessageTypeCastException();
    }

    public org.msgpack.value.k G() {
        throw new MessageTypeCastException();
    }

    public org.msgpack.value.l H() {
        throw new MessageTypeCastException();
    }

    public n I() {
        throw new MessageTypeCastException();
    }

    @Override // org.msgpack.value.u
    public boolean a() {
        return i().isBinaryType();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ q b() {
        return H();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ p d() {
        return G();
    }

    @Override // org.msgpack.value.u
    public boolean e() {
        return i().isStringType();
    }

    @Override // org.msgpack.value.u
    public boolean g() {
        return i().isFloatType();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.d k() {
        return E();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.b l() {
        return C();
    }

    @Override // org.msgpack.value.u
    public boolean m() {
        return i().isArrayType();
    }

    @Override // org.msgpack.value.u
    public boolean n() {
        return i().isBooleanType();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ t o() {
        return I();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.c p() {
        return D();
    }

    @Override // org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.a q() {
        return B();
    }

    @Override // org.msgpack.value.u
    public boolean r() {
        return i().isRawType();
    }

    @Override // org.msgpack.value.u
    public boolean s() {
        return i().isNilType();
    }

    @Override // org.msgpack.value.u
    public boolean x() {
        return i().isExtensionType();
    }

    @Override // org.msgpack.value.u
    public boolean y() {
        return i().isIntegerType();
    }

    @Override // org.msgpack.value.u
    public boolean z() {
        return i().isMapType();
    }
}
