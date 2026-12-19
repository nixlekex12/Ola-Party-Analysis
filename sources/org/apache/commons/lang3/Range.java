package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public final class Range<T> implements Serializable {
    private static final long serialVersionUID = 1;
    private final Comparator<T> comparator;
    private transient int hashCode;
    private final T maximum;
    private final T minimum;
    private transient String toString;

    private static final enum ComparableComparator extends Enum<ComparableComparator> implements Comparator {
        private static final /* synthetic */ ComparableComparator[] $VALUES = null;
        public static final ComparableComparator INSTANCE = null;

        static {
            ComparableComparator r0 = new ComparableComparator("INSTANCE", 0);
            INSTANCE = r0;
            $VALUES = new ComparableComparator[]{r0};
        }

        private ComparableComparator(String r1, int r2) {
            super(r1, r2);
        }

        public static ComparableComparator valueOf(String r1) {
            return (ComparableComparator) Enum.valueOf(ComparableComparator.class, r1);
        }

        public static ComparableComparator[] values() {
            return (ComparableComparator[]) $VALUES.clone();
        }

        @Override // java.util.Comparator
        public int compare(Object r1, Object r2) {
            return ((Comparable) r1).compareTo(r2);
        }
    }

    private Range(T r3, T r4, Comparator<T> r5) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L13;
        if (r5 != null) goto L7;
        r5 = ComparableComparator.INSTANCE;
    L7:
        this.comparator = r5;
        if (this.comparator.compare(r3, r4) >= 1) goto L10;
        this.minimum = r3;
        this.maximum = r4;
        return;
    L10:
        this.minimum = r4;
        this.maximum = r3;
        return;
    L13:
        throw new IllegalArgumentException("Elements in a range must not be null: element1=" + r3 + ", element2=" + r4);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<TT;>;>(TT;TT;)Lorg/apache/commons/lang3/Range<TT;>; */
    public static Range between(Comparable r1, Comparable r2) {
        return between(r1, r2, null);
    }

    public static <T> Range<T> between(T r1, T r2, Comparator<T> r3) {
        return new Range(r1, r2, r3);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<TT;>;>(TT;)Lorg/apache/commons/lang3/Range<TT;>; */
    public static Range is(Comparable r1) {
        return between(r1, r1, null);
    }

    public static <T> Range<T> is(T r0, Comparator<T> r1) {
        return between(r0, r0, r1);
    }

    public boolean contains(T r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this.comparator.compare(r5, this.minimum) > (-1)) goto L8;
        return false;
    L8:
        if (this.comparator.compare(r5, this.maximum) >= 1) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean containsRange(Range<T> r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (contains(r3.minimum) == true) goto L8;
        return false;
    L8:
        if (contains(r3.maximum) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int elementCompareTo(T r2) {
        if (r2 == null) goto L14;
        if (isAfter(r2) == false) goto L8;
        return -1;
    L8:
        if (isBefore(r2) == false) goto L11;
        return 1;
    L11:
        return 0;
    L14:
        throw new NullPointerException("Element is null");
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (r5.getClass() != Range.class) goto L17;
        Range r6 = (Range) r5;
        if (this.minimum.equals(r6.minimum) == true) goto L13;
    L15:
        return false;
    L13:
        if (this.maximum.equals(r6.maximum) == false) goto L15;
        return true;
    }

    public Comparator<T> getComparator() {
        return this.comparator;
    }

    public T getMaximum() {
        return this.maximum;
    }

    public T getMinimum() {
        return this.minimum;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = ((((629 + Range.class.hashCode()) * 37) + this.minimum.hashCode()) * 37) + this.maximum.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    public Range<T> intersectionWith(Range<T> r5) {
        if (isOverlappedBy(r5) == false) goto L18;
        if (equals(r5) == false) goto L8;
        return this;
    L8:
        if (getComparator().compare(this.minimum, r5.minimum) >= 0) goto L10;
        T r0 = r5.minimum;
    L12:
        if (getComparator().compare(this.maximum, r5.maximum) >= 0) goto L14;
        T r6 = this.maximum;
    L16:
        return between(r0, r6, getComparator());
    L14:
        r6 = r5.maximum;
        goto L16
    L10:
        r0 = this.minimum;
        goto L12
    L18:
        throw new IllegalArgumentException(String.format("Cannot calculate intersection with non-overlapping range %s", new Object[]{r5}));
    }

    public boolean isAfter(T r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.comparator.compare(r4, this.minimum) >= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isAfterRange(Range<T> r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return isAfter(r1.maximum);
    }

    public boolean isBefore(T r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.comparator.compare(r4, this.maximum) <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isBeforeRange(Range<T> r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return isBefore(r1.minimum);
    }

    public boolean isEndedBy(T r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.comparator.compare(r4, this.maximum) != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isNaturalOrdering() {
        if (this.comparator != ComparableComparator.INSTANCE) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isOverlappedBy(Range<T> r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.contains(this.minimum) == false) goto L8;
    L11:
        return true;
    L8:
        if (r3.contains(this.maximum) == true) goto L11;
        if (contains(r3.minimum) == true) goto L11;
        return false;
    }

    public boolean isStartedBy(T r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.comparator.compare(r4, this.minimum) != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public String toString() {
        String r0 = this.toString;
        if (r0 != null) goto L6;
        StringBuilder r1 = new StringBuilder(32);
        r1.append('[');
        r1.append(this.minimum);
        r1.append("..");
        r1.append(this.maximum);
        r1.append(']');
        String r2 = r1.toString();
        this.toString = r2;
        return r2;
    L6:
        return r0;
    }

    public String toString(String r4) {
        return String.format(r4, new Object[]{this.minimum, this.maximum, this.comparator});
    }
}
