package org.msgpack.value.impl;

import java.util.Arrays;
import org.msgpack.value.ValueType;
import org.msgpack.value.n;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class h extends b implements org.msgpack.value.i {
    private final byte a;
    private final byte[] b;

    public h(byte r1, byte[] r2) {
        this.a = r1;
        this.b = r2;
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
    public org.msgpack.value.i E() {
        return this;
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
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof u) == true) goto L8;
        return false;
    L8:
        u r6 = (u) r5;
        if (r6.x() == true) goto L11;
        return false;
    L11:
        org.msgpack.value.d r7 = r6.k();
        if (this.a == r7.getType()) goto L14;
    L16:
        return false;
    L14:
        if (Arrays.equals(this.b, r7.getData()) == false) goto L16;
        return true;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ boolean g() {
        return super.g();
    }

    @Override // org.msgpack.value.d
    public byte[] getData() {
        return this.b;
    }

    @Override // org.msgpack.value.d
    public byte getType() {
        return this.a;
    }

    public int hashCode() {
        int r0 = this.a + 31;
        byte[] r1 = this.b;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        int r4 = r0 * 31;
        r0 = r4 + r1[r3];
        r3 = r3 + 1;
        goto L3
    L5:
        return r0;
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.EXTENSION;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.d k() {
        return E();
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
        StringBuilder r0 = new StringBuilder();
        r0.append('[');
        r0.append(Byte.toString(this.a));
        r0.append(",\"");
        byte[] r1 = this.b;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.append(Integer.toString(r1[r3], 16));
        r3 = r3 + 1;
        goto L3
    L5:
        r0.append("\"]");
        return r0.toString();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append('(');
        r0.append(Byte.toString(this.a));
        r0.append(",0x");
        byte[] r1 = this.b;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.append(Integer.toString(r1[r3], 16));
        r3 = r3 + 1;
        goto L3
    L5:
        r0.append(")");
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
