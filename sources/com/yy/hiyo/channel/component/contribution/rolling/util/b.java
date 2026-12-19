package com.yy.hiyo.channel.component.contribution.rolling.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b<T> implements List<T>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final List<T> a;

    @Nullable
    private final T b;

    @Nullable
    private final T c;
    private final int d;

    private final class a implements ListIterator<T>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ b<T> b;

        public a(b r3, int r4) {
            this.b = r3;
            this.a = r4;
            if (r4 < 0) goto L8;
            if (r4 > r3.size()) goto L8;
            return;
        L8:
            throw new ArrayIndexOutOfBoundsException("index should be in range [0," + r3.size() + "] but now is " + this.a);
        }

        public /* synthetic */ a(b r1, int r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L5;
            r2 = 0;
        L5:
            this(r1, r2);
        }

        @Override // java.util.ListIterator
        public void add(T r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.a >= this.b.size()) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.a <= 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            if (hasNext() == false) goto L7;
            b<T> r0 = this.b;
            int r1 = this.a;
            this.a = r1 + 1;
            return r0.get(r1);
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a;
        }

        @Override // java.util.ListIterator
        public T previous() {
            if (hasPrevious() == false) goto L7;
            b<T> r0 = this.b;
            int r1 = this.a - 1;
            this.a = r1;
            return r0.get(r1);
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(T r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends T> r2, @Nullable T r3, @Nullable T r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        if (r3 == null) goto L6;
        if (r4 == null) goto L6;
        int r5 = r2.size() + 2;
    L11:
        this.d = r5;
        return;
    L6:
        if (r3 != null) goto L10;
        if (r4 != null) goto L10;
        r5 = r2.size();
    L10:
        r5 = r2.size() + 1;
        goto L11
    }

    public int a() {
        return this.d;
    }

    @Override // java.util.List
    public void add(int r1, T r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int r1, Collection<? extends T> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object r2) {
        if (Intrinsics.c(this.b, r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (Intrinsics.c(this.c, r2) == true) goto L10;
        if (this.a.contains(r2) == true) goto L10;
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "elements");
        if (r3.isEmpty() == true) goto L15;
        Iterator<T> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L16;
        if (contains(r4.next()) == true) goto L7;
        return false;
    L16:
        return true;
    L15:
        return true;
    }

    @Override // java.util.List
    public T get(int r2) {
        if (r2 != 0) goto L7;
        T r0 = this.b;
        if (r0 == null) goto L7;
        return r0;
    L7:
        if (r2 != (size() - 1)) goto L12;
        T r1 = this.c;
        if (r1 == null) goto L12;
        return r1;
    L12:
        if (this.b == null) goto L14;
        List<T> r3 = this.a;
        r2 = r2 - 1;
    L16:
        return r3.get(r2);
    L14:
        r3 = this.a;
        goto L16
    }

    @Override // java.util.List
    public int indexOf(Object r3) {
        T r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        int r1 = this.a.indexOf(r3);
        if (r1 != (-1)) goto L11;
        T r2 = this.c;
        if (r2 != null) goto L17;
    L20:
        return r1;
    L17:
        if (Intrinsics.c(r2, r3) == false) goto L20;
        return size() - 1;
    L11:
        if (this.b != null) goto L13;
        return r1;
    L13:
        return r1 + 1;
    L5:
        if (Intrinsics.c(r0, r3) == false) goto L8;
        return 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        if (size() > 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new a(this, 0, 1, null);
    }

    @Override // java.util.List
    public int lastIndexOf(Object r3) {
        T r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        int r1 = this.a.lastIndexOf(r3);
        if (r1 != (-1)) goto L11;
        T r2 = this.b;
        if (r2 != null) goto L17;
    L20:
        return r1;
    L17:
        if (Intrinsics.c(r2, r3) == false) goto L20;
        return 0;
    L11:
        if (this.b != null) goto L13;
        return r1;
    L13:
        return r1 + 1;
    L5:
        if (Intrinsics.c(r0, r3) == false) goto L8;
        return size() - 1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return new a(this, 0, 1, null);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator(int r2) {
        return new a(this, r2);
    }

    @Override // java.util.List
    public T remove(int r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<T> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public T set(int r1, T r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.List
    public void sort(Comparator<? super T> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<T> subList(int r1, int r2) {
        throw new IllegalStateException("Not Support");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return q.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) q.b(this, r2);
    }
}
