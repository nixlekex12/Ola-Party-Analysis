package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class u extends c<Float> implements x.f, RandomAccess, w0 {
    private static final u EMPTY_LIST = null;
    private float[] array;
    private int size;

    static {
        u r0 = new u(new float[0], 0);
        EMPTY_LIST = r0;
        r0.makeImmutable();
    }

    u() {
        this(new float[10], 0);
    }

    private u(float[] r1, int r2) {
        this.array = r1;
        this.size = r2;
    }

    private void addFloat(int r5, float r6) {
        ensureIsMutable();
        if (r5 < 0) goto L13;
        int r0 = this.size;
        if (r5 > r0) goto L13;
        float[] r1 = this.array;
        if (r0 >= r1.length) goto L9;
        System.arraycopy(r1, r5, r1, r5 + 1, r0 - r5);
    L10:
        this.array[r5] = r6;
        this.size++;
        ((AbstractList) this).modCount++;
        return;
    L9:
        float[] r2 = new float[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r5);
        System.arraycopy(this.array, r5, r2, r5 + 1, this.size - r5);
        this.array = r2;
    L13:
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(r5));
    }

    public static u emptyList() {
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

    public void add(int r1, Float r2) {
        addFloat(r1, r2.floatValue());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, Object r2) {
        add(r1, (Float) r2);
    }

    public boolean add(Float r1) {
        addFloat(r1.floatValue());
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object r1) {
        return add((Float) r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> r6) {
        ensureIsMutable();
        x.checkNotNull(r6);
        if ((r6 instanceof u) == false) goto L5;
        u r7 = (u) r6;
        int r0 = r7.size;
        if (r0 != 0) goto L9;
        return false;
    L9:
        int r3 = this.size;
        if ((Integer.MAX_VALUE - r3) < r0) goto L17;
        int r4 = r3 + r0;
        float[] r1 = this.array;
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

    @Override // com.google.protobuf.x.f
    public void addFloat(float r5) {
        ensureIsMutable();
        int r0 = this.size;
        float[] r1 = this.array;
        if (r0 != r1.length) goto L5;
        float[] r2 = new float[((r0 * 3) / 2) + 1];
        System.arraycopy(r1, 0, r2, 0, r0);
        this.array = r2;
    L5:
        float[] r3 = this.array;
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
    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof u) == false) goto L8;
        u r7 = (u) r6;
        if (this.size == r7.size) goto L12;
        return false;
    L12:
        float[] r8 = r7.array;
        int r1 = 0;
    L14:
        if (r1 >= this.size) goto L19;
        if (Float.floatToIntBits(this.array[r1]) != Float.floatToIntBits(r8[r1])) goto L17;
        r1 = r1 + 1;
        goto L14
    L17:
        return false;
    L19:
        return true;
    L8:
        return super.equals(r6);
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int r1) {
        return Float.valueOf(getFloat(r1));
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    @Override // com.google.protobuf.x.f
    public float getFloat(int r2) {
        ensureIndexInRange(r2);
        return this.array[r2];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int r0 = 1;
        int r1 = 0;
    L4:
        if (r1 >= this.size) goto L6;
        r0 = (r0 * 31) + Float.floatToIntBits(this.array[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object r5) {
        if ((r5 instanceof Float) == true) goto L5;
        return -1;
    L5:
        float r6 = ((Float) r5).floatValue();
        int r0 = size();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (this.array[r2] == r6) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return r2;
    L11:
        return -1;
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public x.f mutableCopyWithCapacity(int r3) {
        if (r3 < this.size) goto L7;
        return new u(Arrays.copyOf(this.array, r3), this.size);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, com.google.protobuf.x.i
    public /* bridge */ /* synthetic */ x.i mutableCopyWithCapacity(int r1) {
        return mutableCopyWithCapacity(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public Float remove(int r5) {
        ensureIsMutable();
        ensureIndexInRange(r5);
        float[] r0 = this.array;
        float r1 = r0[r5];
        int r2 = this.size;
        if (r5 >= (r2 - 1)) goto L5;
        System.arraycopy(r0, r5 + 1, r0, r5, (r2 - r5) - 1);
    L5:
        this.size--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(r1);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r1) {
        return remove(r1);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int r3, int r4) {
        ensureIsMutable();
        if (r4 < r3) goto L7;
        float[] r0 = this.array;
        System.arraycopy(r0, r4, r0, r3, this.size - r4);
        this.size -= r4 - r3;
        ((AbstractList) this).modCount++;
        return;
    L7:
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Float set(int r1, Float r2) {
        return Float.valueOf(setFloat(r1, r2.floatValue()));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
        return set(r1, (Float) r2);
    }

    @Override // com.google.protobuf.x.f
    public float setFloat(int r3, float r4) {
        ensureIsMutable();
        ensureIndexInRange(r3);
        float[] r0 = this.array;
        float r1 = r0[r3];
        r0[r3] = r4;
        return r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }
}
