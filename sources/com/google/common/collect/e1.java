package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class e1<F, T> implements Iterator<T> {
    final Iterator<? extends F> a;

    e1(Iterator<? extends F> r1) {
        this.a = (Iterator) com.google.common.base.o.p(r1);
    }

    @ParametricNullness
    abstract T a(@ParametricNullness F r1);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        return a(this.a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
