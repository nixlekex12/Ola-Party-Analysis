package com.yy.hiyo.channel.component.contribution.rolling.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.UnaryOperator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c<T> implements List<T>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final List<T> a;

    @Nullable
    private final T b;

    @Nullable
    private final T c;
    private final int d;
    private int f;
    private int g;

    private final class a implements ListIterator<T>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ c<T> b;

        public a(c r3, int r4) {
            this.b = r3;
            this.a = r4;
            if (r4 < 0) goto L8;
            if (r4 > r3.size()) goto L8;
            return;
        L8:
            throw new ArrayIndexOutOfBoundsException("index should be in range [0," + r3.size() + "] but now is " + this.a);
        }

        public /* synthetic */ a(c r1, int r2, int r3, DefaultConstructorMarker r4) {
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
            c<T> r0 = this.b;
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
            c<T> r0 = this.b;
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
    public c(@NotNull List<? extends T> r2, @Nullable T r3, @Nullable T r4, @NotNull Function0<Integer> r5, @NotNull Function0<Integer> r6) {
        Intrinsics.checkNotNullParameter(r2, "list");
        Intrinsics.checkNotNullParameter(r5, "firstReplacePosition");
        Intrinsics.checkNotNullParameter(r6, "lastReplacePosition");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r2.size();
        this.f = -1;
        this.g = -1;
        if (r3 == null) goto L5;
        this.f = r5.invoke().intValue();
    L5:
        if (r4 == null) goto L8;
        this.g = r6.invoke().intValue();
        return;
    }

    public /* synthetic */ c(List r8, Object r9, Object r10, Function0 r11, Function0 r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        Object r3 = null;
    L7:
        if ((r13 & 4) == 0) goto L9;
        Object r4 = null;
    L10:
        this(r8, r3, r4, r11, r12);
        return;
    L9:
        r4 = r10;
        goto L10
    L5:
        r3 = r9;
        goto L7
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
    public boolean contains(Object r4) {
        if (isEmpty() == true) goto L15;
        Iterator<T> r0 = iterator();
    L7:
        if (r0.hasNext() == false) goto L16;
        if (Intrinsics.c(r0.next(), r4) == false) goto L7;
        return true;
    L16:
        return false;
    L15:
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
        if (r2 != this.f) goto L8;
        T r0 = this.b;
        if (r0 == null) goto L8;
        return r0;
    L8:
        if (r2 != this.g) goto L13;
        T r1 = this.c;
        if (r1 == null) goto L13;
        return r1;
    L13:
        return this.a.get(r2);
    }

    @Override // java.util.List
    public int indexOf(Object r4) {
        Iterator<T> r0 = iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next(), r4) == true) goto L13;
        r1 = r1 + 1;
        goto L4
    L13:
        return r1;
    L9:
        return -1;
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
        ListIterator<T> r0 = listIterator(size());
    L4:
        if (r0.hasPrevious() == false) goto L8;
        if (Intrinsics.c(r0.previous(), r3) == false) goto L4;
        return r0.nextIndex();
    L8:
        return -1;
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
        throw new IllegalStateException("Not support");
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
