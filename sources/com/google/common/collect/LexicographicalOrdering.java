package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class LexicographicalOrdering<T> extends Ordering<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator<? super T> elementOrder;

    LexicographicalOrdering(Comparator<? super T> r1) {
        this.elementOrder = r1;
    }

    public int compare(Iterable<T> r4, Iterable<T> r5) {
        Iterator<T> r6 = r4.iterator();
        Iterator<T> r7 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L13;
        if (r7.hasNext() == false) goto L7;
        int r0 = this.elementOrder.compare(r6.next(), r7.next());
        if (r0 == 0) goto L4;
        return r0;
    L7:
        return 1;
    L13:
        if (r7.hasNext() == false) goto L16;
        return -1;
    L16:
        return 0;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
        return compare((Iterable) r1, (Iterable) r2);
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof LexicographicalOrdering) == true) goto L8;
        return false;
    L8:
        return this.elementOrder.equals(((LexicographicalOrdering) r2).elementOrder);
    }

    public int hashCode() {
        return this.elementOrder.hashCode() ^ 2075626741;
    }

    public String toString() {
        String r0 = String.valueOf(this.elementOrder);
        StringBuilder r2 = new StringBuilder(r0.length() + 18);
        r2.append(r0);
        r2.append(".lexicographical()");
        return r2.toString();
    }
}
