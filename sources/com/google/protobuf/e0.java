package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class e0 extends c<Long> implements x.h, RandomAccess, w0 {
    private static final e0 EMPTY_LIST = null;
    private long[] array;
    private int size;

    static {
        e0 r0 = new e0(new long[0], 0);
        EMPTY_LIST = r0;
        r0.makeImmutable();
    }

    e0() {
        this(new long[10], 0);
    }

    private e0(long[] r1, int r2) {
        this.array = r1;
        this.size = r2;
    }

    private void addLong(int r5, long r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r0 = this.size;
        if (r5 > r0) goto L13;
        long[] r1 = this.array;
        if (r0 >= r1.length) goto L9;
        System.arraycopy(r1, r5, r1, r5 + 1, r0 - r5);
    L10:
        this.array[r5] = r6;
        this.size++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        long[] r2 = new long[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r5);
        System.arraycopy(this.array, r5, r2, r5 + 1, this.size - r5);
        this.array = r2;
    L13:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r5));
    }

    public static e0 emptyList() {
        return EMPTY_LIST;
    }

    private void ensureIndexInRange(int r2) {
        if (r2 < 0) goto L7;
        if (r2 >= this.size) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r2));
    }

    private String makeOutOfBoundsExceptionMessage(int r3) {
        return "Index:" + r3 + ", Size:" + this.size;
    }

    public void add(int r3, Long r4) {
        addLong(r3, r4.longValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
        add(r1, (Long) r2);
    }

    public boolean add(Long r3) {
        addLong(r3.longValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return add((Long) r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> r6) {
        ensureIsMutable();
        x.checkNotNull(r6);
        if ((r6 instanceof e0) == false) goto L5;
        e0 r7 = (e0) r6;
        int r0 = r7.size;
        if (r0 != 0) goto L9;
        return false;
    L9:
        int r3 = this.size;
        if ((Integer.MAX_VALUE - r3) < r0) goto L17;
        int r4 = r3 + r0;
        long[] r1 = this.array;
        if (r4 <= r1.length) goto L14;
        this.array = Arrays.copyOf(r1, r4);
    L14:
        System.arraycopy(r7.array, 0, this.array, this.size, r7.size);
        this.size = r4;
        ((AbstractList) this).modCount++;
        return true;
    L17:
        throw new OutOfMemoryError();
    L5:
        return super.addAll(r6);
    }

    @Override // com.google.protobuf.x.h
    public void addLong(long r5) {
        ensureIsMutable();
        int r0 = this.size;
        long[] r1 = this.array;
        if (r0 != r1.length) goto L5;
        long[] r2 = new long[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r0);
        this.array = r2;
    L5:
        long[] r3 = this.array;
        int r4 = this.size;
        this.size = r4 + 1;
        r3[r4] = r5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r2) {
        if (indexOf(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if ((r9 instanceof e0) == false) goto L8;
        e0 r10 = (e0) r9;
        if (this.size == r10.size) goto L12;
        return false;
    L12:
        long[] r11 = r10.array;
        int r1 = 0;
    L14:
        if (r1 >= this.size) goto L19;
        if (this.array[r1] != r11[r1]) goto L17;
        r1 = r1 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r9);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int r3) {
        return Long.valueOf(getLong(r3));
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    @Override // com.google.protobuf.x.h
    public long getLong(int r4) {
        ensureIndexInRange(r4);
        return this.array[r4];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.size) goto L6;
        r0 = (r0 * 31) + x.hashLong(this.array[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r8) {
        if ((r8 instanceof Long) == true) goto L5;
        return -1;
    L5:
        long r2 = ((Long) r8).longValue();
        int r9 = size();
        int r0 = 0;
    L6:
        if (r0 >= r9) goto L11;
        if (this.array[r0] == r2) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return r0;
    L11:
        return -1;
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public x.h mutableCopyWithCapacity(int r3) {
        if (r3 < this.size) goto L7;
        return new e0(Arrays.copyOf(this.array, r3), this.size);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public /* bridge */ /* synthetic */ x.i mutableCopyWithCapacity(int r1) {
        return mutableCopyWithCapacity(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public Long remove(int r6) {
        ensureIsMutable();
        ensureIndexInRange(r6);
        long[] r0 = this.array;
        long r1 = r0[r6];
        int r3 = this.size;
        if (r6 >= (r3 - 1)) goto L5;
        System.arraycopy(r0, r6 + 1, r0, r6, (r3 - r6) - 1);
    L5:
        this.size--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r1) {
        return remove(r1);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        ensureIsMutable();
        if (r4 < r3) goto L7;
        long[] r0 = this.array;
        System.arraycopy(r0, r4, r0, r3, this.size - r4);
        this.size -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Long set(int r3, Long r4) {
        return Long.valueOf(setLong(r3, r4.longValue()));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
        return set(r1, (Long) r2);
    }

    @Override // com.google.protobuf.x.h
    public long setLong(int r4, long r5) {
        ensureIsMutable();
        ensureIndexInRange(r4);
        long[] r0 = this.array;
        long r1 = r0[r4];
        r0[r4] = r5;
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }
}
