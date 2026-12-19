package com.google.common.hash;

import com.google.common.base.o;
import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
abstract enum BloomFilterStrategies extends Enum<BloomFilterStrategies> implements BloomFilter.Strategy {
    private static final /* synthetic */ BloomFilterStrategies[] $VALUES = null;
    public static final BloomFilterStrategies MURMUR128_MITZ_32 = null;
    public static final BloomFilterStrategies MURMUR128_MITZ_64 = null;

    static final class a {
        final AtomicLongArray a;
        private final j b;

        a(long r5) {
            if (r5 <= 0) goto L5;
            boolean r0 = true;
        L6:
            o.e(r0, "data length is zero!");
            this.a = new AtomicLongArray(Ints.c(LongMath.b(r5, 64, RoundingMode.CEILING)));
            this.b = LongAddables.a();
            return;
        L5:
            r0 = false;
            goto L6
        }

        a(long[] r7) {
            int r1 = 0;
            if (r7.length <= 0) goto L5;
            boolean r0 = true;
        L6:
            o.e(r0, "data length is zero!");
            this.a = new AtomicLongArray(r7);
            this.b = LongAddables.a();
            long r2 = 0;
            int r3 = r7.length;
        L7:
            if (r1 >= r3) goto L9;
            r2 = r2 + ((long) Long.bitCount(r7[r1]));
            r1 = r1 + 1;
            goto L7
        L9:
            this.b.add(r2);
            return;
        L5:
            r0 = false;
            goto L6
        }

        public static long[] h(AtomicLongArray r5) {
            int r0 = r5.length();
            long[] r1 = new long[r0];
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L5;
            r1[r2] = r5.get(r2);
            r2 = r2 + 1;
            goto L3
        L5:
            return r1;
        }

        long a() {
            return this.b.sum();
        }

        long b() {
            return ((long) this.a.length()) * 64;
        }

        a c() {
            return new a(h(this.a));
        }

        boolean d(long r5) {
            long r0 = this.a.get((int) (r5 >>> 6));
            if (((1 << ((int) r5)) & r0) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        void e(a r6) {
            int r2 = 0;
            if (this.a.length() != r6.a.length()) goto L5;
            boolean r0 = true;
        L6:
            o.g(r0, "BitArrays must be of equal length (%s != %s)", this.a.length(), r6.a.length());
        L8:
            if (r2 >= this.a.length()) goto L10;
            f(r2, r6.a.get(r2));
            r2 = r2 + 1;
            goto L8
        L10:
            return;
        L5:
            r0 = false;
            goto L6
        }

        public boolean equals(@CheckForNull Object r2) {
            if ((r2 instanceof a) == true) goto L5;
            return false;
        L5:
            return Arrays.equals(h(this.a), h(((a) r2).a));
        }

        void f(int r12, long r13) {
        L2:
            long r7 = this.a.get(r12);
            long r9 = r7 | r13;
            if (r7 == r9) goto L4;
            if (this.a.compareAndSet(r12, r7, r9) == false) goto L2;
            boolean r14 = true;
        L8:
            if (r14 == false) goto L14;
            this.b.add(Long.bitCount(r9) - Long.bitCount(r7));
            return;
        L14:
            return;
        L4:
            r14 = false;
            goto L8
        }

        boolean g(long r11) {
            if (d(r11) == false) goto L5;
            return false;
        L5:
            int r0 = (int) (r11 >>> 6);
            long r12 = 1 << ((int) r11);
        L6:
            long r6 = this.a.get(r0);
            long r8 = r6 | r12;
            if (r6 == r8) goto L8;
            if (this.a.compareAndSet(r0, r6, r8) == false) goto L6;
            this.b.increment();
            return true;
        L8:
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(h(this.a));
        }
    }

    private static /* synthetic */ BloomFilterStrategies[] $values() {
        return new BloomFilterStrategies[]{MURMUR128_MITZ_32, MURMUR128_MITZ_64};
    }

    static {
        final String r1 = "MURMUR128_MITZ_32";
        final int r2 = 0;
        MURMUR128_MITZ_32 = new AnonymousClass1(r1, r2);
        final String r3 = "MURMUR128_MITZ_64";
        final int r4 = 1;
        MURMUR128_MITZ_64 = new AnonymousClass2(r3, r4);
        $VALUES = $values();
    }

    private BloomFilterStrategies(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ BloomFilterStrategies(String r1, int r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    public static BloomFilterStrategies valueOf(String r1) {
        return (BloomFilterStrategies) Enum.valueOf(BloomFilterStrategies.class, r1);
    }

    public static BloomFilterStrategies[] values() {
        return (BloomFilterStrategies[]) $VALUES.clone();
    }
}
