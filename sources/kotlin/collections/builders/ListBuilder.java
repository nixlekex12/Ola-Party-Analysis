package kotlin.collections.builders;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.i;
import kotlin.collections.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ListBuilder<E> extends kotlin.collections.d<E> implements RandomAccess, Serializable {

    @NotNull
    private E[] array;

    @Nullable
    private final ListBuilder<E> backing;
    private boolean isReadOnly;
    private int length;
    private int offset;

    @Nullable
    private final ListBuilder<E> root;

    @SourceDebugExtension
    private static final class a<E> implements ListIterator<E>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final ListBuilder<E> a;
        private int b;
        private int c;

        public a(@NotNull ListBuilder<E> r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "list");
            this.a = r2;
            this.b = r3;
            this.c = -1;
        }

        @Override // java.util.ListIterator
        public void add(E r4) {
            ListBuilder<E> r0 = this.a;
            int r1 = this.b;
            this.b = r1 + 1;
            r0.add(r1, r4);
            this.c = -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.b >= ListBuilder.access$getLength$p(this.a)) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.b <= 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            if (this.b >= ListBuilder.access$getLength$p(this.a)) goto L7;
            int r0 = this.b;
            this.b = r0 + 1;
            this.c = r0;
            return (E) ListBuilder.access$getArray$p(this.a)[ListBuilder.access$getOffset$p(this.a) + this.c];
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            int r0 = this.b;
            if (r0 <= 0) goto L7;
            int r1 = r0 - 1;
            this.b = r1;
            this.c = r1;
            return (E) ListBuilder.access$getArray$p(this.a)[ListBuilder.access$getOffset$p(this.a) + this.c];
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int r0 = this.c;
            if (r0 == (-1)) goto L5;
            boolean r2 = true;
        L6:
            if (r2 == false) goto L10;
            this.a.remove(r0);
            this.b = this.c;
            this.c = -1;
            return;
        L10:
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        L5:
            r2 = false;
            goto L6
        }

        @Override // java.util.ListIterator
        public void set(E r3) {
            int r0 = this.c;
            if (r0 == (-1)) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L10;
            this.a.set(r0, r3);
            return;
        L10:
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        L5:
            r1 = false;
            goto L6
        }
    }

    public ListBuilder() {
        this(10);
    }

    public ListBuilder(int r8) {
        this(b.d(r8), 0, 0, false, null, null);
    }

    private ListBuilder(E[] r1, int r2, int r3, boolean r4, ListBuilder<E> r5, ListBuilder<E> r6) {
        this.array = r1;
        this.offset = r2;
        this.length = r3;
        this.isReadOnly = r4;
        this.backing = r5;
        this.root = r6;
    }

    public static final /* synthetic */ Object[] access$getArray$p(ListBuilder r0) {
        return r0.array;
    }

    public static final /* synthetic */ int access$getLength$p(ListBuilder r0) {
        return r0.length;
    }

    public static final /* synthetic */ int access$getOffset$p(ListBuilder r0) {
        return r0.offset;
    }

    private final void addAllInternal(int r5, Collection<? extends E> r6, int r7) {
        ListBuilder<E> r0 = this.backing;
        if (r0 == null) goto L5;
        r0.addAllInternal(r5, r6, r7);
        this.array = this.backing.array;
        this.length += r7;
        return;
    L5:
        insertAtInternal(r5, r7);
        int r1 = 0;
        Iterator<? extends E> r8 = r6.iterator();
    L6:
        if (r1 >= r7) goto L10;
        this.array[r5 + r1] = r8.next();
        r1 = r1 + 1;
        goto L6
    }

    private final void addAtInternal(int r3, E r4) {
        ListBuilder<E> r0 = this.backing;
        if (r0 == null) goto L5;
        r0.addAtInternal(r3, r4);
        this.array = this.backing.array;
        this.length++;
        return;
    L5:
        insertAtInternal(r3, 1);
        this.array[r3] = r4;
    }

    private final void checkIsMutable() {
        if (isEffectivelyReadOnly() == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    private final boolean contentEquals(List<?> r4) {
        return b.a(this.array, this.offset, this.length, r4);
    }

    private final void ensureCapacity(int r3) {
        if (this.backing != null) goto L12;
        if (r3 < 0) goto L10;
        E[] r0 = this.array;
        if (r3 <= r0.length) goto L13;
        int r4 = i.d.a(r0.length, r3);
        this.array = (E[]) b.e(this.array, r4);
        return;
    L13:
        return;
    L10:
        throw new OutOfMemoryError();
    L12:
        throw new IllegalStateException();
    }

    private final void ensureExtraCapacity(int r2) {
        ensureCapacity(this.length + r2);
    }

    private final void insertAtInternal(int r4, int r5) {
        ensureExtraCapacity(r5);
        E[] r0 = this.array;
        j.h(r0, r0, r4 + r5, r4, this.offset + this.length);
        this.length += r5;
    }

    private final boolean isEffectivelyReadOnly() {
        if (this.isReadOnly == true) goto L10;
        ListBuilder<E> r0 = this.root;
        if (r0 != null) goto L7;
    L9:
        return false;
    L7:
        if (r0.isReadOnly == false) goto L9;
    L10:
        return true;
    }

    private final E removeAtInternal(int r6) {
        ListBuilder<E> r0 = this.backing;
        if (r0 == null) goto L6;
        E r7 = r0.removeAtInternal(r6);
        this.length--;
        return r7;
    L6:
        E[] r1 = this.array;
        E r2 = r1[r6];
        j.h(r1, r1, r6, r6 + 1, this.offset + this.length);
        b.f(this.array, (this.offset + this.length) - 1);
        this.length--;
        return r2;
    }

    private final void removeRangeInternal(int r4, int r5) {
        ListBuilder<E> r0 = this.backing;
        if (r0 == null) goto L5;
        r0.removeRangeInternal(r4, r5);
    L6:
        this.length -= r5;
        return;
    L5:
        E[] r1 = this.array;
        j.h(r1, r1, r4, r4 + r5, this.length);
        E[] r6 = this.array;
        int r2 = this.length;
        b.g(r6, r2 - r5, r2);
        goto L6
    }

    private final int retainOrRemoveAllInternal(int r6, int r7, Collection<? extends E> r8, boolean r9) {
        ListBuilder<E> r0 = this.backing;
        if (r0 == null) goto L6;
        int r10 = r0.retainOrRemoveAllInternal(r6, r7, r8, r9);
        this.length -= r10;
        return r10;
    L6:
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r7) goto L12;
        int r3 = r6 + r1;
        if (r8.contains(this.array[r3]) == r9) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        E[] r4 = this.array;
        r1 = r1 + 1;
        r4[r2 + r6] = r4[r3];
        r2 = r2 + 1;
        goto L7
    L12:
        int r11 = r7 - r2;
        E[] r12 = this.array;
        j.h(r12, r12, r6 + r2, r7 + r6, this.length);
        E[] r13 = this.array;
        int r14 = this.length;
        b.g(r13, r14 - r11, r14);
        this.length -= r11;
        return r11;
    }

    private final Object writeReplace() {
        if (isEffectivelyReadOnly() == false) goto L7;
        return new SerializedCollection(this, 0);
    L7:
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public void add(int r3, E r4) {
        checkIsMutable();
        kotlin.collections.b.Companion.c(r3, this.length);
        addAtInternal(this.offset + r3, r4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r3) {
        checkIsMutable();
        addAtInternal(this.offset + this.length, r3);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r3, @NotNull Collection<? extends E> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        checkIsMutable();
        kotlin.collections.b.Companion.c(r3, this.length);
        int r0 = r4.size();
        addAllInternal(this.offset + r3, r4, r0);
        if (r0 <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        checkIsMutable();
        int r0 = r4.size();
        addAllInternal(this.offset + this.length, r4, r0);
        if (r0 <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final List<E> build() {
        if (this.backing != null) goto L7;
        checkIsMutable();
        this.isReadOnly = true;
        return this;
    L7:
        throw new IllegalStateException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkIsMutable();
        removeRangeInternal(this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r2 instanceof List) == true) goto L6;
    L8:
        return false;
    L6:
        if (contentEquals((List) r2) == false) goto L8;
        goto L8
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r3) {
        kotlin.collections.b.Companion.b(r3, this.length);
        return this.array[this.offset + r3];
    }

    @Override // kotlin.collections.d
    public int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return b.b(this.array, this.offset, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.length) goto L9;
        if (Intrinsics.c(this.array[this.offset + r0], r4) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (this.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object r4) {
        int r0 = this.length - 1;
    L3:
        if (r0 < 0) goto L8;
        if (Intrinsics.c(this.array[this.offset + r0], r4) == true) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return r0;
    L8:
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int r3) {
        kotlin.collections.b.Companion.c(r3, this.length);
        return new a(this, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r1) {
        checkIsMutable();
        int r2 = indexOf(r1);
        if (r2 < 0) goto L5;
        remove(r2);
    L5:
        if (r2 < 0) goto L7;
        return true;
    L7:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        checkIsMutable();
        if (retainOrRemoveAllInternal(this.offset, this.length, r4, false) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // kotlin.collections.d
    public E removeAt(int r3) {
        checkIsMutable();
        kotlin.collections.b.Companion.b(r3, this.length);
        return removeAtInternal(this.offset + r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        checkIsMutable();
        if (retainOrRemoveAllInternal(this.offset, this.length, r4, true) > 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // kotlin.collections.d, java.util.AbstractList, java.util.List
    public E set(int r4, E r5) {
        checkIsMutable();
        kotlin.collections.b.Companion.b(r4, this.length);
        E[] r0 = this.array;
        int r1 = this.offset;
        E r2 = r0[r1 + r4];
        r0[r1 + r4] = r5;
        return r2;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public List<E> subList(int r10, int r11) {
        kotlin.collections.b.Companion.d(r10, r11, this.length);
        E[] r3 = this.array;
        int r4 = this.offset + r10;
        int r5 = r11 - r10;
        boolean r6 = this.isReadOnly;
        ListBuilder<E> r12 = this.root;
        if (r12 != null) goto L5;
        ListBuilder<E> r8 = this;
    L7:
        return new ListBuilder(r3, r4, r5, r6, this, r8);
    L5:
        r8 = r12;
        goto L7
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        E[] r0 = this.array;
        int r1 = this.offset;
        return j.m(r0, r1, this.length + r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] r5) {
        Intrinsics.checkNotNullParameter(r5, "destination");
        int r0 = r5.length;
        int r1 = this.length;
        if (r0 >= r1) goto L6;
        E[] r2 = this.array;
        int r3 = this.offset;
        T[] r6 = (T[]) Arrays.copyOfRange(r2, r3, r1 + r3, r5.getClass());
        Intrinsics.checkNotNullExpressionValue(r6, "copyOfRange(array, offse…h, destination.javaClass)");
        return r6;
    L6:
        E[] r4 = this.array;
        int r7 = this.offset;
        j.h(r4, r5, 0, r7, r1 + r7);
        int r8 = r5.length;
        int r9 = this.length;
        if (r8 <= r9) goto L9;
        r5[r9] = null;
    L9:
        return r5;
    }

    @Override // java.util.AbstractCollection
    @NotNull
    public String toString() {
        return b.c(this.array, this.offset, this.length);
    }
}
