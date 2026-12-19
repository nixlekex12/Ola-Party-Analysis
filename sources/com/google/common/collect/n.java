package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class n {
    static boolean a(Collection<?> r1, Collection<?> r2) {
        Iterator<?> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r1.contains(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    static StringBuilder b(int r5) {
        m.b(r5, "size");
        return new StringBuilder((int) Math.min(((long) r5) * 8, 1073741824));
    }

    static boolean c(Collection<?> r0, @CheckForNull Object r1) {
        com.google.common.base.o.p(r0);
        return r0.contains(r1);
    L5:
        return false;
    }

    static boolean d(Collection<?> r0, @CheckForNull Object r1) {
        com.google.common.base.o.p(r0);
        return r0.remove(r1);
    L5:
        return false;
    }

    static String e(Collection<?> r4) {
        StringBuilder r0 = b(r4.size());
        r0.append('[');
        Iterator<?> r1 = r4.iterator();
        boolean r2 = true;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        if (r2 == true) goto L8;
        r0.append(", ");
    L8:
        r2 = false;
        if (r3 == r4) goto L10;
        r0.append(r3);
        goto L4
    L10:
        r0.append("(this Collection)");
        goto L4
    L12:
        r0.append(']');
        return r0.toString();
    }
}
