package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Converter;
import com.google.common.base.o;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Doubles extends a {

    @GwtIncompatible
    static final Pattern a = null;

    @GwtCompatible
    private static class DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        final double[] array;
        final int end;
        final int start;

        DoubleArrayAsList(double[] r3) {
            this(r3, 0, r3.length);
        }

        DoubleArrayAsList(double[] r1, int r2, int r3) {
            this.array = r1;
            this.start = r2;
            this.end = r3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@CheckForNull Object r5) {
            if ((r5 instanceof Double) == true) goto L5;
        L7:
            return false;
        L5:
            if (Doubles.a(this.array, ((Double) r5).doubleValue(), this.start, this.end) == (-1)) goto L7;
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object r10) {
            if (r10 != this) goto L6;
            return true;
        L6:
            if ((r10 instanceof DoubleArrayAsList) == false) goto L18;
            DoubleArrayAsList r11 = (DoubleArrayAsList) r10;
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
        public Double get(int r4) {
            o.n(r4, size());
            return Double.valueOf(this.array[this.start + r4]);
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
            r1 = (r1 * 31) + Doubles.d(this.array[r0]);
            r0 = r0 + 1;
            goto L4
        L6:
            return r1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@CheckForNull Object r5) {
            if ((r5 instanceof Double) == false) goto L8;
            int r6 = Doubles.a(this.array, ((Double) r5).doubleValue(), this.start, this.end);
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
            if ((r5 instanceof Double) == false) goto L8;
            int r6 = Doubles.b(this.array, ((Double) r5).doubleValue(), this.start, this.end);
            if (r6 >= 0) goto L7;
            return -1;
        L7:
            return r6 - this.start;
        L8:
            return -1;
        }

        public Double set(int r5, Double r6) {
            o.n(r5, size());
            double[] r0 = this.array;
            int r1 = this.start;
            double r2 = r0[r1 + r5];
            r0[r1 + r5] = ((Double) o.p(r6)).doubleValue();
            return Double.valueOf(r2);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* bridge */ /* synthetic */ Object set(int r1, Object r2) {
            return set(r1, (Double) r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int r4, int r5) {
            o.u(r4, r5, size());
            if (r4 == r5) goto L5;
            double[] r1 = this.array;
            int r2 = this.start;
            return new DoubleArrayAsList(r1, r4 + r2, r2 + r5);
        L5:
            return Collections.emptyList();
        }

        double[] toDoubleArray() {
            return Arrays.copyOfRange(this.array, this.start, this.end);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder r0 = new StringBuilder(size() * 12);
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

    private static final class DoubleConverter extends Converter<String, Double> implements Serializable {
        static final DoubleConverter INSTANCE = null;
        private static final long serialVersionUID = 1;

        static {
            INSTANCE = new DoubleConverter();
        }

        private DoubleConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ String doBackward(Double r1) {
            return doBackward2(r1);
        }

        /* JADX INFO: renamed from: doBackward, reason: avoid collision after fix types in other method */
        protected String doBackward2(Double r1) {
            return r1.toString();
        }

        /* JADX INFO: renamed from: doForward, reason: avoid collision after fix types in other method */
        protected Double doForward2(String r1) {
            return Double.valueOf(r1);
        }

        @Override // com.google.common.base.Converter
        protected /* bridge */ /* synthetic */ Double doForward(String r1) {
            return doForward2(r1);
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }
    }

    private static final enum LexicographicalComparator extends Enum<LexicographicalComparator> implements Comparator<double[]> {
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
        public /* bridge */ /* synthetic */ int compare(double[] r1, double[] r2) {
            return compare2(r1, r2);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(double[] r7, double[] r8) {
            int r0 = Math.min(r7.length, r8.length);
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L9;
            int r2 = Double.compare(r7[r1], r8[r1]);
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
            return "Doubles.lexicographicalComparator()";
        }
    }

    static {
        a = c();
    }

    static /* synthetic */ int a(double[] r0, double r1, int r3, int r4) {
        return e(r0, r1, r3, r4);
    }

    static /* synthetic */ int b(double[] r0, double r1, int r3, int r4) {
        return g(r0, r1, r3, r4);
    }

    @GwtIncompatible
    private static Pattern c() {
        String r0 = "(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)".concat("(?:[eE][+-]?\\d+#)?[fFdD]?");
        StringBuilder r3 = new StringBuilder("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)".length() + 25);
        r3.append("0[xX]");
        r3.append("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)");
        r3.append("[pP][+-]?\\d+#[fFdD]?");
        String r1 = r3.toString();
        StringBuilder r4 = new StringBuilder((String.valueOf(r0).length() + 23) + String.valueOf(r1).length());
        r4.append("[+-]?(?:NaN|Infinity|");
        r4.append(r0);
        r4.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        r4.append(r1);
        r4.append(")");
        return Pattern.compile(r4.toString().replace("#", "+"));
    }

    public static int d(double r0) {
        return Double.valueOf(r0).hashCode();
    }

    private static int e(double[] r3, double r4, int r6, int r7) {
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

    public static boolean f(double r3) {
        if (Double.NEGATIVE_INFINITY < r3) goto L5;
    L7:
        return false;
    L5:
        if (r3 >= Double.POSITIVE_INFINITY) goto L7;
        return true;
    }

    private static int g(double[] r3, double r4, int r6, int r7) {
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

    public static double[] h(Collection<? extends Number> r5) {
        if ((r5 instanceof DoubleArrayAsList) == true) goto L5;
        Object[] r6 = r5.toArray();
        int r0 = r6.length;
        double[] r1 = new double[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L9;
        r1[r2] = ((Number) o.p(r6[r2])).doubleValue();
        r2 = r2 + 1;
        goto L7
    L9:
        return r1;
    L5:
        return ((DoubleArrayAsList) r5).toDoubleArray();
    }
}
