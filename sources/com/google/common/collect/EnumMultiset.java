package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EnumMultiset<E extends Enum<E>> extends d<E> implements Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient Class<E> type;

    class a extends EnumMultiset<E>.c<E> {
        final /* synthetic */ EnumMultiset d;

        a(EnumMultiset r1) {
            this.d = r1;
            super(r1);
        }

        @Override // com.google.common.collect.EnumMultiset.c
        /* bridge */ /* synthetic */ Object a(int r1) {
            return b(r1);
        }

        E b(int r2) {
            return (E) EnumMultiset.access$000(this.d)[r2];
        }
    }

    class b extends EnumMultiset<E>.c<k0.a<E>> {
        final /* synthetic */ EnumMultiset d;

        class a extends Multisets.b<E> {
            final /* synthetic */ int a;
            final /* synthetic */ b b;

            a(b r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            public E a() {
                return (E) EnumMultiset.access$000(this.b.d)[this.a];
            }

            @Override // com.google.common.collect.k0.a
            public int getCount() {
                return EnumMultiset.access$100(this.b.d)[this.a];
            }

            @Override // com.google.common.collect.k0.a
            public /* bridge */ /* synthetic */ Object getElement() {
                return a();
            }
        }

        b(EnumMultiset r1) {
            this.d = r1;
            super(r1);
        }

        @Override // com.google.common.collect.EnumMultiset.c
        /* bridge */ /* synthetic */ Object a(int r1) {
            return b(r1);
        }

        k0.a<E> b(int r2) {
            return new a(this, r2);
        }
    }

    abstract class c<T> implements Iterator<T> {
        int a;
        int b;
        final /* synthetic */ EnumMultiset c;

        c(EnumMultiset r1) {
            this.c = r1;
            this.b = -1;
        }

        abstract T a(int r1);

        @Override // java.util.Iterator
        public boolean hasNext() {
        L3:
            if (this.a >= EnumMultiset.access$000(this.c).length) goto L9;
            int[] r0 = EnumMultiset.access$100(this.c);
            int r1 = this.a;
            if (r0[r1] > 0) goto L6;
            this.a = r1 + 1;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() == false) goto L7;
            T r0 = a(this.a);
            int r1 = this.a;
            this.b = r1;
            this.a = r1 + 1;
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.b < 0) goto L5;
            boolean r0 = true;
        L6:
            m.e(r0);
            if (EnumMultiset.access$100(this.c)[this.b] <= 0) goto L9;
            EnumMultiset.access$210(this.c);
            EnumMultiset r1 = this.c;
            EnumMultiset.access$322(r1, EnumMultiset.access$100(r1)[this.b]);
            EnumMultiset.access$100(this.c)[this.b] = 0;
        L9:
            this.b = -1;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    private EnumMultiset(Class<E> r2) {
        this.type = r2;
        com.google.common.base.o.d(r2.isEnum());
        E[] r3 = r2.getEnumConstants();
        this.enumConstants = r3;
        this.counts = new int[r3.length];
    }

    static /* synthetic */ Enum[] access$000(EnumMultiset r0) {
        return r0.enumConstants;
    }

    static /* synthetic */ int[] access$100(EnumMultiset r0) {
        return r0.counts;
    }

    static /* synthetic */ int access$210(EnumMultiset r2) {
        int r0 = r2.distinctElements;
        r2.distinctElements = r0 - 1;
        return r0;
    }

    static /* synthetic */ long access$322(EnumMultiset r2, long r3) {
        long r0 = r2.size - r3;
        r2.size = r0;
        return r0;
    }

    private void checkIsE(Object r5) {
        com.google.common.base.o.p(r5);
        if (isActuallyE(r5) == false) goto L5;
        return;
    L5:
        String r1 = String.valueOf(this.type);
        String r6 = String.valueOf(r5);
        StringBuilder r3 = new StringBuilder((r1.length() + 21) + r6.length());
        r3.append("Expected an ");
        r3.append(r1);
        r3.append(" but got ");
        r3.append(r6);
        throw new ClassCastException(r3.toString());
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> r1) {
        return new EnumMultiset(r1);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> r3) {
        Iterator<E> r0 = r3.iterator();
        com.google.common.base.o.e(r0.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> r1 = new EnumMultiset(r0.next().getDeclaringClass());
        g0.a(r1, r3);
        return r1;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> r0, Class<E> r1) {
        EnumMultiset<E> r2 = create(r1);
        g0.a(r2, r0);
        return r2;
    }

    private boolean isActuallyE(@CheckForNull Object r5) {
        if ((r5 instanceof Enum) == false) goto L10;
        Enum r6 = (Enum) r5;
        int r0 = r6.ordinal();
        E[] r2 = this.enumConstants;
        if (r0 < r2.length) goto L7;
        return false;
    L7:
        if (r2[r0] != r6) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
        r2.defaultReadObject();
        Class<E> r0 = (Class) r2.readObject();
        this.type = r0;
        E[] r1 = r0.getEnumConstants();
        this.enumConstants = r1;
        this.counts = new int[r1.length];
        v0.f(this, r2);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.defaultWriteObject();
        r2.writeObject(this.type);
        v0.k(this, r2);
    }

    @CanIgnoreReturnValue
    public int add(E r9, int r10) {
        checkIsE(r9);
        m.b(r10, "occurrences");
        if (r10 == 0) goto L5;
        int r11 = r9.ordinal();
        int r0 = this.counts[r11];
        long r3 = r10;
        long r1 = ((long) r0) + r3;
        if (r1 > 2147483647L) goto L9;
        boolean r5 = true;
    L10:
        com.google.common.base.o.h(r5, "too many occurrences: %s", r1);
        this.counts[r11] = (int) r1;
        if (r0 != 0) goto L13;
        this.distinctElements++;
    L13:
        this.size += r3;
        return r0;
    L9:
        r5 = false;
        goto L10
    L5:
        return count(r9);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ int add(Object r1, int r2) {
        return add((Enum) r1, r2);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0;
        this.distinctElements = 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object r1) {
        return super.contains(r1);
    }

    @Override // com.google.common.collect.k0
    public int count(@CheckForNull Object r2) {
        if (r2 != null) goto L4;
        return 0;
    L4:
        if (isActuallyE(r2) == true) goto L7;
        return 0;
    L7:
        return this.counts[((Enum) r2).ordinal()];
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return this.distinctElements;
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        return new a(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d
    Iterator<k0.a<E>> entryIterator() {
        return new b(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.k0
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object r4, int r5) {
        if (r4 != null) goto L5;
    L18:
        return 0;
    L5:
        if (isActuallyE(r4) == false) goto L18;
        Enum r1 = (Enum) r4;
        m.b(r5, "occurrences");
        if (r5 == 0) goto L10;
        int r6 = r1.ordinal();
        int[] r2 = this.counts;
        int r3 = r2[r6];
        if (r3 != 0) goto L14;
        return 0;
    L14:
        if (r3 > r5) goto L16;
        r2[r6] = 0;
        this.distinctElements--;
        this.size -= (long) r3;
    L17:
        return r3;
    L16:
        r2[r6] = r3 - r5;
        this.size -= (long) r5;
        goto L17
    L10:
        return count(r4);
    }

    @CanIgnoreReturnValue
    public int setCount(E r7, int r8) {
        checkIsE(r7);
        m.b(r8, "count");
        int r9 = r7.ordinal();
        int[] r0 = this.counts;
        int r1 = r0[r9];
        r0[r9] = r8;
        this.size += (long) (r8 - r1);
        if (r1 != 0) goto L7;
        if (r8 <= 0) goto L7;
        int r10 = this.distinctElements + 1;
    L6:
        this.distinctElements = r10;
    L10:
        return r1;
    L7:
        if (r1 <= 0) goto L10;
        if (r8 != 0) goto L10;
        r10 = this.distinctElements - 1;
        goto L6
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ int setCount(Object r1, int r2) {
        return setCount((Enum) r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean setCount(@ParametricNullness Object r1, int r2, int r3) {
        return super.setCount(r1, r2, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public int size() {
        return Ints.k(this.size);
    }
}
