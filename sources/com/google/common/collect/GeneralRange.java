package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Comparator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class GeneralRange<T> implements Serializable {
    private final Comparator<? super T> comparator;
    private final boolean hasLowerBound;
    private final boolean hasUpperBound;
    private final BoundType lowerBoundType;

    @CheckForNull
    private final T lowerEndpoint;

    @CheckForNull
    private transient GeneralRange<T> reverse;
    private final BoundType upperBoundType;

    @CheckForNull
    private final T upperEndpoint;

    private GeneralRange(Comparator<? super T> r3, boolean r4, @CheckForNull T r5, BoundType r6, boolean r7, @CheckForNull T r8, BoundType r9) {
        this.comparator = (Comparator) com.google.common.base.o.p(r3);
        this.hasLowerBound = r4;
        this.hasUpperBound = r7;
        this.lowerEndpoint = r5;
        this.lowerBoundType = (BoundType) com.google.common.base.o.p(r6);
        this.upperEndpoint = r8;
        this.upperBoundType = (BoundType) com.google.common.base.o.p(r9);
        if (r4 == false) goto L5;
        r3.compare((Object) l0.a(r5), (Object) l0.a(r5));
    L5:
        if (r7 == false) goto L7;
        r3.compare((Object) l0.a(r8), (Object) l0.a(r8));
    L7:
        if (r4 == false) goto L22;
        if (r7 == false) goto L23;
        int r10 = r3.compare((Object) l0.a(r5), (Object) l0.a(r8));
        boolean r11 = true;
        if (r10 > 0) goto L12;
        boolean r0 = true;
    L13:
        com.google.common.base.o.l(r0, "lowerEndpoint (%s) > upperEndpoint (%s)", r5, r8);
        if (r10 != 0) goto L24;
        BoundType r12 = BoundType.OPEN;
        if (r6 != r12) goto L20;
        if (r9 != r12) goto L20;
        r11 = false;
    L20:
        com.google.common.base.o.d(r11);
        return;
    L24:
        return;
    L12:
        r0 = false;
        goto L13
    L23:
        return;
    }

    static <T> GeneralRange<T> all(Comparator<? super T> r9) {
        BoundType r7 = BoundType.OPEN;
        return new GeneralRange(r9, false, null, r7, false, null, r7);
    }

    static <T> GeneralRange<T> downTo(Comparator<? super T> r9, @ParametricNullness T r10, BoundType r11) {
        return new GeneralRange(r9, true, r10, r11, false, null, BoundType.OPEN);
    }

    static <T extends Comparable> GeneralRange<T> from(Range<T> r10) {
        Comparable r1 = null;
        if (r10.hasLowerBound() == false) goto L5;
        Comparable r5 = r10.lowerEndpoint();
    L7:
        if (r10.hasLowerBound() == false) goto L9;
        BoundType r0 = r10.lowerBoundType();
    L10:
        BoundType r6 = r0;
        if (r10.hasUpperBound() == false) goto L13;
        r1 = r10.upperEndpoint();
    L13:
        Comparable r8 = r1;
        if (r10.hasUpperBound() == false) goto L16;
        BoundType r2 = r10.upperBoundType();
    L18:
        return new GeneralRange(Ordering.natural(), r10.hasLowerBound(), r5, r6, r10.hasUpperBound(), r8, r2);
    L16:
        r2 = BoundType.OPEN;
        goto L18
    L9:
        r0 = BoundType.OPEN;
        goto L10
    L5:
        r5 = null;
        goto L7
    }

    static <T> GeneralRange<T> range(Comparator<? super T> r9, @ParametricNullness T r10, BoundType r11, @ParametricNullness T r12, BoundType r13) {
        return new GeneralRange(r9, true, r10, r11, true, r12, r13);
    }

    static <T> GeneralRange<T> upTo(Comparator<? super T> r9, @ParametricNullness T r10, BoundType r11) {
        return new GeneralRange(r9, false, null, BoundType.OPEN, true, r10, r11);
    }

    Comparator<? super T> comparator() {
        return this.comparator;
    }

    boolean contains(@ParametricNullness T r2) {
        if (tooLow(r2) == false) goto L5;
    L7:
        return false;
    L5:
        if (tooHigh(r2) == true) goto L7;
        return true;
    }

    public boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof GeneralRange) == false) goto L20;
        GeneralRange r5 = (GeneralRange) r4;
        if (this.comparator.equals(r5.comparator) == true) goto L7;
        return false;
    L7:
        if (this.hasLowerBound == r5.hasLowerBound) goto L9;
        return false;
    L9:
        if (this.hasUpperBound == r5.hasUpperBound) goto L11;
        return false;
    L11:
        if (getLowerBoundType().equals(r5.getLowerBoundType()) == true) goto L13;
        return false;
    L13:
        if (getUpperBoundType().equals(r5.getUpperBoundType()) == true) goto L15;
        return false;
    L15:
        if (com.google.common.base.l.a(getLowerEndpoint(), r5.getLowerEndpoint()) == true) goto L17;
        return false;
    L17:
        if (com.google.common.base.l.a(getUpperEndpoint(), r5.getUpperEndpoint()) == false) goto L27;
        return true;
    L27:
        return false;
    L20:
        return false;
    }

    BoundType getLowerBoundType() {
        return this.lowerBoundType;
    }

    @CheckForNull
    T getLowerEndpoint() {
        return this.lowerEndpoint;
    }

    BoundType getUpperBoundType() {
        return this.upperBoundType;
    }

    @CheckForNull
    T getUpperEndpoint() {
        return this.upperEndpoint;
    }

    boolean hasLowerBound() {
        return this.hasLowerBound;
    }

    boolean hasUpperBound() {
        return this.hasUpperBound;
    }

    public int hashCode() {
        return com.google.common.base.l.b(new Object[]{this.comparator, getLowerEndpoint(), getLowerBoundType(), getUpperEndpoint(), getUpperBoundType()});
    }

    GeneralRange<T> intersect(GeneralRange<T> r12) {
        com.google.common.base.o.p(r12);
        com.google.common.base.o.d(this.comparator.equals(r12.comparator));
        boolean r0 = this.hasLowerBound;
        T r1 = getLowerEndpoint();
        BoundType r2 = getLowerBoundType();
        if (hasLowerBound() == true) goto L7;
        r0 = r12.hasLowerBound;
    L5:
        r1 = r12.getLowerEndpoint();
        r2 = r12.getLowerBoundType();
    L14:
        boolean r5 = r0;
        boolean r3 = this.hasUpperBound;
        T r4 = getUpperEndpoint();
        BoundType r6 = getUpperBoundType();
        if (hasUpperBound() == true) goto L19;
        r3 = r12.hasUpperBound;
    L17:
        r4 = r12.getUpperEndpoint();
        r6 = r12.getUpperBoundType();
    L26:
        boolean r8 = r3;
        T r9 = r4;
        if (r5 == false) goto L36;
        if (r8 == false) goto L36;
        int r13 = this.comparator.compare(r1, r9);
        if (r13 > 0) goto L35;
        if (r13 != 0) goto L36;
        BoundType r14 = BoundType.OPEN;
        if (r2 != r14) goto L36;
        if (r6 != r14) goto L36;
    L35:
        BoundType r15 = BoundType.OPEN;
        BoundType r7 = r15;
        BoundType r10 = BoundType.CLOSED;
        T r11 = r9;
    L38:
        return new GeneralRange(this.comparator, r5, r11, r7, r8, r9, r10);
    L36:
        r11 = r1;
        r7 = r2;
        r10 = r6;
        goto L38
    L19:
        if (r12.hasUpperBound() == false) goto L26;
        int r16 = this.comparator.compare(getUpperEndpoint(), r12.getUpperEndpoint());
        if (r16 > 0) goto L17;
        if (r16 != 0) goto L26;
        if (r12.getUpperBoundType() != BoundType.OPEN) goto L26;
    L7:
        if (r12.hasLowerBound() == false) goto L14;
        int r17 = this.comparator.compare(getLowerEndpoint(), r12.getLowerEndpoint());
        if (r17 < 0) goto L5;
        if (r17 != 0) goto L14;
        if (r12.getLowerBoundType() != BoundType.OPEN) goto L14;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean isEmpty() {
        if (hasUpperBound() == false) goto L7;
        if (tooLow(l0.a(getUpperEndpoint())) == false) goto L7;
    L10:
        return true;
    L7:
        if (hasLowerBound() == true) goto L9;
    L11:
        return false;
    L9:
        if (tooHigh(l0.a(getLowerEndpoint())) == false) goto L11;
        goto L10
    }

    GeneralRange<T> reverse() {
        GeneralRange<T> r0 = this.reverse;
        if (r0 != null) goto L6;
        GeneralRange<T> r1 = new GeneralRange(Ordering.from(this.comparator).reverse(), this.hasUpperBound, getUpperEndpoint(), getUpperBoundType(), this.hasLowerBound, getLowerEndpoint(), getLowerBoundType());
        r1.reverse = this;
        this.reverse = r1;
        return r1;
    L6:
        return r0;
    }

    public String toString() {
        String r0 = String.valueOf(this.comparator);
        BoundType r1 = this.lowerBoundType;
        BoundType r2 = BoundType.CLOSED;
        if (r1 != r2) goto L5;
        char r3 = '[';
    L7:
        if (this.hasLowerBound == false) goto L9;
        Object r4 = this.lowerEndpoint;
    L10:
        String r5 = String.valueOf(r4);
        if (this.hasUpperBound == false) goto L13;
        Object r6 = this.upperEndpoint;
    L14:
        String r7 = String.valueOf(r6);
        if (this.upperBoundType != r2) goto L17;
        char r8 = ']';
    L18:
        StringBuilder r9 = new StringBuilder(((r0.length() + 4) + r5.length()) + r7.length());
        r9.append(r0);
        r9.append(":");
        r9.append(r3);
        r9.append(r5);
        r9.append(',');
        r9.append(r7);
        r9.append(r8);
        return r9.toString();
    L17:
        r8 = ')';
        goto L18
    L13:
        r6 = "∞";
        goto L14
    L9:
        r4 = "-∞";
        goto L10
    L5:
        r3 = '(';
        goto L7
    }

    boolean tooHigh(@ParametricNullness T r6) {
        boolean r1 = false;
        if (hasUpperBound() == true) goto L5;
        return false;
    L5:
        Object r0 = l0.a(getUpperEndpoint());
        int r7 = this.comparator.compare(r6, r0);
        if (r7 <= 0) goto L8;
        boolean r2 = true;
    L9:
        if (r7 != 0) goto L11;
        boolean r8 = true;
    L13:
        if (getUpperBoundType() != BoundType.OPEN) goto L16;
        r1 = true;
    L16:
        return (r8 & r1) | r2;
    L11:
        r8 = false;
        goto L13
    L8:
        r2 = false;
        goto L9
    }

    boolean tooLow(@ParametricNullness T r6) {
        boolean r1 = false;
        if (hasLowerBound() == true) goto L5;
        return false;
    L5:
        Object r0 = l0.a(getLowerEndpoint());
        int r7 = this.comparator.compare(r6, r0);
        if (r7 >= 0) goto L8;
        boolean r2 = true;
    L9:
        if (r7 != 0) goto L11;
        boolean r8 = true;
    L13:
        if (getLowerBoundType() != BoundType.OPEN) goto L16;
        r1 = true;
    L16:
        return (r8 & r1) | r2;
    L11:
        r8 = false;
        goto L13
    L8:
        r2 = false;
        goto L9
    }
}
