package kotlin.random;

import java.io.Serializable;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@SourceDebugExtension
public abstract class Random {

    @NotNull
    public static final Default Default = null;

    @NotNull
    private static final Random defaultRandom = null;

    public static final class Default extends Random implements Serializable {

        private static final class Serialized implements Serializable {

            @NotNull
            public static final Serialized INSTANCE = null;
            private static final long serialVersionUID = 0;

            static {
                INSTANCE = new Serialized();
            }

            private Serialized() {
            }

            private final Object readResolve() {
                return Random.Default;
            }
        }

        private Default() {
        }

        public /* synthetic */ Default(DefaultConstructorMarker r1) {
            this();
        }

        private final Object writeReplace() {
            return Serialized.INSTANCE;
        }

        @Override // kotlin.random.Random
        public int nextBits(int r2) {
            return Random.access$getDefaultRandom$cp().nextBits(r2);
        }

        @Override // kotlin.random.Random
        public boolean nextBoolean() {
            return Random.access$getDefaultRandom$cp().nextBoolean();
        }

        @Override // kotlin.random.Random
        @NotNull
        public byte[] nextBytes(int r2) {
            return Random.access$getDefaultRandom$cp().nextBytes(r2);
        }

        @Override // kotlin.random.Random
        @NotNull
        public byte[] nextBytes(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            return Random.access$getDefaultRandom$cp().nextBytes(r2);
        }

        @Override // kotlin.random.Random
        @NotNull
        public byte[] nextBytes(@NotNull byte[] r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "array");
            return Random.access$getDefaultRandom$cp().nextBytes(r2, r3, r4);
        }

        @Override // kotlin.random.Random
        public double nextDouble() {
            return Random.access$getDefaultRandom$cp().nextDouble();
        }

        @Override // kotlin.random.Random
        public double nextDouble(double r2) {
            return Random.access$getDefaultRandom$cp().nextDouble(r2);
        }

        @Override // kotlin.random.Random
        public double nextDouble(double r2, double r4) {
            return Random.access$getDefaultRandom$cp().nextDouble(r2, r4);
        }

        @Override // kotlin.random.Random
        public float nextFloat() {
            return Random.access$getDefaultRandom$cp().nextFloat();
        }

        @Override // kotlin.random.Random
        public int nextInt() {
            return Random.access$getDefaultRandom$cp().nextInt();
        }

        @Override // kotlin.random.Random
        public int nextInt(int r2) {
            return Random.access$getDefaultRandom$cp().nextInt(r2);
        }

        @Override // kotlin.random.Random
        public int nextInt(int r2, int r3) {
            return Random.access$getDefaultRandom$cp().nextInt(r2, r3);
        }

        @Override // kotlin.random.Random
        public long nextLong() {
            return Random.access$getDefaultRandom$cp().nextLong();
        }

        @Override // kotlin.random.Random
        public long nextLong(long r2) {
            return Random.access$getDefaultRandom$cp().nextLong(r2);
        }

