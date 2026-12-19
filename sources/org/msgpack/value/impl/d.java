package org.msgpack.value.impl;

import java.math.BigInteger;
import org.msgpack.core.MessageIntegerOverflowException;
import org.msgpack.value.ValueType;
import org.msgpack.value.n;
import org.msgpack.value.p;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class d extends b implements org.msgpack.value.k {
    private static final BigInteger b = null;
    private static final BigInteger c = null;
    private static final BigInteger d = null;
    private static final BigInteger f = null;
    private static final BigInteger g = null;
    private static final BigInteger h = null;
    private static final BigInteger i = null;
    private static final BigInteger j = null;
    private final BigInteger a;

    static {
        b = BigInteger.valueOf(-128);
        c = BigInteger.valueOf(127);
        d = BigInteger.valueOf(-32768);
        f = BigInteger.valueOf(32767);
        g = BigInteger.valueOf(-2147483648L);
        h = BigInteger.valueOf(2147483647L);
        i = BigInteger.valueOf(Long.MIN_VALUE);
        j = BigInteger.valueOf(Long.MAX_VALUE);
    }

    public d(BigInteger r1) {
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
        if (this.a.compareTo(g) >= 0) goto L5;
    L7:
        return false;
    L5:
        if (this.a.compareTo(h) > 0) goto L7;
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // org.msgpack.value.p
    public boolean c() {
        if (this.a.compareTo(i) >= 0) goto L5;
    L7:
        return false;
    L5:
        if (this.a.compareTo(j) > 0) goto L7;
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
    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof u) == true) goto L8;
        return false;
    L8:
        u r4 = (u) r3;
        if (r4.y() == true) goto L11;
        return false;
    L11:
        p r5 = r4.d();
        return this.a.equals(r5.v());
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    public int hashCode() {
        if (g.compareTo(this.a) > 0) goto L10;
        if (this.a.compareTo(h) > 0) goto L10;
        long r0 = this.a.longValue();
    L8:
        return (int) r0;
    L10:
        if (i.compareTo(this.a) > 0) goto L15;
        if (this.a.compareTo(j) > 0) goto L15;
        long r1 = this.a.longValue();
        r0 = r1 ^ (r1 >>> 32);
    L15:
        return this.a.hashCode();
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
        return this.a.longValue();
    }

    @Override // org.msgpack.value.u
    public String toJson() {
        return this.a.toString();
    }

    public String toString() {
        return toJson();
    }

    @Override // org.msgpack.value.p
    public int u() {
        if (J() == false) goto L7;
        return this.a.intValue();
    L7:
        throw new MessageIntegerOverflowException(this.a);
    }

    @Override // org.msgpack.value.r
    public BigInteger v() {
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
