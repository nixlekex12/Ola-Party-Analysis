package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.o;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtCompatible
public final class UnsignedInts {

    static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<int[]> {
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
        public /* bridge */ /* synthetic */ int compare(int[] r1, int[] r2) {
            return compare2(r1, r2);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(int[] r5, int[] r6) {
            int r0 = Math.min(r5.length, r6.length);
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L10;
            int r2 = r5[r1];
            int r3 = r6[r1];
            if (r2 != r3) goto L7;
            r1 = r1 + 1;
            goto L3
        L7:
            return UnsignedInts.a(r2, r3);
        L10:
            return r5.length - r6.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }
    }

    public static int a(int r0, int r1) {
        return Ints.d(c(r0), c(r1));
    }

    public static int b(int r2, int r3) {
        return (int) (f(r2) / f(r3));
    }

    static int c(int r1) {
        return r1 ^ Integer.MIN_VALUE;
    }

    @CanIgnoreReturnValue
    public static int d(String r5, int r6) {
        o.p(r5);
        long r0 = Long.parseLong(r5, r6);
        if ((4294967295L & r0) == r0) goto L5;
        StringBuilder r2 = new StringBuilder(String.valueOf(r5).length() + 69);
        r2.append("Input ");
        r2.append(r5);
        r2.append(" in base ");
        r2.append(r6);
        r2.append(" is not in the range of an unsigned integer");
        throw new NumberFormatException(r2.toString());
    L5:
        return (int) r0;
    }

    public static int e(int r2, int r3) {
        return (int) (f(r2) % f(r3));
    }

    public static long f(int r4) {
        return ((long) r4) & 4294967295L;
    }

    public static String g(int r4, int r5) {
        return Long.toString(((long) r4) & 4294967295L, r5);
    }
}
