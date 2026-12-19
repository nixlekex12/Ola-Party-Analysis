package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class y0 {
    public static <E> Comparator<? super E> a(SortedSet<E> r0) {
        Comparator<? super E> r1 = r0.comparator();
        if (r1 == null) goto L5;
        return r1;
    L5:
        return Ordering.natural();
    }

    public static boolean b(Comparator<?> r1, Iterable<?> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        if ((r2 instanceof SortedSet) == false) goto L6;
        Comparator r3 = a((SortedSet) r2);
    L9:
        return r1.equals(r3);
    L6:
        if ((r2 instanceof x0) == false) goto L10;
        r3 = ((x0) r2).comparator();
        goto L9
    L10:
        return false;
    }
}
