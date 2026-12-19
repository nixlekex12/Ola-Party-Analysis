package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ByFunctionOrdering<F, T> extends Ordering<F> implements Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.g<F, ? extends T> function;
    final Ordering<T> ordering;

    ByFunctionOrdering(com.google.common.base.g<F, ? extends T> r1, Ordering<T> r2) {
        this.function = (com.google.common.base.g) com.google.common.base.o.p(r1);
        this.ordering = (Ordering) com.google.common.base.o.p(r2);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(@ParametricNullness F r3, @ParametricNullness F r4) {
        return this.ordering.compare(this.function.apply(r3), this.function.apply(r4));
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByFunctionOrdering) == false) goto L14;
        ByFunctionOrdering r6 = (ByFunctionOrdering) r5;
        if (this.function.equals(r6.function) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.ordering.equals(r6.ordering) == false) goto L12;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return com.google.common.base.l.b(new Object[]{this.function, this.ordering});
    }

    public String toString() {
        String r0 = String.valueOf(this.ordering);
        String r1 = String.valueOf(this.function);
        StringBuilder r3 = new StringBuilder((r0.length() + 13) + r1.length());
        r3.append(r0);
        r3.append(".onResultOf(");
        r3.append(r1);
        r3.append(")");
        return r3.toString();
    }
}
