package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class f1<F, T> extends e1<F, T> implements ListIterator<T> {
    f1(ListIterator<? extends F> r1) {
        super(r1);
    }

    private ListIterator<? extends F> b() {
        return Iterators.c(this.a);
    }

    @Override // java.util.ListIterator
    public void add(@ParametricNullness T r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    @ParametricNullness
    public final T previous() {
        return a(b().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    public void set(@ParametricNullness T r1) {
        throw new UnsupportedOperationException();
    }
}
