package org.msgpack.core;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    private final byte a;
    private final int b;

    public a(byte r3, int r4) {
        if (r4 < 0) goto L5;
        boolean r0 = true;
    L6:
        d.b(r0, "length must be >= 0");
        this.a = r3;
        this.b = r4;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public int a() {
        return this.b;
    }

    public byte b() {
        return this.a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof a) == false) goto L10;
        a r5 = (a) r4;
        if (this.a == r5.a) goto L7;
        return false;
    L7:
        if (this.b != r5.b) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return ((this.a + 31) * 31) + this.b;
    }

    public String toString() {
        return String.format("ExtensionTypeHeader(type:%d, length:%,d)", new Object[]{Byte.valueOf(this.a), Integer.valueOf(this.b)});
    }
}
