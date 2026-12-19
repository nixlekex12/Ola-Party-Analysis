package com.google.protobuf.nano;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Cloneable {
    private static final e DELETED = null;
    private e[] mData;
    private int[] mFieldNumbers;
    private boolean mGarbage;
    private int mSize;

    static {
        DELETED = new e();
    }

    d() {
        this(10);
    }

    d(int r2) {
        int r3 = idealIntArraySize(r2);
        this.mFieldNumbers = new int[r3];
        this.mData = new e[r3];
        this.mSize = 0;
    }

    private boolean arrayEquals(int[] r5, int[] r6, int r7) {
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L8;
        if (r5[r1] != r6[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private boolean arrayEquals(e[] r5, e[] r6, int r7) {
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L8;
        if (r5[r1].equals(r6[r1]) == false) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private int binarySearch(int r5) {
        int r0 = this.mSize - 1;
        int r1 = 0;
    L3:
        if (r1 > r0) goto L11;
        int r2 = (r1 + r0) >>> 1;
        int r3 = this.mFieldNumbers[r2];
        if (r3 < r5) goto L6;
        if (r3 <= r5) goto L9;
        r0 = r2 - 1;
        goto L3
    L9:
        return r2;
    L6:
        r1 = r2 + 1;
        goto L3
    L11:
        return ~r1;
    }

    private void gc() {
        int r0 = this.mSize;
        int[] r1 = this.mFieldNumbers;
        e[] r2 = this.mData;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r0) goto L10;
        e r6 = r2[r4];
        if (r6 == DELETED) goto L9;
        if (r4 == r5) goto L8;
        r1[r5] = r1[r4];
        r2[r5] = r6;
        r2[r4] = null;
    L8:
        r5 = r5 + 1;
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        this.mGarbage = false;
        this.mSize = r5;
    }

    private int idealByteArraySize(int r3) {
        int r0 = 4;
    L4:
        if (r0 >= 32) goto L9;
        int r1 = (1 << r0) - 12;
        if (r3 <= r1) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r1;
    L9:
        return r3;
    }

    private int idealIntArraySize(int r1) {
        return idealByteArraySize(r1 * 4) / 4;
    }

    public final d clone() {
        int r0 = size();
        d r1 = new d(r0);
        int r4 = 0;
        System.arraycopy(this.mFieldNumbers, 0, r1.mFieldNumbers, 0, r0);
    L3:
        if (r4 >= r0) goto L8;
        e r2 = this.mData[r4];
        if (r2 == null) goto L7;
        r1.mData[r4] = r2.clone();
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        r1.mSize = r0;
        return r1;
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m24clone() throws CloneNotSupportedException {
        return clone();
    }

    e dataAt(int r2) {
        if (this.mGarbage == false) goto L6;
        gc();
    L6:
        return this.mData[r2];
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof d) == true) goto L8;
        return false;
    L8:
        d r7 = (d) r6;
        if (size() == r7.size()) goto L12;
        return false;
    L12:
        if (arrayEquals(this.mFieldNumbers, r7.mFieldNumbers, this.mSize) == true) goto L14;
    L16:
        return false;
    L14:
        if (arrayEquals(this.mData, r7.mData, this.mSize) == false) goto L16;
        return true;
    }

    e get(int r2) {
        int r3 = binarySearch(r2);
        if (r3 < 0) goto L8;
        e r4 = this.mData[r3];
        if (r4 == DELETED) goto L10;
        return r4;
    L10:
        return null;
    L8:
        return null;
    }

    public int hashCode() {
        if (this.mGarbage == false) goto L5;
        gc();
    L5:
        int r0 = 17;
        int r1 = 0;
    L7:
        if (r1 >= this.mSize) goto L9;
        r0 = (((r0 * 31) + this.mFieldNumbers[r1]) * 31) + this.mData[r1].hashCode();
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    }

    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    void put(int r7, e r8) {
        int r0 = binarySearch(r7);
        if (r0 < 0) goto L5;
        this.mData[r0] = r8;
        return;
    L5:
        int r1 = ~r0;
        int r2 = this.mSize;
        if (r1 >= r2) goto L12;
        e[] r3 = this.mData;
        if (r3[r1] != DELETED) goto L12;
        this.mFieldNumbers[r1] = r7;
        r3[r1] = r8;
        return;
    L12:
        if (this.mGarbage == true) goto L14;
    L16:
        int r4 = this.mSize;
        if (r4 < this.mFieldNumbers.length) goto L19;
        int r5 = idealIntArraySize(r4 + 1);
        int[] r6 = new int[r5];
        e[] r9 = new e[r5];
        int[] r10 = this.mFieldNumbers;
        System.arraycopy(r10, 0, r6, 0, r10.length);
        e[] r11 = this.mData;
        System.arraycopy(r11, 0, r9, 0, r11.length);
        this.mFieldNumbers = r6;
        this.mData = r9;
    L19:
        int r12 = this.mSize;
        if ((r12 - r1) == 0) goto L22;
        int[] r13 = this.mFieldNumbers;
        int r14 = r1 + 1;
        System.arraycopy(r13, r1, r13, r14, r12 - r1);
        e[] r15 = this.mData;
        System.arraycopy(r15, r1, r15, r14, this.mSize - r1);
    L22:
        this.mFieldNumbers[r1] = r7;
        this.mData[r1] = r8;
        this.mSize++;
        return;
    L14:
        if (r2 < this.mFieldNumbers.length) goto L16;
        gc();
        r1 = ~binarySearch(r7);
        goto L16
    }

    void remove(int r4) {
        int r5 = binarySearch(r4);
        if (r5 < 0) goto L8;
        e[] r0 = this.mData;
        e r1 = r0[r5];
        e r2 = DELETED;
        if (r1 == r2) goto L9;
        r0[r5] = r2;
        this.mGarbage = true;
        return;
    L9:
        return;
    }

    int size() {
        if (this.mGarbage == false) goto L6;
        gc();
    L6:
        return this.mSize;
    }
}
