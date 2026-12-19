package org.msgpack.value;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class v {
    public static f a(List<? extends u> r1) {
        if (r1.isEmpty() == false) goto L7;
        return org.msgpack.value.impl.c.K();
    L7:
        return new org.msgpack.value.impl.c((u[]) r1.toArray(new u[r1.size()]));
    }

    public static f b(u[] r1, boolean r2) {
        if (r1.length == 0) goto L5;
        if (r2 == false) goto L10;
        return new org.msgpack.value.impl.c(r1);
    L10:
        return new org.msgpack.value.impl.c((u[]) Arrays.copyOf(r1, r1.length));
    L5:
        return org.msgpack.value.impl.c.K();
    }

    public static g c(byte[] r1) {
        return d(r1, false);
    }

    public static g d(byte[] r1, boolean r2) {
        if (r2 == false) goto L6;
        return new org.msgpack.value.impl.e(r1);
    L6:
        return new org.msgpack.value.impl.e(Arrays.copyOf(r1, r1.length));
    }

    public static h e(boolean r0) {
        if (r0 == false) goto L5;
        return org.msgpack.value.impl.f.b;
    L5:
        return org.msgpack.value.impl.f.c;
    }

    public static i f(byte r1, byte[] r2) {
        return new org.msgpack.value.impl.h(r1, r2);
    }

    public static j g(double r1) {
        return new org.msgpack.value.impl.g(r1);
    }

    public static k h(long r1) {
        return new org.msgpack.value.impl.i(r1);
    }

    public static k i(BigInteger r1) {
        return new org.msgpack.value.impl.d(r1);
    }

    public static <K extends u, V extends u> l j(Map<K, V> r4) {
        u[] r0 = new u[r4.size() * 2];
        Iterator<Map.Entry<K, V>> r5 = r4.entrySet().iterator();
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L7;
        Map.Entry<K, V> r2 = r5.next();
        r0[r1] = r2.getKey();
        int r3 = r1 + 1;
        r0[r3] = r2.getValue();
        r1 = r3 + 1;
        goto L4
    L7:
        return new org.msgpack.value.impl.j(r0);
    }

    public static l k(u[] r1, boolean r2) {
        if (r1.length == 0) goto L5;
        if (r2 == false) goto L10;
        return new org.msgpack.value.impl.j(r1);
    L10:
        return new org.msgpack.value.impl.j((u[]) Arrays.copyOf(r1, r1.length));
    L5:
        return org.msgpack.value.impl.j.L();
    }

    public static m l() {
        return org.msgpack.value.impl.k.J();
    }

    public static n m(byte[] r1) {
        return new org.msgpack.value.impl.l(r1);
    }

    public static n n(byte[] r1, boolean r2) {
        if (r2 == false) goto L6;
        return new org.msgpack.value.impl.l(r1);
    L6:
        return new org.msgpack.value.impl.l(Arrays.copyOf(r1, r1.length));
    }
}
