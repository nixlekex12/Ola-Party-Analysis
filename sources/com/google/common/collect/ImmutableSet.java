package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableList<E> asList;

    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        SerializedForm(Object[] r1) {
            this.elements = r1;
        }

        Object readResolve() {
            return ImmutableSet.copyOf(this.elements);
        }
    }

    public static class a<E> extends ImmutableCollection.a<E> {

        @VisibleForTesting
        @CheckForNull
        Object[] d;
        private int e;

        public a() {
            super(4);
        }

        a(int r1) {
            super(r1);
            this.d = new Object[ImmutableSet.chooseTableSize(r1)];
        }

        private void l(E r6) {
            Objects.requireNonNull(this.d);
            int r0 = this.d.length - 1;
            int r1 = r6.hashCode();
            int r2 = f0.c(r1);
        L3:
            int r3 = r2 & r0;
            Object[] r4 = this.d;
            Object r5 = r4[r3];
            if (r5 == null) goto L5;
            if (r5.equals(r6) == true) goto L9;
            r2 = r3 + 1;
            goto L3
        L9:
            return;
        L5:
            r4[r3] = r6;
            this.e += r1;
            super.f(r6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.b
        @CanIgnoreReturnValue
        public /* bridge */ /* synthetic */ ImmutableCollection.b a(Object r1) {
            return i(r1);
        }

        @CanIgnoreReturnValue
        public a<E> i(E r3) {
            com.google.common.base.o.p(r3);
            if (this.d != null) goto L5;
        L8:
            this.d = null;
            super.f(r3);
            return this;
        L5:
            if (ImmutableSet.chooseTableSize(this.b) > this.d.length) goto L8;
            l(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public a<E> j(E... r4) {
            if (this.d == null) goto L7;
            int r0 = r4.length;
            int r1 = 0;
        L5:
            if (r1 >= r0) goto L8;
            i(r4[r1]);
            r1 = r1 + 1;
        L8:
            return this;
        L7:
            super.b(r4);
            goto L8
        }

        @CanIgnoreReturnValue
        public a<E> k(Iterator<? extends E> r2) {
            com.google.common.base.o.p(r2);
        L4:
            if (r2.hasNext() == false) goto L6;
            i(r2.next());
            goto L4
        L6:
            return this;
        }

        public ImmutableSet<E> m() {
            int r0 = this.b;
            if (r0 == 0) goto L21;
            if (r0 != 1) goto L7;
            Object r1 = this.a[0];
            Objects.requireNonNull(r1);
            return ImmutableSet.of(r1);
        L7:
            if (this.d != null) goto L9;
        L15:
            ImmutableSet<E> r2 = ImmutableSet.access$100(this.b, this.a);
            this.b = r2.size();
        L16:
            this.c = true;
            this.d = null;
            return r2;
        L9:
            if (ImmutableSet.chooseTableSize(r0) != this.d.length) goto L15;
            if (ImmutableSet.access$000(this.b, this.a.length) == false) goto L13;
            Object[] r3 = Arrays.copyOf(this.a, this.b);
        L14:
            int r4 = this.e;
            Object[] r5 = this.d;
            r2 = new RegularImmutableSet(r3, r4, r5, r5.length - 1, this.b);
            goto L16
        L13:
            r3 = this.a;
            goto L14
        L21:
            return ImmutableSet.of();
        }
    }

    ImmutableSet() {
    }

    static /* synthetic */ boolean access$000(int r0, int r1) {
        return shouldTrim(r0, r1);
    }

    static /* synthetic */ ImmutableSet access$100(int r0, Object[] r1) {
        return construct(r0, r1);
    }

    public static <E> a<E> builder() {
        return new a();
    }

    @Beta
    public static <E> a<E> builderWithExpectedSize(int r1) {
        m.b(r1, "expectedSize");
        return new a(r1);
    }

    @VisibleForTesting
    static int chooseTableSize(int r6) {
        int r7 = Math.max(r6, 2);
        boolean r0 = true;
        if (r7 >= 751619276) goto L10;
        int r1 = Integer.highestOneBit(r7 - 1) << 1;
    L6:
        if ((((double) r1) * 0.7d) >= r7) goto L8;
        r1 = r1 << 1;
        goto L6
    L8:
        return r1;
    L10:
        if (r7 < 1073741824) goto L13;
        r0 = false;
    L13:
        com.google.common.base.o.e(r0, "collection too large");
        return 1073741824;
    }

    private static <E> ImmutableSet<E> construct(int r13, Object... r14) {
        if (r13 == 0) goto L31;
        if (r13 == 1) goto L28;
        int r2 = chooseTableSize(r13);
        Object[] r6 = new Object[r2];
        int r7 = r2 - 1;
        int r3 = 0;
        int r5 = 0;
        int r8 = 0;
    L6:
        if (r3 >= r13) goto L15;
        Object r4 = m0.a(r14[r3], r3);
        int r9 = r4.hashCode();
        int r10 = f0.c(r9);
    L8:
        int r11 = r10 & r7;
        Object r12 = r6[r11];
        if (r12 == null) goto L10;
        if (r12.equals(r4) == true) goto L13;
        r10 = r10 + 1;
    L13:
        r3 = r3 + 1;
        goto L6
    L10:
        r14[r8] = r4;
        r6[r11] = r4;
        r5 = r5 + r9;
        r8 = r8 + 1;
        goto L13
    L15:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L20;
        Object r15 = r14[0];
        Objects.requireNonNull(r15);
        return new SingletonImmutableSet(r15);
    L20:
        if (chooseTableSize(r8) >= (r2 / 2)) goto L24;
        return construct(r8, r14);
    L24:
        if (shouldTrim(r8, r14.length) == false) goto L27;
        r14 = Arrays.copyOf(r14, r8);
    L27:
        return new RegularImmutableSet(r14, r5, r6, r7, r8);
    L28:
        Object r16 = r14[0];
        Objects.requireNonNull(r16);
        return of(r16);
    L31:
        return of();
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> r1) {
        if ((r1 instanceof Collection) == false) goto L6;
        return copyOf((Collection) r1);
    L6:
        return copyOf(r1.iterator());
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> r2) {
        if ((r2 instanceof ImmutableSet) == true) goto L5;
    L9:
        Object[] r3 = r2.toArray();
        return construct(r3.length, r3);
    L5:
        if ((r2 instanceof SortedSet) == true) goto L9;
        ImmutableSet<E> r0 = (ImmutableSet) r2;
        if (r0.isPartialView() == true) goto L9;
        return r0;
    }

    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> r2) {
        if (r2.hasNext() == false) goto L5;
        E r0 = r2.next();
        if (r2.hasNext() == true) goto L11;
        return of(r0);
    L11:
        return new a().i(r0).k(r2).m();
    L5:
        return of();
    }

    public static <E> ImmutableSet<E> copyOf(E[] r2) {
        int r0 = r2.length;
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L9;
        return construct(r2.length, (Object[]) r2.clone());
    L9:
        return of(r2[0]);
    L11:
        return of();
    }

    public static <E> ImmutableSet<E> of() {
        return RegularImmutableSet.EMPTY;
    }

    public static <E> ImmutableSet<E> of(E r1) {
        return new SingletonImmutableSet(r1);
    }

    public static <E> ImmutableSet<E> of(E r3, E r4) {
        return construct(2, new Object[]{r3, r4});
    }

    public static <E> ImmutableSet<E> of(E r3, E r4, E r5) {
        return construct(3, new Object[]{r3, r4, r5});
    }

    public static <E> ImmutableSet<E> of(E r3, E r4, E r5, E r6) {
        return construct(4, new Object[]{r3, r4, r5, r6});
    }

    public static <E> ImmutableSet<E> of(E r3, E r4, E r5, E r6, E r7) {
        return construct(5, new Object[]{r3, r4, r5, r6, r7});
    }

    @SafeVarargs
    public static <E> ImmutableSet<E> of(E r5, E r6, E r7, E r8, E r9, E r10, E... r11) {
        if (r11.length > 2147483641) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.e(r0, "the total number of elements must fit in an int");
        int r1 = r11.length + 6;
        Object[] r4 = new Object[r1];
        r4[0] = r5;
        r4[1] = r6;
        r4[2] = r7;
        r4[3] = r8;
        r4[4] = r9;
        r4[5] = r10;
        System.arraycopy(r11, 0, r4, 6, r11.length);
        return construct(r1, r4);
    L5:
        r0 = false;
        goto L6
    }

    private static boolean shouldTrim(int r1, int r2) {
        if (r1 >= ((r2 >> 1) + (r2 >> 2))) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> r0 = this.asList;
        if (r0 != null) goto L6;
        ImmutableList<E> r1 = createAsList();
        this.asList = r1;
        return r1;
    L6:
        return r0;
    }

    ImmutableList<E> createAsList() {
        return ImmutableList.asImmutableList(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof ImmutableSet) == false) goto L16;
        if (isHashCodeFast() == false) goto L16;
        if (((ImmutableSet) r3).isHashCodeFast() == false) goto L16;
        if (hashCode() == r3.hashCode()) goto L16;
        return false;
    L16:
        return Sets.a(this, r3);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.b(this);
    }

    boolean isHashCodeFast() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public abstract h1<E> iterator();

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(toArray());
    }
}
