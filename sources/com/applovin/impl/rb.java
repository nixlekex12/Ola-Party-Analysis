package com.applovin.impl;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class rb {
    public static Object a(Iterable r0, Object r1) {
        return sb.a(r0.iterator(), r1);
    }

    private static Object a(List r1) {
        return r1.get(r1.size() - 1);
    }

    private static Collection a(Iterable r1) {
        if ((r1 instanceof Collection) == false) goto L6;
        return (Collection) r1;
    L6:
        return dc.a(r1.iterator());
    }

    public static Object b(Iterable r1) {
        if ((r1 instanceof List) == false) goto L11;
        List r2 = (List) r1;
        if (r2.isEmpty() == true) goto L9;
        return a(r2);
    L9:
        throw new NoSuchElementException();
    L11:
        return sb.b(r1.iterator());
    }

    static Object[] c(Iterable r0) {
        return a(r0).toArray();
    }

    public static String d(Iterable r0) {
        return sb.d(r0.iterator());
    }
}
