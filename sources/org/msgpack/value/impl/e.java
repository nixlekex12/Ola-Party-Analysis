package org.msgpack.value.impl;

import java.util.Arrays;
import org.msgpack.value.ValueType;
import org.msgpack.value.u;

/* JADX INFO: loaded from: classes12.dex */
public class e extends a implements org.msgpack.value.g {
    public e(byte[] r1) {
        super(r1);
    }

    @Override // org.msgpack.value.impl.a, org.msgpack.value.impl.b
    public org.msgpack.value.g C() {
        return this;
    }

    @Override // org.msgpack.value.u
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof u) == true) goto L8;
        return false;
    L8:
        u r4 = (u) r3;
        if (r4.a() == true) goto L12;
        return false;
    L12:
        if ((r4 instanceof e) == false) goto L16;
        return Arrays.equals(this.a, ((e) r4).a);
    L16:
        return Arrays.equals(this.a, r4.l().asByteArray());
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // org.msgpack.value.u
    public ValueType i() {
        return ValueType.BINARY;
    }

    @Override // org.msgpack.value.impl.b, org.msgpack.value.u
    public /* bridge */ /* synthetic */ org.msgpack.value.b l() {
        return C();
    }
}