        @Override // kotlin.random.Random
        public long nextLong(long r2, long r4) {
            return Random.access$getDefaultRandom$cp().nextLong(r2, r4);
        }
    }

    static {
        Default = new Default(null);
        defaultRandom = kotlin.internal.b.a.b();
    }

    public Random() {
    }

    public static final /* synthetic */ Random access$getDefaultRandom$cp() {
        return defaultRandom;
    }

    public static /* synthetic */ byte[] nextBytes$default(Random r0, byte[] r1, int r2, int r3, int r4, Object r5) {
        if (r5 != null) goto L12;
        if ((r4 & 2) == 0) goto L7;
        r2 = 0;
    L7:
        if ((r4 & 4) == 0) goto L10;
        r3 = r1.length;
    L10:
        return r0.nextBytes(r1, r2, r3);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
    }

    public abstract int nextBits(int r1);

    public boolean nextBoolean() {
        if (nextBits(1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @NotNull
    public byte[] nextBytes(int r1) {
        return nextBytes(new byte[r1]);
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r3, "array");
        return nextBytes(r3, 0, r3.length);
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "array");
        int r2 = 0;
        boolean r1 = true;
        if (new IntRange(0, r7.length).i(r8) == true) goto L5;
    L7:
        boolean r0 = false;
    L9:
        if (r0 == false) goto L24;
        if (r8 <= r9) goto L13;
        r1 = false;
    L13:
        if (r1 == false) goto L22;
        int r3 = (r9 - r8) / 4;
        int r4 = 0;
    L15:
        if (r4 >= r3) goto L17;
        int r5 = nextInt();
        r7[r8] = (byte) r5;
        r7[r8 + 1] = (byte) (r5 >>> 8);
        r7[r8 + 2] = (byte) (r5 >>> 16);
        r7[r8 + 3] = (byte) (r5 >>> 24);
        r8 = r8 + 4;
        r4 = r4 + 1;
        goto L15
    L17:
        int r10 = r9 - r8;
        int r6 = nextBits(r10 * 8);
    L18:
        if (r2 >= r10) goto L20;
        r7[r8 + r2] = (byte) (r6 >>> (r2 * 8));
        r2 = r2 + 1;
        goto L18
    L20:
        return r7;
    L22:
        throw new IllegalArgumentException(("fromIndex (" + r8 + ") must be not greater than toIndex (" + r9 + ").").toString());
    L24:
        throw new IllegalArgumentException(("fromIndex (" + r8 + ") or toIndex (" + r9 + ") are out of range: 0.." + r7.length + '.').toString());
    L5:
        if (new IntRange(0, r7.length).i(r9) == false) goto L7;
        r0 = true;
        goto L9
    }

    public double nextDouble() {
        return c.a(nextBits(26), nextBits(27));
    }

    public double nextDouble(double r3) {
        return nextDouble(0.0d, r3);
    }

    public double nextDouble(double r7, double r9) {
        d.c(r7, r9);
        double r0 = r9 - r7;
        if (Double.isInfinite(r0) == false) goto L19;
        boolean r3 = true;
        if (Double.isInfinite(r7) == false) goto L7;
    L9:
        boolean r2 = false;
    L10:
        if (r2 == false) goto L19;
        if (Double.isInfinite(r9) == false) goto L14;
    L16:
        r3 = false;
    L17:
        if (r3 == false) goto L19;
        double r4 = 2;
        double r1 = nextDouble() * ((r9 / r4) - (r7 / r4));
        double r8 = (r7 + r1) + r1;
    L21:
        if (r8 >= r9) goto L23;
        return r8;
    L23:
        return Math.nextAfter(r9, Double.NEGATIVE_INFINITY);
    L14:
        if (Double.isNaN(r9) == true) goto L16;
    L7:
        if (Double.isNaN(r7) == true) goto L9;
        r2 = true;
    L19:
        r8 = r7 + (nextDouble() * r0);
        goto L21
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public int nextInt() {
        return nextBits(32);
    }

    public int nextInt(int r2) {
        return nextInt(0, r2);
    }

    public int nextInt(int r5, int r6) {
        d.d(r5, r6);
        int r0 = r6 - r5;
        if (r0 > 0) goto L14;
        if (r0 == Integer.MIN_VALUE) goto L14;
    L7:
        int r1 = nextInt();
        boolean r2 = false;
        if (r5 > r1) goto L11;
        if (r1 >= r6) goto L11;
        r2 = true;
    L11:
        if (r2 == false) goto L7;
        return r1;
    L14:
        if (((-r0) & r0) != r0) goto L16;
        int r7 = nextBits(d.f(r0));
    L20:
        return r5 + r7;
    L16:
        int r8 = nextInt() >>> 1;
        int r3 = r8 % r0;
        if (((r8 - r3) + (r0 - 1)) < 0) goto L16;
        r7 = r3;
        goto L20
    }

    public long nextLong() {
        return (((long) nextInt()) << 32) + ((long) nextInt());
    }

    public long nextLong(long r3) {
        return nextLong(0, r3);
    }

    public long nextLong(long r10, long r12) {
        d.e(r10, r12);
        long r0 = r12 - r10;
        if (r0 > 0) goto L5;
    L18:
        long r1 = nextLong();
        boolean r2 = false;
        if (r10 > r1) goto L23;
        if (r1 >= r12) goto L23;
        r2 = true;
    L23:
        if (r2 == false) goto L18;
        return r1;
    L5:
        if (((-r0) & r0) != r0) goto L13;
        int r13 = (int) r0;
        int r3 = (int) (r0 >>> 32);
        if (r13 == 0) goto L10;
        int r14 = nextBits(d.f(r13));
    L9:
        long r15 = ((long) r14) & 4294967295L;
    L17:
        return r10 + r15;
    L10:
        if (r3 != 1) goto L12;
        r14 = nextInt();
        goto L9
    L12:
        r15 = (((long) nextBits(d.f(r3))) << 32) + (((long) nextInt()) & 4294967295L);
    L13:
        long r16 = nextLong() >>> 1;
        long r5 = r16 % r0;
        if (((r16 - r5) + (r0 - 1)) < 0) goto L13;
        r15 = r5;
        goto L17
    }
}
