package org.msgpack.value.impl;

import java.math.BigInteger;
import org.msgpack.core.MessageIntegerOverflowException;
import org.msgpack.value.ValueType;
import org.msgpack.value.n;
import org.msgpack.value.p;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class i extends b implements org.msgpack.value.k {
    private final long a;

    public i(long r1) {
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
    public org.msgpack.value.k G() {
        return this;
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ org.msgpack.value.l H() {
        return super.H();
    }

    @Override // org.msgpack.value.impl.b
    public /* bridge */ /* synthetic */ n I() {
        return super.I();
    }

    public boolean J() {
        long r0 = this.a;
        if ((-2147483648L) <= r0) goto L5;
    L7:
        return false;
    L5:
        if (r0 > 2147483647L) goto L7;
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // org.msgpack.value.p
    public boolean c() {
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ p d() {
        return G();
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean e() {
        return super.e();
    }

    @Override // org.msgpack.value.u
    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof u) == true) goto L8;
        return false;
    L8:
        u r9 = (u) r8;
        if (r9.y() == true) goto L11;
        return false;
    L11:
        p r10 = r9.d();
        if (r10.c() == true) goto L15;
        return false;
    L15:
        if (this.a == r10.t()) goto L19;
        return false;
    L19:
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    public int hashCode() {
        long r0 = this.a;
        if ((-2147483648L) > r0) goto L9;
        if (r0 > 2147483647L) goto L9;
        return (int) r0;
    L9:
        return (int) (r0 ^ (r0 >>> 32));
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.INTEGER;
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

    @Override // org.msgpack.value.r
    public long t() {
        return this.a;
    }

    @Override // org.msgpack.value.u
    public String toJson() {
        return Long.toString(this.a);
    }

    public String toString() {
        return toJson();
    }

    @Override // org.msgpack.value.p
    public int u() {
        if (J() == false) goto L7;
        return (int) this.a;
    L7:
        throw new MessageIntegerOverflowException(this.a);
    }

    @Override // org.msgpack.value.r
    public BigInteger v() {
        return BigInteger.valueOf(this.a);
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
