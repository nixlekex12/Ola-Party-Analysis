package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultiset<E> extends d<E> implements Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    transient n0<E> backingMap;
    transient long size;

    class a extends AbstractMapBasedMultiset<E>.c<E> {
        final /* synthetic */ AbstractMapBasedMultiset f;

        a(AbstractMapBasedMultiset r1) {
            this.f = r1;
            super(r1);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        @ParametricNullness
        E b(int r2) {
            return this.f.backingMap.i(r2);
        }
    }

    class b extends AbstractMapBasedMultiset<E>.c<k0.a<E>> {
        final /* synthetic */ AbstractMapBasedMultiset f;

        b(AbstractMapBasedMultiset r1) {
            this.f = r1;
            super(r1);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        /* bridge */ /* synthetic */ Object b(int r1) {
            return c(r1);
        }

        k0.a<E> c(int r2) {
            return this.f.backingMap.g(r2);
        }
    }

    abstract class c<T> implements Iterator<T> {
        int a;
        int b;
        int c;
        final /* synthetic */ AbstractMapBasedMultiset d;

        c(AbstractMapBasedMultiset r2) {
            this.d = r2;
            this.a = r2.backingMap.e();
            this.b = -1;
            this.c = r2.backingMap.d;
        }

        private void a() {
            if (this.d.backingMap.d != this.c) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        @ParametricNullness
        abstract T b(int r1);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            if (this.a < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            if (hasNext() == false) goto L7;
            T r0 = b(this.a);
            int r1 = this.a;
            this.b = r1;
            this.a = this.d.backingMap.s(r1);
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            if (this.b == (-1)) goto L5;
            boolean r0 = true;
        L6:
            m.e(r0);
            AbstractMapBasedMultiset r1 = this.d;
            r1.size -= (long) r1.backingMap.x(this.b);
            this.a = this.d.backingMap.t(this.a, this.b);
            this.b = -1;
            this.c = this.d.backingMap.d;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    AbstractMapBasedMultiset(int r1) {
        this.backingMap = newBackingMap(r1);
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        int r0 = v0.h(r3);
        this.backingMap = newBackingMap(3);
        v0.g(this, r3, r0);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r1) throws IOException {
        r1.defaultWriteObject();
        v0.k(this, r1);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public final int add(@ParametricNullness E r10, int r11) {
        if (r11 == 0) goto L4;
        boolean r0 = true;
        if (r11 <= 0) goto L8;
        boolean r2 = true;
    L9:
        com.google.common.base.o.f(r2, "occurrences cannot be negative: %s", r11);
        int r3 = this.backingMap.m(r10);
        if (r3 != (-1)) goto L13;
        this.backingMap.u(r10, r11);
        this.size += (long) r11;
        return 0;
    L13:
        int r12 = this.backingMap.k(r3);
        long r5 = r11;
        long r4 = ((long) r12) + r5;
        if (r4 <= 2147483647L) goto L17;
        r0 = false;
    L17:
        com.google.common.base.o.h(r0, "too many occurrences: %s", r4);
        this.backingMap.B(r3, (int) r4);
        this.size += r5;
        return r12;
    L8:
        r2 = false;
        goto L9
    L4:
        return count(r10);
    }

    void addTo(k0<? super E> r4) {
        com.google.common.base.o.p(r4);
        int r0 = this.backingMap.e();
    L3:
        if (r0 < 0) goto L5;
        r4.add(this.backingMap.i(r0), this.backingMap.k(r0));
        r0 = this.backingMap.s(r0);
        goto L3
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0;
    }

    @Override // com.google.common.collect.k0
    public final int count(@CheckForNull Object r2) {
        return this.backingMap.f(r2);
    }

    @Override // com.google.common.collect.d
    final int distinctElements() {
        return this.backingMap.C();
    }

    @Override // com.google.common.collect.d
    final Iterator<E> elementIterator() {
        return new a(this);
    }

    @Override // com.google.common.collect.d
    final Iterator<k0.a<E>> entryIterator() {
        return new b(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.k0
    public final Iterator<E> iterator() {
        return Multisets.i(this);
    }

    abstract n0<E> newBackingMap(int r1);

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public final int remove(@CheckForNull Object r4, int r5) {
        if (r5 != 0) goto L6;
        return count(r4);
    L6:
        if (r5 <= 0) goto L8;
        boolean r1 = true;
    L9:
        com.google.common.base.o.f(r1, "occurrences cannot be negative: %s", r5);
        int r6 = this.backingMap.m(r4);
        if (r6 != (-1)) goto L12;
        return 0;
    L12:
        int r0 = this.backingMap.k(r6);
        if (r0 <= r5) goto L15;
        this.backingMap.B(r6, r0 - r5);
    L16:
        this.size -= (long) r5;
        return r0;
    L15:
        this.backingMap.x(r6);
        r5 = r0;
        goto L16
    L8:
        r1 = false;
        goto L9
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public final int setCount(@ParametricNullness E r5, int r6) {
        m.b(r6, "count");
        n0<E> r0 = this.backingMap;
        if (r6 != 0) goto L5;
        int r7 = r0.v(r5);
    L6:
        this.size += (long) (r6 - r7);
        return r7;
    L5:
        r7 = r0.u(r5, r6);
        goto L6
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public final boolean setCount(@ParametricNullness E r5, int r6, int r7) {
        m.b(r6, "oldCount");
        m.b(r7, "newCount");
        int r0 = this.backingMap.m(r5);
        if (r0 != (-1)) goto L10;
        if (r6 == 0) goto L6;
        return false;
    L6:
        if (r7 <= 0) goto L8;
        this.backingMap.u(r5, r7);
        this.size += (long) r7;
    L8:
        return true;
    L10:
        if (this.backingMap.k(r0) == r6) goto L12;
        return false;
    L12:
        n0<E> r8 = this.backingMap;
        if (r7 != 0) goto L15;
        r8.x(r0);
        long r2 = this.size - ((long) r6);
    L16:
        this.size = r2;
        return true;
    L15:
        r8.B(r0, r7);
        r2 = this.size + ((long) (r7 - r6));
        goto L16
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public final int size() {
        return Ints.k(this.size);
    }
}
