package com.yy.hiyo.channel.component.contribution.rolling.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.UnaryOperator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a<T> implements List<T>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final List<T> a;
    private final int b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.contribution.rolling.util.a$a, reason: collision with other inner class name */
    private final class C1282a implements ListIterator<T>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ a<T> b;

        public C1282a(a r3, int r4) {
            this.b = r3;
            this.a = r4;
            if (r4 < 0) goto L8;
            if (r4 > r3.size()) goto L8;
            return;
        L8:
            throw new ArrayIndexOutOfBoundsException("index should be in range [0," + r3.size() + "] but now is " + this.a);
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
            a<T> r0 = this.b;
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
            a<T> r0 = this.b;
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
    @JvmOverloads
    public a(@NotNull List<? extends T> r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r2.size();
    }

    public /* synthetic */ a(List r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r2, r3);
    }

    public int a() {
        return this.b;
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
        return this.a.contains(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return this.a.containsAll(r2);
    }

    @Override // java.util.List
    public T get(int r2) {
        int r3 = (r2 + this.c) % this.d;
        return this.a.get(r3);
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
        return listIterator();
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
        return listIterator(0);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator(int r2) {
        return new C1282a(this, r2);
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
    public List<T> subList(int r4, int r5) {
        return new a(this.a, r5 - r4, size() + r4);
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

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder("[");
        Iterator<T> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        T r2 = r1.next();
        StringBuilder r3 = new StringBuilder();
        r3.append(r2);
        r3.append(' ');
        r0.append(r3.toString());
        goto L4
    L6:
        r0.append("]");
        String r4 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "sb.append(\"]\").toString()");
        return r4;
    }
}
