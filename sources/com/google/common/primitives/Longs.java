package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.o;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Longs {

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<long[]> {
        private static final /* synthetic */ LexicographicalComparator[] $VALUES = null;
        public static final LexicographicalComparator INSTANCE = null;

        private static /* synthetic */ LexicographicalComparator[] $values() {
            return new LexicographicalComparator[]{INSTANCE};
        }

        static {
            INSTANCE = new LexicographicalComparator("INSTANCE", 0);
            $VALUES = $values();
        }

        private LexicographicalComparator(String r1, int r2) {
            super(r1, r2);
        }

        public static LexicographicalComparator valueOf(String r1) {
            return (LexicographicalComparator) Enum.valueOf(LexicographicalComparator.class, r1);
        }

        public static LexicographicalComparator[] values() {
            return (LexicographicalComparator[]) $VALUES.clone();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(long[] r1, long[] r2) {
            return compare2(r1, r2);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(long[] r7, long[] r8) {
            int r0 = Math.min(r7.length, r8.length);
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L9;
            int r2 = Longs.c(r7[r1], r8[r1]);
            if (r2 != 0) goto L6;
            r1 = r1 + 1;
            goto L3
        L6:
            return r2;
        L9:
            return r7.length - r8.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Longs.lexicographicalComparator()";
        }
    }

    @GwtCompatible
    private static class LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final long[] array;
        final int end;
        final int start;

        LongArrayAsList(long[] r3) {
            this(r3, 0, r3.length);
        }

        LongArrayAsList(long[] r1, int r2, int r3) {
            this.array = r1;
            this.start = r2;
            this.end = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object r5) {
            if ((r5 instanceof Long) == true) goto L5;
        L7:
            return false;
        L5:
            if (Longs.a(this.array, ((Long) r5).longValue(), this.start, this.end) == (-1)) goto L7;
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object r10) {
            if (r10 != this) goto L6;
            return true;
        L6:
            if ((r10 instanceof LongArrayAsList) == false) goto L18;
            LongArrayAsList r11 = (LongArrayAsList) r10;
            int r1 = size();
            if (r11.size() == r1) goto L10;
            return false;
        L10:
            int r2 = 0;
        L11:
            if (r2 >= r1) goto L16;
            if (this.array[this.start + r2] != r11.array[r11.start + r2]) goto L14;
            r2 = r2 + 1;
            goto L11
        L14:
            return false;
        L16:
            return true;
        L18:
            return super.equals(r10);
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int r4) {
            o.n(r4, size());
            return Long.valueOf(this.array[this.start + r4]);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return get(r1);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int r0 = this.start;
            int r1 = 1;
        L4:
            if (r0 >= this.end) goto L6;
            r1 = (r1 * 31) + Longs.e(this.array[r0]);
            r0 = r0 + 1;
            goto L4
        L6:
            return r1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object r5) {
            if ((r5 instanceof Long) == false) goto L8;
            int r6 = Longs.a(this.array, ((Long) r5).longValue(), this.start, this.end);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.start;
        L8:
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@CheckForNull Object r5) {
            if ((r5 instanceof Long) == false) goto L8;
            int r6 = Longs.b(this.array, ((Long) r5).longValue(), this.start, this.end);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.start;
        L8:
            return -1;
        }

        public Long set(int r5, Long r6) {
            o.n(r5, size());
            long[] r0 = this.array;
            int r1 = this.start;
            long r2 = r0[r1 + r5];
            r0[r1 + r5] = ((Long) o.p(r6)).longValue();
            return Long.valueOf(r2);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
            return set(r1, (Long) r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int r4, int r5) {
            o.u(r4, r5, size());
            if (r4 == r5) goto L5;
            long[] r1 = this.array;
            int r2 = this.start;
            return new LongArrayAsList(r1, r4 + r2, r2 + r5);
        L5:
            return Collections.emptyList();
        }

        long[] toLongArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r0 = new StringBuilder(size() * 10);
            r0.append('[');
            r0.append(this.array[this.start]);
            int r1 = this.start;
        L3:
            r1 = r1 + 1;
            if (r1 >= this.end) goto L6;
            r0.append(", ");
            r0.append(this.array[r1]);
            goto L3
        L6:
            r0.append(']');
            return r0.toString();
        }
    }

    private static final class LongConverter extends Converter<String, Long> implements Serializable {
        static final LongConverter INSTANCE = null;
        private static final long serialVersionUID = 1;

        static {
            INSTANCE = new LongConverter();
        }

        private LongConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ String doBackward(Long r1) {
            return doBackward2(r1);
        }

        /* JADX INFO: renamed from: doBackward, reason: avoid collision after fix types in other method */
        protected String doBackward2(Long r1) {
            return r1.toString();
        }

        /* JADX INFO: renamed from: doForward, reason: avoid collision after fix types in other method */
        protected Long doForward2(String r1) {
            return Long.decode(r1);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Long doForward(String r1) {
            return doForward2(r1);
        }

        public String toString() {
            return "Longs.stringConverter()";
        }
    }

    static /* synthetic */ int a(long[] r0, long r1, int r3, int r4) {
        return f(r0, r1, r3, r4);
    }

    static /* synthetic */ int b(long[] r0, long r1, int r3, int r4) {
        return g(r0, r1, r3, r4);
    }

    public static int c(long r1, long r3) {
        if (r1 >= r3) goto L5;
        return -1;
    L5:
        if (r1 <= r3) goto L7;
        return 1;
    L7:
        return 0;
    }

    public static long d(byte r5, byte r6, byte r7, byte r8, byte r9, byte r10, byte r11, byte r12) {
        long r0 = (((long) r5) & 255) << 56;
        return ((((((((((long) r6) & 255) << 48) | r0) | ((((long) r7) & 255) << 40)) | ((((long) r8) & 255) << 32)) | ((((long) r9) & 255) << 24)) | ((((long) r10) & 255) << 16)) | ((((long) r11) & 255) << 8)) | (((long) r12) & 255);
    }

    public static int e(long r2) {
        return (int) (r2 ^ (r2 >>> 32));
    }

    private static int f(long[] r3, long r4, int r6, int r7) {
    L2:
        if (r6 >= r7) goto L7;
        if (r3[r6] == r4) goto L5;
        r6 = r6 + 1;
        goto L2
    L5:
        return r6;
    L7:
        return -1;
    }

    private static int g(long[] r3, long r4, int r6, int r7) {
        int r8 = r7 - 1;
    L3:
        if (r8 < r6) goto L8;
        if (r3[r8] == r4) goto L6;
        r8 = r8 - 1;
        goto L3
    L6:
        return r8;
    L8:
        return -1;
    }

    public static long[] h(Collection<? extends Number> r5) {
        if ((r5 instanceof LongArrayAsList) == true) goto L5;
        Object[] r6 = r5.toArray();
        int r0 = r6.length;
        long[] r1 = new long[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L9;
        r1[r2] = ((Number) o.p(r6[r2])).longValue();
        r2 = r2 + 1;
        goto L7
    L9:
        return r1;
    L5:
        return ((LongArrayAsList) r5).toLongArray();
    }
}
