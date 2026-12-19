package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class m0 {
    @CanIgnoreReturnValue
    static Object a(@CheckForNull Object r2, int r3) {
        if (r2 == null) goto L4;
        return r2;
    L4:
        StringBuilder r1 = new StringBuilder(20);
        r1.append("at index ");
        r1.append(r3);
        throw new NullPointerException(r1.toString());
    }

    @CanIgnoreReturnValue
    static Object[] b(Object... r1) {
        c(r1, r1.length);
        return r1;
    }

    @CanIgnoreReturnValue
    static Object[] c(Object[] r2, int r3) {
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L5;
        a(r2[r0], r0);
        r0 = r0 + 1;
        goto L3
    L5:
        return r2;
    }

    @CanIgnoreReturnValue
    private static Object[] d(Iterable<?> r3, Object[] r4) {
        Iterator<?> r5 = r3.iterator();
        int r0 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r4[r0] = r5.next();
        r0 = r0 + 1;
        goto L4
    L6:
        return r4;
    }

    public static <T> T[] e(T[] r0, int r1) {
        return (T[]) q0.b(r0, r1);
    }

    static Object[] f(Collection<?> r1) {
        return d(r1, new Object[r1.size()]);
    }

    static <T> T[] g(Collection<?> r2, T[] r3) {
        int r0 = r2.size();
        if (r3.length >= r0) goto L5;
        r3 = (T[]) e(r3, r0);
    L5:
        d(r2, r3);
        if (r3.length <= r0) goto L8;
        r3[r0] = null;
    L8:
        return r3;
    }

    static <T> T[] h(Object[] r2, int r3, int r4, T[] r5) {
        com.google.common.base.o.u(r3, r3 + r4, r2.length);
        if (r5.length >= r4) goto L6;
        r5 = (T[]) e(r5, r4);
    L8:
        System.arraycopy(r2, r3, r5, 0, r4);
        return r5;
    L6:
        if (r5.length <= r4) goto L8;
        r5[r4] = null;
        goto L8
    }
}
