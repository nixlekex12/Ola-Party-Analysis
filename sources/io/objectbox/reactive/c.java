package io.objectbox.reactive;

import io.objectbox.annotation.apihint.Internal;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class c {
    public static <T> void a(Set<a<T>> r4, a<T> r5) {
        if (r4 == null) goto L19;
        Iterator<a<T>> r0 = r4.iterator();
    L5:
        if (r0.hasNext() == false) goto L30;
        a<T> r1 = r0.next();
        if (r1.equals(r5) == true) goto L8;
        if ((r1 instanceof g) == false) goto L5;
        a<T> r2 = r1;
    L13:
        if ((r2 instanceof g) == false) goto L15;
        r2 = ((g) r2).b();
        goto L13
    L15:
        if (r2 == null) goto L8;
        if (r2.equals(r5) == false) goto L5;
    L8:
        r4.remove(r1);
        goto L5
    L30:
        return;
    }
}
