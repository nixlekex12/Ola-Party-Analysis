package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class DiscreteDomain<C extends Comparable> {
    final boolean supportsFastOffset;

    private static final class BigIntegerDomain extends DiscreteDomain<BigInteger> implements Serializable {
        private static final BigIntegerDomain INSTANCE = null;
        private static final BigInteger MAX_LONG = null;
        private static final BigInteger MIN_LONG = null;
        private static final long serialVersionUID = 0;

        static {
            INSTANCE = new BigIntegerDomain();
            MIN_LONG = BigInteger.valueOf(Long.MIN_VALUE);
            MAX_LONG = BigInteger.valueOf(Long.MAX_VALUE);
        }

        BigIntegerDomain() {
            super(true, null);
        }

        static /* synthetic */ BigIntegerDomain access$300() {
            return INSTANCE;
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ long distance(Comparable r1, Comparable r2) {
            return distance((BigInteger) r1, (BigInteger) r2);
        }

        public long distance(BigInteger r1, BigInteger r2) {
            return r2.subtract(r1).max(MIN_LONG).min(MAX_LONG).longValue();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable next(Comparable r1) {
            return next((BigInteger) r1);
        }

        public BigInteger next(BigInteger r2) {
            return r2.add(BigInteger.ONE);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* bridge */ /* synthetic */ Comparable offset(Comparable r1, long r2) {
            return offset((BigInteger) r1, r2);
        }

        BigInteger offset(BigInteger r2, long r3) {
            m.c(r3, "distance");
            return r2.add(BigInteger.valueOf(r3));
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable previous(Comparable r1) {
            return previous((BigInteger) r1);
        }

        public BigInteger previous(BigInteger r2) {
            return r2.subtract(BigInteger.ONE);
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }
    }

    private static final class IntegerDomain extends DiscreteDomain<Integer> implements Serializable {
        private static final IntegerDomain INSTANCE = null;
        private static final long serialVersionUID = 0;

        static {
            INSTANCE = new IntegerDomain();
        }

        IntegerDomain() {
            super(true, null);
        }

        static /* synthetic */ IntegerDomain access$000() {
            return INSTANCE;
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ long distance(Comparable r1, Comparable r2) {
            return distance((Integer) r1, (Integer) r2);
        }

        public long distance(Integer r3, Integer r4) {
            return ((long) r4.intValue()) - ((long) r3.intValue());
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable maxValue() {
            return maxValue();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public Integer maxValue() {
            return Integer.MAX_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable minValue() {
            return minValue();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public Integer minValue() {
            return Integer.MIN_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        @CheckForNull
        public /* bridge */ /* synthetic */ Comparable next(Comparable r1) {
            return next((Integer) r1);
        }

        @CheckForNull
        public Integer next(Integer r2) {
            int r3 = r2.intValue();
            if (r3 != Integer.MAX_VALUE) goto L6;
            return null;
        L6:
            return Integer.valueOf(r3 + 1);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* bridge */ /* synthetic */ Comparable offset(Comparable r1, long r2) {
            return offset((Integer) r1, r2);
        }

        Integer offset(Integer r3, long r4) {
            m.c(r4, "distance");
            return Integer.valueOf(Ints.c(r3.longValue() + r4));
        }

        @Override // com.google.common.collect.DiscreteDomain
        @CheckForNull
        public /* bridge */ /* synthetic */ Comparable previous(Comparable r1) {
            return previous((Integer) r1);
        }

        @CheckForNull
        public Integer previous(Integer r2) {
            int r3 = r2.intValue();
            if (r3 != Integer.MIN_VALUE) goto L6;
            return null;
        L6:
            return Integer.valueOf(r3 - 1);
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }
    }

    private static final class LongDomain extends DiscreteDomain<Long> implements Serializable {
        private static final LongDomain INSTANCE = null;
        private static final long serialVersionUID = 0;

        static {
            INSTANCE = new LongDomain();
        }

        LongDomain() {
            super(true, null);
        }

        static /* synthetic */ LongDomain access$200() {
            return INSTANCE;
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ long distance(Comparable r1, Comparable r2) {
            return distance((Long) r1, (Long) r2);
        }

        public long distance(Long r10, Long r11) {
            long r0 = r11.longValue() - r10.longValue();
            if (r11.longValue() <= r10.longValue()) goto L9;
            if (r0 >= 0) goto L9;
            return Long.MAX_VALUE;
        L9:
            if (r11.longValue() < r10.longValue()) goto L11;
        L14:
            return r0;
        L11:
            if (r0 <= 0) goto L14;
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable maxValue() {
            return maxValue();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public Long maxValue() {
            return Long.MAX_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        public /* bridge */ /* synthetic */ Comparable minValue() {
            return minValue();
        }

        @Override // com.google.common.collect.DiscreteDomain
        public Long minValue() {
            return Long.MIN_VALUE;
        }

        @Override // com.google.common.collect.DiscreteDomain
        @CheckForNull
        public /* bridge */ /* synthetic */ Comparable next(Comparable r1) {
            return next((Long) r1);
        }

        @CheckForNull
        public Long next(Long r5) {
            long r0 = r5.longValue();
            if (r0 != Long.MAX_VALUE) goto L6;
            return null;
        L6:
            return Long.valueOf(r0 + 1);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* bridge */ /* synthetic */ Comparable offset(Comparable r1, long r2) {
            return offset((Long) r1, r2);
        }

        Long offset(Long r5, long r6) {
            m.c(r6, "distance");
            long r0 = r5.longValue() + r6;
            if (r0 >= 0) goto L10;
            if (r5.longValue() >= 0) goto L7;
            boolean r7 = true;
        L8:
            com.google.common.base.o.e(r7, "overflow");
            goto L10
        L7:
            r7 = false;
        L10:
            return Long.valueOf(r0);
        }

        @Override // com.google.common.collect.DiscreteDomain
        @CheckForNull
        public /* bridge */ /* synthetic */ Comparable previous(Comparable r1) {
            return previous((Long) r1);
        }

        @CheckForNull
        public Long previous(Long r5) {
            long r0 = r5.longValue();
            if (r0 != Long.MIN_VALUE) goto L6;
            return null;
        L6:
            return Long.valueOf(r0 - 1);
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }
    }

    static /* synthetic */ class a {
    }

    protected DiscreteDomain() {
        this(false);
    }

    private DiscreteDomain(boolean r1) {
        this.supportsFastOffset = r1;
    }

    /* synthetic */ DiscreteDomain(boolean r1, a r2) {
        this(r1);
    }

    public static DiscreteDomain<BigInteger> bigIntegers() {
        return BigIntegerDomain.access$300();
    }

    public static DiscreteDomain<Integer> integers() {
        return IntegerDomain.access$000();
    }

    public static DiscreteDomain<Long> longs() {
        return LongDomain.access$200();
    }

    public abstract long distance(C r1, C r2);

    @CanIgnoreReturnValue
    public C maxValue() {
        throw new NoSuchElementException();
    }

    @CanIgnoreReturnValue
    public C minValue() {
        throw new NoSuchElementException();
    }

    @CheckForNull
    public abstract C next(C r1);

    C offset(C r6, long r7) {
        m.c(r7, "distance");
        long r0 = 0;
        C r2 = r6;
    L4:
        if (r0 >= r7) goto L10;
        r2 = (C) next(r2);
        if (r2 == null) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        String r8 = String.valueOf(r6);
        StringBuilder r3 = new StringBuilder(r8.length() + 51);
        r3.append("overflowed computing offset(");
        r3.append(r8);
        r3.append(", ");
        r3.append(r7);
        r3.append(")");
        throw new IllegalArgumentException(r3.toString());
    L10:
        return r2;
    }

    @CheckForNull
    public abstract C previous(C r1);
}
