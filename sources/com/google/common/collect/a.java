package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class a<E> extends i1<E> {
    private final int a;
    private int b;

    protected a(int r2) {
        this(r2, 0);
    }

    protected a(int r1, int r2) {
        com.google.common.base.o.s(r2, r1);
        this.a = r1;
        this.b = r2;
    }

    @ParametricNullness
    protected abstract E a(int r1);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.b >= this.a) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.b <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    @ParametricNullness
    public final E next() {
        if (hasNext() == false) goto L7;
        int r0 = this.b;
        this.b = r0 + 1;
        return a(r0);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    @ParametricNullness
    public final E previous() {
        if (hasPrevious() == false) goto L7;
        int r0 = this.b - 1;
        this.b = r0;
        return a(r0);
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }
}
