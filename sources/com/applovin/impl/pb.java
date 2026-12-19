package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class pb {

    private static class a extends AbstractList implements RandomAccess, Serializable {
        final int[] a;
        final int b;
        final int c;

        a(int[] r3) {
            this(r3, 0, r3.length);
        }

        a(int[] r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        int[] a() {
            return Arrays.copyOfRange(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object r4) {
            if ((r4 instanceof Integer) == true) goto L5;
        L7:
            return false;
        L5:
            if (pb.a(this.a, ((Integer) r4).intValue(), this.b, this.c) == (-1)) goto L7;
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == false) goto L18;
            a r9 = (a) r8;
            int r1 = size();
            if (r9.size() == r1) goto L10;
            return false;
        L10:
            int r2 = 0;
        L11:
            if (r2 >= r1) goto L16;
            if (this.a[this.b + r2] != r9.a[r9.b + r2]) goto L14;
            r2 = r2 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r8);
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int r3) {
            Preconditions.checkElementIndex(r3, size());
            return Integer.valueOf(this.a[this.b + r3]);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r0 = this.b;
            int r1 = 1;
        L4:
            if (r0 >= this.c) goto L6;
            r1 = (r1 * 31) + pb.a(this.a[r0]);
            r0 = r0 + 1;
            goto L4
        L6:
            return r1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object r4) {
            if ((r4 instanceof Integer) == false) goto L8;
            int r5 = pb.a(this.a, ((Integer) r4).intValue(), this.b, this.c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.b;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object r4) {
            if ((r4 instanceof Integer) == false) goto L8;
            int r5 = pb.b(this.a, ((Integer) r4).intValue(), this.b, this.c);
            if (r5 >= 0) goto L7;
            return -1;
        L7:
            return r5 - this.b;
        L8:
            return -1;
        }

        public Integer set(int r3, Integer r4) {
            Preconditions.checkElementIndex(r3, size());
            int[] r0 = this.a;
            int r1 = this.b + r3;
            int r5 = r0[r1];
            r0[r1] = ((Integer) Preconditions.checkNotNull(r4)).intValue();
            return Integer.valueOf(r5);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
            return set(r1, (Integer) r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c - this.b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int r4, int r5) {
            Preconditions.checkPositionIndexes(r4, r5, size());
            if (r4 == r5) goto L5;
            int[] r1 = this.a;
            int r2 = this.b;
            return new a(r1, r4 + r2, r2 + r5);
        L5:
            return Collections.emptyList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r0 = new StringBuilder(size() * 5);
            r0.append('[');
            r0.append(this.a[this.b]);
            int r1 = this.b;
        L3:
            r1 = r1 + 1;
            if (r1 >= this.c) goto L6;
            r0.append(", ");
            r0.append(this.a[r1]);
            goto L3
        L6:
            r0.append(']');
            return r0.toString();
        }
    }

    public static int a(int r0) {
        return r0;
    }

    public static int a(int r0, int r1) {
        if (r0 >= r1) goto L4;
        return -1;
    L4:
        if (r0 <= r1) goto L6;
        return 1;
    L6:
        return 0;
    }

    public static int a(long r4) {
        int r0 = (int) r4;
        if (r0 != r4) goto L5;
        boolean r1 = true;
    L6:
        Preconditions.checkArgument(r1, "Out of range: %s", r4);
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    static /* synthetic */ int a(int[] r0, int r1, int r2, int r3) {
        return c(r0, r1, r2, r3);
    }

    public static List a(int... r1) {
        if (r1.length != 0) goto L7;
        return Collections.emptyList();
    L7:
        return new a(r1);
    }

    public static int[] a(Collection r4) {
        if ((r4 instanceof a) == true) goto L5;
        Object[] r5 = r4.toArray();
        int r0 = r5.length;
        int[] r1 = new int[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L9;
        r1[r2] = ((Number) Preconditions.checkNotNull(r5[r2])).intValue();
        r2 = r2 + 1;
        goto L7
    L9:
        return r1;
    L5:
        return ((a) r4).a();
    }

    static /* synthetic */ int b(int[] r0, int r1, int r2, int r3) {
        return d(r0, r1, r2, r3);
    }

    private static int c(int[] r1, int r2, int r3, int r4) {
    L2:
        if (r3 >= r4) goto L7;
        if (r1[r3] == r2) goto L5;
        r3 = r3 + 1;
        goto L2
    L5:
        return r3;
    L7:
        return -1;
    }

    private static int d(int[] r1, int r2, int r3, int r4) {
        int r5 = r4 - 1;
    L3:
        if (r5 < r3) goto L8;
        if (r1[r5] == r2) goto L6;
        r5 = r5 - 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }
}
