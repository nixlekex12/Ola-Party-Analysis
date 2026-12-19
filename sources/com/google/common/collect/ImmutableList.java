package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.InlineMe;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {
    private static final i1<Object> EMPTY_ITR = null;

    private static class ReverseImmutableList<E> extends ImmutableList<E> {
        private final transient ImmutableList<E> forwardList;

        ReverseImmutableList(ImmutableList<E> r1) {
            this.forwardList = r1;
        }

        private int reverseIndex(int r2) {
            return (size() - 1) - r2;
        }

        private int reversePosition(int r2) {
            return size() - r2;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.forwardList.contains(r2);
        }

        @Override // java.util.List
        public E get(int r2) {
            com.google.common.base.o.n(r2, size());
            return this.forwardList.get(reverseIndex(r2));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(@CheckForNull Object r2) {
            int r3 = this.forwardList.lastIndexOf(r2);
            if (r3 >= 0) goto L7;
            return -1;
        L7:
            return reverseIndex(r3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return this.forwardList.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(@CheckForNull Object r2) {
            int r3 = this.forwardList.indexOf(r2);
            if (r3 >= 0) goto L7;
            return -1;
        L7:
            return reverseIndex(r3);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
            return super.listIterator(r1);
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList<E> reverse() {
            return this.forwardList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.forwardList.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int r2, int r3) {
            com.google.common.base.o.u(r2, r3, size());
            return this.forwardList.subList(reversePosition(r3), reversePosition(r2)).reverse();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
            return subList(r1, r2);
        }
    }

    static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] r1) {
            this.elements = r1;
        }

        Object readResolve() {
            return ImmutableList.copyOf(this.elements);
        }
    }

    class SubList extends ImmutableList<E> {
        final transient int length;
        final transient int offset;
        final /* synthetic */ ImmutableList this$0;

        SubList(ImmutableList r1, int r2, int r3) {
            this.this$0 = r1;
            this.offset = r2;
            this.length = r3;
        }

        @Override // java.util.List
        public E get(int r3) {
            com.google.common.base.o.n(r3, this.length);
            return this.this$0.get(r3 + this.offset);
        }

        @Override // com.google.common.collect.ImmutableCollection
        @CheckForNull
        Object[] internalArray() {
            return this.this$0.internalArray();
        }

        @Override // com.google.common.collect.ImmutableCollection
        int internalArrayEnd() {
            return (this.this$0.internalArrayStart() + this.offset) + this.length;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int internalArrayStart() {
            return this.this$0.internalArrayStart() + this.offset;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
            return super.listIterator(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.length;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<E> subList(int r3, int r4) {
            com.google.common.base.o.u(r3, r4, this.length);
            ImmutableList r0 = this.this$0;
            int r1 = this.offset;
            return r0.subList(r3 + r1, r4 + r1);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
            return subList(r1, r2);
        }
    }

    public static final class a<E> extends ImmutableCollection.a<E> {
        public a() {
            this(4);
        }

        a(int r1) {
            super(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableCollection.b a(Object r1) {
            return i(r1);
        }

        @CanIgnoreReturnValue
        public a<E> i(E r1) {
            super.f(r1);
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> j(Iterator<? extends E> r1) {
            super.d(r1);
            return this;
        }

        public ImmutableList<E> k() {
            this.c = true;
            return ImmutableList.asImmutableList(this.a, this.b);
        }
    }

    static class b<E> extends com.google.common.collect.a<E> {
        private final ImmutableList<E> c;

        b(ImmutableList<E> r2, int r3) {
            super(r2.size(), r3);
            this.c = r2;
        }

        @Override // com.google.common.collect.a
        protected E a(int r2) {
            return this.c.get(r2);
        }
    }

    static {
        EMPTY_ITR = new b(RegularImmutableList.EMPTY, 0);
    }

    ImmutableList() {
    }

    static <E> ImmutableList<E> asImmutableList(Object[] r1) {
        return asImmutableList(r1, r1.length);
    }

    static <E> ImmutableList<E> asImmutableList(Object[] r1, int r2) {
        if (r2 != 0) goto L6;
        return of();
    L6:
        return new RegularImmutableList(r1, r2);
    }

    public static <E> a<E> builder() {
        return new a();
    }

    @Beta
    public static <E> a<E> builderWithExpectedSize(int r1) {
        m.b(r1, "expectedSize");
        return new a(r1);
    }

    private static <E> ImmutableList<E> construct(Object... r0) {
        return asImmutableList(m0.b(r0));
    }

    public static <E> ImmutableList<E> copyOf(Iterable<? extends E> r1) {
        com.google.common.base.o.p(r1);
        if ((r1 instanceof Collection) == false) goto L6;
        return copyOf((Collection) r1);
    L6:
        return copyOf(r1.iterator());
    }

    public static <E> ImmutableList<E> copyOf(Collection<? extends E> r1) {
        if ((r1 instanceof ImmutableCollection) == false) goto L9;
        ImmutableList<E> r2 = ((ImmutableCollection) r1).asList();
        if (r2.isPartialView() == true) goto L7;
        return r2;
    L7:
        return asImmutableList(r2.toArray());
    L9:
        return construct(r1.toArray());
    }

    public static <E> ImmutableList<E> copyOf(Iterator<? extends E> r2) {
        if (r2.hasNext() == false) goto L5;
        E r0 = r2.next();
        if (r2.hasNext() == true) goto L11;
        return of(r0);
    L11:
        return new a().i(r0).j(r2).k();
    L5:
        return of();
    }

    public static <E> ImmutableList<E> copyOf(E[] r1) {
        if (r1.length != 0) goto L6;
        return of();
    L6:
        return construct((Object[]) r1.clone());
    }

    public static <E> ImmutableList<E> of() {
        return (ImmutableList<E>) RegularImmutableList.EMPTY;
    }

    public static <E> ImmutableList<E> of(E r2) {
        return construct(new Object[]{r2});
    }

    public static <E> ImmutableList<E> of(E r2, E r3) {
        return construct(new Object[]{r2, r3});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4) {
        return construct(new Object[]{r2, r3, r4});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5) {
        return construct(new Object[]{r2, r3, r4, r5});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6) {
        return construct(new Object[]{r2, r3, r4, r5, r6});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6, E r7) {
        return construct(new Object[]{r2, r3, r4, r5, r6, r7});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6, E r7, E r8) {
        return construct(new Object[]{r2, r3, r4, r5, r6, r7, r8});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6, E r7, E r8, E r9) {
        return construct(new Object[]{r2, r3, r4, r5, r6, r7, r8, r9});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6, E r7, E r8, E r9, E r10) {
        return construct(new Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6, E r7, E r8, E r9, E r10, E r11) {
        return construct(new Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public static <E> ImmutableList<E> of(E r2, E r3, E r4, E r5, E r6, E r7, E r8, E r9, E r10, E r11, E r12) {
        return construct(new Object[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12});
    }

    @SafeVarargs
    public static <E> ImmutableList<E> of(E r5, E r6, E r7, E r8, E r9, E r10, E r11, E r12, E r13, E r14, E r15, E r16, E... r17) {
        if (r17.length > 2147483635) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.e(r1, "the total number of elements must fit in an int");
        Object[] r2 = new Object[r17.length + 12];
        r2[0] = r5;
        r2[1] = r6;
        r2[2] = r7;
        r2[3] = r8;
        r2[4] = r9;
        r2[5] = r10;
        r2[6] = r11;
        r2[7] = r12;
        r2[8] = r13;
        r2[9] = r14;
        r2[10] = r15;
        r2[11] = r16;
        System.arraycopy(r17, 0, r2, 12, r17.length);
        return construct(r2);
    L5:
        r1 = false;
        goto L6
    }

    private void readObject(ObjectInputStream r2) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> ImmutableList<E> sortedCopyOf(Iterable<? extends E> r1) {
        Comparable[] r2 = (Comparable[]) g0.l(r1, new Comparable[0]);
        m0.b(r2);
        Arrays.sort(r2);
        return asImmutableList(r2);
    }

    public static <E> ImmutableList<E> sortedCopyOf(Comparator<? super E> r0, Iterable<? extends E> r1) {
        com.google.common.base.o.p(r0);
        Object[] r2 = g0.k(r1);
        m0.b(r2);
        Arrays.sort(r2, r0);
        return asImmutableList(r2);
    }

    @Override // java.util.List
    @DoNotCall
    @Deprecated
    public final void add(int r1, E r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean addAll(int r1, Collection<? extends E> r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    @InlineMe
    @Deprecated
    public final ImmutableList<E> asList() {
        return this;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object r1) {
        if (indexOf(r1) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    int copyIntoArray(Object[] r5, int r6) {
        int r0 = size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L6;
        r5[r6 + r1] = get(r1);
        r1 = r1 + 1;
        goto L3
    L6:
        return r6 + r0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@CheckForNull Object r1) {
        return Lists.d(this, r1);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int r0 = size();
        int r1 = 1;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = ~(~((r1 * 31) + get(r2).hashCode()));
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // java.util.List
    public int indexOf(@CheckForNull Object r1) {
        if (r1 != null) goto L5;
        return -1;
    L5:
        return Lists.e(this, r1);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public h1<E> iterator() {
        return listIterator();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(@CheckForNull Object r1) {
        if (r1 != null) goto L5;
        return -1;
    L5:
        return Lists.g(this, r1);
    }

    @Override // java.util.List
    public i1<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public i1<E> listIterator(int r2) {
        com.google.common.base.o.s(r2, size());
        if (isEmpty() == false) goto L7;
        return (i1<E>) EMPTY_ITR;
    L7:
        return new b(this, r2);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator() {
        return listIterator();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
        return listIterator(r1);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final E remove(int r1) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> reverse() {
        if (size() > 1) goto L6;
        return this;
    L6:
        return new ReverseImmutableList(this);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final E set(int r1, E r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public ImmutableList<E> subList(int r3, int r4) {
        com.google.common.base.o.u(r3, r4, size());
        int r0 = r4 - r3;
        if (r0 != size()) goto L5;
        return this;
    L5:
        if (r0 != 0) goto L9;
        return of();
    L9:
        return subListUnchecked(r3, r4);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
        return subList(r1, r2);
    }

    ImmutableList<E> subListUnchecked(int r2, int r3) {
        return new SubList(this, r2, r3 - r2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }
}
