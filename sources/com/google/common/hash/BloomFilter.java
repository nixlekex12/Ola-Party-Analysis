package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.math.LongMath;
import com.google.common.primitives.SignedBytes;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class BloomFilter<T> implements p<T>, Serializable {
    private final BloomFilterStrategies.a bits;
    private final Funnel<? super T> funnel;
    private final int numHashFunctions;
    private final Strategy strategy;

    private static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        SerialForm(BloomFilter<T> r2) {
            this.data = BloomFilterStrategies.a.h(BloomFilter.access$000(r2).a);
            this.numHashFunctions = BloomFilter.access$100(r2);
            this.funnel = BloomFilter.access$200(r2);
            this.strategy = BloomFilter.access$300(r2);
        }

        Object readResolve() {
            return new BloomFilter(new BloomFilterStrategies.a(this.data), this.numHashFunctions, this.funnel, this.strategy, null);
        }
    }

    interface Strategy extends Serializable {
        <T> boolean mightContain(@ParametricNullness T r1, Funnel<? super T> r2, int r3, BloomFilterStrategies.a r4);

        int ordinal();

        <T> boolean put(@ParametricNullness T r1, Funnel<? super T> r2, int r3, BloomFilterStrategies.a r4);
    }

    static /* synthetic */ class a {
    }

    private BloomFilter(BloomFilterStrategies.a r5, int r6, Funnel<? super T> r7, Strategy r8) {
        boolean r0 = true;
        if (r6 <= 0) goto L5;
        boolean r2 = true;
    L6:
        o.f(r2, "numHashFunctions (%s) must be > 0", r6);
        if (r6 <= 255) goto L10;
        r0 = false;
    L10:
        o.f(r0, "numHashFunctions (%s) must be <= 255", r6);
        this.bits = (BloomFilterStrategies.a) o.p(r5);
        this.numHashFunctions = r6;
        this.funnel = (Funnel) o.p(r7);
        this.strategy = (Strategy) o.p(r8);
        return;
    L5:
        r2 = false;
        goto L6
    }

    /* synthetic */ BloomFilter(BloomFilterStrategies.a r1, int r2, Funnel r3, Strategy r4, a r5) {
        this(r1, r2, r3, r4);
    }

    static /* synthetic */ BloomFilterStrategies.a access$000(BloomFilter r0) {
        return r0.bits;
    }

    static /* synthetic */ int access$100(BloomFilter r0) {
        return r0.numHashFunctions;
    }

    static /* synthetic */ Funnel access$200(BloomFilter r0) {
        return r0.funnel;
    }

    static /* synthetic */ Strategy access$300(BloomFilter r0) {
        return r0.strategy;
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> r2, int r3) {
        return create(r2, r3);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> r2, int r3, double r4) {
        return create(r2, r3, r4);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> r2, long r3) {
        return create(r2, r3, 0.03d);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> r6, long r7, double r9) {
        return create(r6, r7, r9, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    @VisibleForTesting
    static <T> BloomFilter<T> create(Funnel<? super T> r6, long r7, double r9, Strategy r11) {
        o.p(r6);
        boolean r0 = true;
        if (r7 < 0) goto L5;
        boolean r2 = true;
    L6:
        o.h(r2, "Expected insertions (%s) must be >= 0", r7);
        if (r9 <= 0.0d) goto L9;
        boolean r3 = true;
    L10:
        o.k(r3, "False positive probability (%s) must be > 0.0", Double.valueOf(r9));
        if (r9 < 1.0d) goto L14;
        r0 = false;
    L14:
        o.k(r0, "False positive probability (%s) must be < 1.0", Double.valueOf(r9));
        o.p(r11);
        if (r7 != 0) goto L17;
        r7 = 1;
    L17:
        long r10 = optimalNumOfBits(r7, r9);
        int r8 = optimalNumOfHashFunctions(r7, r10);
        return new BloomFilter(new BloomFilterStrategies.a(r10), r8, r6, r11);
    L20:
        e = move-exception;
        StringBuilder r12 = new StringBuilder(57);
        r12.append("Could not create BloomFilter of ");
        r12.append(r10);
        r12.append(" bits");
        throw new IllegalArgumentException(r12.toString(), e);
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    @VisibleForTesting
    static long optimalNumOfBits(long r3, double r5) {
        if (r5 != 0.0d) goto L6;
        r5 = Double.MIN_VALUE;
    L6:
        return (long) (((-r3) * Math.log(r5)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    @VisibleForTesting
    static int optimalNumOfHashFunctions(long r0, long r2) {
        return Math.max(1, (int) Math.round((r2 / r0) * Math.log(2.0d)));
    }

    public static <T> BloomFilter<T> readFrom(InputStream r10, Funnel<? super T> r11) throws IOException {
        o.q(r10, "InputStream");
        o.q(r11, "Funnel");
        byte r0 = -1;
        DataInputStream r1 = new DataInputStream(r10);     // Catch: RuntimeException -> L18
        byte r12 = r1.readByte();     // Catch: RuntimeException -> L18
        int r2 = com.google.common.primitives.f.c(r1.readByte());     // Catch: RuntimeException -> L15
        int r3 = r1.readInt();     // Catch: RuntimeException -> L13
        BloomFilterStrategies r4 = BloomFilterStrategies.values()[r12];     // Catch: RuntimeException -> L11
        BloomFilterStrategies.a r5 = new BloomFilterStrategies.a(LongMath.a(r3, 64));     // Catch: RuntimeException -> L11
        int r6 = 0;
    L7:
        if (r6 >= r3) goto L9;
        r5.f(r6, r1.readLong());     // Catch: RuntimeException -> L11
        r6 = r6 + 1;     // Catch: RuntimeException -> L11
        goto L7
    L9:
        return new BloomFilter(r5, r2, r11, r4);
    L11:
        e = e;
        r0 = r12;
        int r13 = r3;
    L20:
        StringBuilder r7 = new StringBuilder(134);
        r7.append("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ");
        r7.append(r0);
        r7.append(" numHashFunctions: ");
        r7.append(r2);
        r7.append(" dataLength: ");
        r7.append(r13);
        throw new IOException(r7.toString(), e);
    L13:
        e = e;
    L17:
        r0 = r12;
        r13 = -1;
    L15:
        e = e;
        r2 = -1;
    L18:
        e = e;
        r13 = -1;
        r2 = -1;
        goto L20
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Override // com.google.common.base.p
    @Deprecated
    public boolean apply(@ParametricNullness T r1) {
        return mightContain(r1);
    }

    public long approximateElementCount() {
        double r0 = this.bits.b();
        return com.google.common.math.a.c(((-Math.log1p(-(this.bits.a() / r0))) * r0) / ((double) this.numHashFunctions), RoundingMode.HALF_UP);
    }

    @VisibleForTesting
    long bitSize() {
        return this.bits.b();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter(this.bits.c(), this.numHashFunctions, this.funnel, this.strategy);
    }

    @Override // com.google.common.base.p
    public boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BloomFilter) == false) goto L18;
        BloomFilter r6 = (BloomFilter) r5;
        if (this.numHashFunctions == r6.numHashFunctions) goto L10;
    L16:
        return false;
    L10:
        if (this.funnel.equals(r6.funnel) == false) goto L16;
        if (this.bits.equals(r6.bits) == false) goto L16;
        if (this.strategy.equals(r6.strategy) == false) goto L16;
        return true;
    L18:
        return false;
    }

    public double expectedFpp() {
        return Math.pow(this.bits.a() / bitSize(), this.numHashFunctions);
    }

    public int hashCode() {
        return l.b(new Object[]{Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits});
    }

    public boolean isCompatible(BloomFilter<T> r6) {
        o.p(r6);
        if (this != r6) goto L5;
    L13:
        return false;
    L5:
        if (this.numHashFunctions != r6.numHashFunctions) goto L13;
        if (bitSize() != r6.bitSize()) goto L13;
        if (this.strategy.equals(r6.strategy) == false) goto L13;
        if (this.funnel.equals(r6.funnel) == false) goto L13;
        return true;
    }

    public boolean mightContain(@ParametricNullness T r5) {
        return this.strategy.mightContain(r5, this.funnel, this.numHashFunctions, this.bits);
    }

    @CanIgnoreReturnValue
    public boolean put(@ParametricNullness T r5) {
        return this.strategy.put(r5, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> r14) {
        o.p(r14);
        if (this == r14) goto L5;
        boolean r2 = true;
    L6:
        o.e(r2, "Cannot combine a BloomFilter with itself.");
        int r3 = this.numHashFunctions;
        int r4 = r14.numHashFunctions;
        if (r3 != r4) goto L9;
        boolean r5 = true;
    L10:
        o.g(r5, "BloomFilters must have the same number of hash functions (%s != %s)", r3, r4);
        if (bitSize() != r14.bitSize()) goto L13;
        boolean r7 = true;
    L14:
        o.i(r7, "BloomFilters must have the same size underlying bit arrays (%s != %s)", bitSize(), r14.bitSize());
        o.l(this.strategy.equals(r14.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, r14.strategy);
        o.l(this.funnel.equals(r14.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, r14.funnel);
        this.bits.e(r14.bits);
        return;
    L13:
        r7 = false;
        goto L14
    L9:
        r5 = false;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    public void writeTo(OutputStream r4) throws IOException {
        DataOutputStream r0 = new DataOutputStream(r4);
        r0.writeByte(SignedBytes.a(this.strategy.ordinal()));
        r0.writeByte(com.google.common.primitives.f.a(this.numHashFunctions));
        r0.writeInt(this.bits.a.length());
        int r5 = 0;
    L4:
        if (r5 >= this.bits.a.length()) goto L6;
        r0.writeLong(this.bits.a.get(r5));
        r5 = r5 + 1;
        goto L4
    }
}
