package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ExplicitOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final ImmutableMap<T, Integer> rankMap;

    ExplicitOrdering(ImmutableMap<T, Integer> r1) {
        this.rankMap = r1;
    }

    ExplicitOrdering(List<T> r1) {
        this(Maps.k(r1));
    }

    private int rank(T r2) {
        Integer r0 = this.rankMap.get(r2);
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        throw new Ordering.IncomparableValueException(r2);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T r1, T r2) {
        return rank(r1) - rank(r2);
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof ExplicitOrdering) == true) goto L5;
        return false;
    L5:
        return this.rankMap.equals(((ExplicitOrdering) r2).rankMap);
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        String r0 = String.valueOf(this.rankMap.keySet());
        StringBuilder r2 = new StringBuilder(r0.length() + 19);
        r2.append("Ordering.explicit(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }
}
