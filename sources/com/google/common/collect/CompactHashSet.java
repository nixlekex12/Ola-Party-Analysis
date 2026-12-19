package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    @VisibleForTesting
    @CheckForNull
    transient Object[] elements;

    @CheckForNull
    private transient int[] entries;
    private transient int metadata;
    private transient int size;

    @CheckForNull
    private transient Object table;

    class a implements Iterator<E> {
        int a;
        int b;
        int c;
        final /* synthetic */ CompactHashSet d;

        a(CompactHashSet r2) {
            this.d = r2;
            this.a = CompactHashSet.access$000(r2);
            this.b = r2.firstEntryIndex();
            this.c = -1;
        }

        private void a() {
            if (CompactHashSet.access$000(this.d) != this.a) goto L6;
            return;
        L6:
            throw new ConcurrentModificationException();
        }

        void b() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public E next() {
            a();
            if (hasNext() == false) goto L7;
            int r0 = this.b;
            this.c = r0;
            E r1 = (E) CompactHashSet.access$100(this.d, r0);
            this.b = this.d.getSuccessor(this.b);
            return r1;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            if (this.c < 0) goto L5;
            boolean r0 = true;
        L6:
            m.e(r0);
            b();
            CompactHashSet r1 = this.d;
            r1.remove(CompactHashSet.access$100(r1, this.c));
            this.b = this.d.adjustAfterRemove(this.b, this.c);
            this.c = -1;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    CompactHashSet() {
        init(3);
    }

    CompactHashSet(int r1) {
        init(r1);
    }

    static /* synthetic */ int access$000(CompactHashSet r0) {
        return r0.metadata;
    }

    static /* synthetic */ Object access$100(CompactHashSet r0, int r1) {
        return r0.element(r1);
    }

    public static <E> CompactHashSet<E> create() {
        return new CompactHashSet();
    }

    public static <E> CompactHashSet<E> create(Collection<? extends E> r1) {
        CompactHashSet<E> r0 = createWithExpectedSize(r1.size());
        r0.addAll(r1);
        return r0;
    }

    @SafeVarargs
    public static <E> CompactHashSet<E> create(E... r1) {
        CompactHashSet<E> r0 = createWithExpectedSize(r1.length);
        Collections.addAll(r0, r1);
        return r0;
    }

    private Set<E> createHashFloodingResistantDelegate(int r3) {
        return new LinkedHashSet(r3, 1.0f);
    }

    public static <E> CompactHashSet<E> createWithExpectedSize(int r1) {
        return new CompactHashSet(r1);
    }

    private E element(int r2) {
        return (E) requireElements()[r2];
    }

    private int entry(int r2) {
        return requireEntries()[r2];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        int r0 = r4.readInt();
        if (r0 < 0) goto L8;
        init(r0);
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        add(r4.readObject());
        r1 = r1 + 1;
        goto L5
    L7:
        return;
    L8:
        StringBuilder r2 = new StringBuilder(25);
        r2.append("Invalid size: ");
        r2.append(r0);
        throw new InvalidObjectException(r2.toString());
    }

    private Object[] requireElements() {
        Object[] r0 = this.elements;
        Objects.requireNonNull(r0);
        return r0;
    }

    private int[] requireEntries() {
        int[] r0 = this.entries;
        Objects.requireNonNull(r0);
        return r0;
    }

    private Object requireTable() {
        Object r0 = this.table;
        Objects.requireNonNull(r0);
        return r0;
    }

    private void resizeMeMaybe(int r4) {
        int r0 = requireEntries().length;
        if (r4 <= r0) goto L8;
        int r5 = Math.min(1073741823, (Math.max(1, r0 >>> 1) + r0) | 1);
        if (r5 == r0) goto L9;
        resizeEntries(r5);
        return;
    L9:
        return;
    }

    @CanIgnoreReturnValue
    private int resizeTable(int r9, int r10, int r11, int r12) {
        Object r0 = o.a(r10);
        int r13 = r10 - 1;
        if (r12 == 0) goto L5;
        o.i(r0, r11 & r13, r12 + 1);
    L5:
        Object r14 = requireTable();
        int[] r15 = requireEntries();
        int r1 = 0;
    L6:
        if (r1 > r9) goto L11;
        int r2 = o.h(r14, r1);
    L8:
        if (r2 == 0) goto L10;
        int r3 = r2 - 1;
        int r4 = r15[r3];
        int r5 = o.b(r4, r9) | r1;
        int r6 = r5 & r13;
        int r7 = o.h(r0, r6);
        o.i(r0, r6, r2);
        r15[r3] = o.d(r5, r7, r13);
        r2 = o.c(r4, r9);
        goto L8
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        this.table = r0;
        setHashTableMask(r13);
        return r13;
    }

    private void setElement(int r2, E r3) {
        requireElements()[r2] = r3;
    }

    private void setEntry(int r2, int r3) {
        requireEntries()[r2] = r3;
    }

    private void setHashTableMask(int r3) {
        int r4 = 32 - Integer.numberOfLeadingZeros(r3);
        this.metadata = o.d(this.metadata, r4, 31);
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.defaultWriteObject();
        r3.writeInt(size());
        Iterator<E> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.writeObject(r0.next());
        goto L4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean add(@ParametricNullness E r14) {
        if (needsAllocArrays() == false) goto L5;
        allocArrays();
    L5:
        Set<E> r0 = delegateOrNull();
        if (r0 != null) goto L8;
        int[] r1 = requireEntries();
        Object[] r2 = requireElements();
        int r3 = this.size;
        int r4 = r3 + 1;
        int r5 = f0.d(r14);
        int r6 = hashTableMask();
        int r7 = r5 & r6;
        int r8 = o.h(requireTable(), r7);
        if (r8 != 0) goto L14;
        if (r4 <= r6) goto L13;
    L12:
        r6 = resizeTable(r6, o.e(r6), r5, r3);
    L29:
        resizeMeMaybe(r4);
        insertEntry(r3, r14, r5, r6);
        this.size = r4;
        incrementModCount();
        return true;
    L13:
        o.i(requireTable(), r7, r4);
        goto L29
    L14:
        int r9 = o.b(r5, r6);
        int r10 = 0;
    L15:
        int r11 = r8 - 1;
        int r12 = r1[r11];
        if (o.b(r12, r6) == r9) goto L18;
    L20:
        int r13 = o.c(r12, r6);
        r10 = r10 + 1;
        if (r13 == 0) goto L23;
        r8 = r13;
        goto L15
    L23:
        if (r10 >= 9) goto L25;
        if (r4 > r6) goto L12;
        r1[r11] = o.d(r12, r4, r6);
        goto L29
    L25:
        return convertToHashFloodingResistantImplementation().add(r14);
    L18:
        if (com.google.common.base.l.a(r14, r2[r11]) == false) goto L20;
        return false;
    L8:
        return r0.add(r14);
    }

    int adjustAfterRemove(int r1, int r2) {
        return r1 - 1;
    }

    @CanIgnoreReturnValue
    int allocArrays() {
        com.google.common.base.o.w(needsAllocArrays(), "Arrays already allocated");
        int r0 = this.metadata;
        int r1 = o.j(r0);
        this.table = o.a(r1);
        setHashTableMask(r1 - 1);
        this.entries = new int[r0];
        this.elements = new Object[r0];
        return r0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays() == false) goto L5;
        return;
    L5:
        incrementModCount();
        Set<E> r0 = delegateOrNull();
        if (r0 == null) goto L8;
        this.metadata = Ints.e(size(), 3, 1073741823);
        r0.clear();
        this.table = null;
    L9:
        this.size = 0;
        return;
    L8:
        Arrays.fill(requireElements(), 0, this.size, null);
        o.g(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        goto L9
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object r8) {
        if (needsAllocArrays() == false) goto L5;
        return false;
    L5:
        Set<E> r0 = delegateOrNull();
        if (r0 != null) goto L8;
        int r1 = f0.d(r8);
        int r2 = hashTableMask();
        int r3 = o.h(requireTable(), r1 & r2);
        if (r3 != 0) goto L12;
        return false;
    L12:
        int r4 = o.b(r1, r2);
    L13:
        int r5 = r3 - 1;
        int r6 = entry(r5);
        if (o.b(r6, r2) == r4) goto L16;
    L18:
        r3 = o.c(r6, r2);
        if (r3 != 0) goto L13;
        return false;
    L16:
        if (com.google.common.base.l.a(r8, element(r5)) == false) goto L18;
        return true;
    L8:
        return r0.contains(r8);
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    Set<E> convertToHashFloodingResistantImplementation() {
        Set<E> r0 = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int r1 = firstEntryIndex();
    L3:
        if (r1 < 0) goto L5;
        r0.add(element(r1));
        r1 = getSuccessor(r1);
        goto L3
    L5:
        this.table = r0;
        this.entries = null;
        this.elements = null;
        incrementModCount();
        return r0;
    }

    @VisibleForTesting
    @CheckForNull
    Set<E> delegateOrNull() {
        Object r0 = this.table;
        if ((r0 instanceof Set) == true) goto L5;
        return null;
    L5:
        return (Set) r0;
    }

    int firstEntryIndex() {
        if (isEmpty() == false) goto L5;
        return -1;
    L5:
        return 0;
    }

    int getSuccessor(int r2) {
        int r3 = r2 + 1;
        if (r3 < this.size) goto L7;
        return -1;
    L7:
        return r3;
    }

    void incrementModCount() {
        this.metadata += 32;
    }

    void init(int r4) {
        if (r4 < 0) goto L5;
        boolean r1 = true;
    L6:
        com.google.common.base.o.e(r1, "Expected size must be >= 0");
        this.metadata = Ints.e(r4, 1, 1073741823);
        return;
    L5:
        r1 = false;
        goto L6
    }

    void insertEntry(int r2, @ParametricNullness E r3, int r4, int r5) {
        setEntry(r2, o.d(r4, 0, r5));
        setElement(r2, r3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @VisibleForTesting
    boolean isUsingHashFloodingResistance() {
        if (delegateOrNull() == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> r0 = delegateOrNull();
        if (r0 == null) goto L7;
        return r0.iterator();
    L7:
        return new a(this);
    }

    void moveLastEntry(int r8, int r9) {
        Object r0 = requireTable();
        int[] r1 = requireEntries();
        Object[] r2 = requireElements();
        int r3 = size() - 1;
        if (r8 >= r3) goto L11;
        Object r6 = r2[r3];
        r2[r8] = r6;
        r2[r3] = null;
        r1[r8] = r1[r3];
        r1[r3] = 0;
        int r4 = f0.d(r6) & r9;
        int r5 = o.h(r0, r4);
        int r7 = r3 + 1;
        if (r5 != r7) goto L7;
        o.i(r0, r4, r8 + 1);
        return;
    L7:
        int r10 = r5 - 1;
        int r11 = r1[r10];
        int r12 = o.c(r11, r9);
        if (r12 == r7) goto L9;
        r5 = r12;
        goto L7
    L9:
        r1[r10] = o.d(r11, r8 + 1, r9);
        return;
    L11:
        r2[r8] = null;
        r1[r8] = 0;
    }

    @VisibleForTesting
    boolean needsAllocArrays() {
        if (this.table != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object r10) {
        if (needsAllocArrays() == false) goto L5;
        return false;
    L5:
        Set<E> r0 = delegateOrNull();
        if (r0 != null) goto L8;
        int r1 = hashTableMask();
        int r11 = o.f(r10, null, r1, requireTable(), requireEntries(), requireElements(), null);
        if (r11 != (-1)) goto L12;
        return false;
    L12:
        moveLastEntry(r11, r1);
        this.size--;
        incrementModCount();
        return true;
    L8:
        return r0.remove(r10);
    }

    void resizeEntries(int r2) {
        this.entries = Arrays.copyOf(requireEntries(), r2);
        this.elements = Arrays.copyOf(requireElements(), r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> r0 = delegateOrNull();
        if (r0 == null) goto L6;
        return r0.size();
    L6:
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (needsAllocArrays() == true) goto L5;
        Set<E> r0 = delegateOrNull();
        if (r0 == null) goto L10;
        return r0.toArray();
    L10:
        return Arrays.copyOf(requireElements(), this.size);
    L5:
        return new Object[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] r4) {
        if (needsAllocArrays() == true) goto L5;
        Set<E> r0 = delegateOrNull();
        if (r0 == null) goto L12;
        return (T[]) r0.toArray(r4);
    L12:
        return (T[]) m0.h(requireElements(), 0, this.size, r4);
    L5:
        if (r4.length <= 0) goto L7;
        r4[0] = null;
    L7:
        return r4;
    }

    public void trimToSize() {
        if (needsAllocArrays() == false) goto L5;
        return;
    L5:
        Set<E> r0 = delegateOrNull();
        if (r0 == null) goto L9;
        Set<E> r1 = createHashFloodingResistantDelegate(size());
        r1.addAll(r0);
        this.table = r1;
        return;
    L9:
        int r2 = this.size;
        if (r2 >= requireEntries().length) goto L12;
        resizeEntries(r2);
    L12:
        int r3 = o.j(r2);
        int r4 = hashTableMask();
        if (r3 >= r4) goto L16;
        resizeTable(r4, r3, 0, 0);
        return;
    }
}
