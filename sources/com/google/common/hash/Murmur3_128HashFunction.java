package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class Murmur3_128HashFunction extends b implements Serializable {
    static final e GOOD_FAST_HASH_128 = null;
    static final e MURMUR3_128 = null;
    private static final long serialVersionUID = 0;
    private final int seed;

    private static final class a extends d {
        private long d;
        private long e;
        private int f;

        a(int r3) {
            super(16);
            long r0 = r3;
            this.d = r0;
            this.e = r0;
        }

        private void r(long r7, long r9) {
            long r0 = this.d;
            long r8 = t(r7) ^ r0;
            this.d = r8;
            long r10 = Long.rotateLeft(r8, 27);
            long r1 = this.e;
            this.d = ((r10 + r1) * 5) + 1390208809;
            long r11 = u(r9) ^ r1;
            this.e = r11;
            this.e = ((Long.rotateLeft(r11, 31) + this.d) * 5) + 944331445;
        }

        private static long s(long r3) {
            long r4 = (r3 ^ (r3 >>> 33)) * (-49064778989728563L);
            long r5 = (r4 ^ (r4 >>> 33)) * (-4265267296055464877L);
            return r5 ^ (r5 >>> 33);
        }

        private static long t(long r2) {
            return Long.rotateLeft(r2 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        private static long u(long r2) {
            return Long.rotateLeft(r2 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.d
        protected HashCode l() {
            long r0 = this.d;
            int r2 = this.f;
            long r1 = r0 ^ ((long) r2);
            long r3 = this.e ^ ((long) r2);
            long r4 = r1 + r3;
            this.d = r4;
            this.e = r3 + r4;
            this.d = s(r4);
            long r5 = s(this.e);
            long r6 = this.d + r5;
            this.d = r6;
            this.e = r5 + r6;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.d).putLong(this.e).array());
        }

        @Override // com.google.common.hash.d
        protected void o(ByteBuffer r5) {
            r(r5.getLong(), r5.getLong());
            this.f += 16;
        }

        @Override // com.google.common.hash.d
        protected void p(ByteBuffer r12) {
            this.f += r12.remaining();
            long r6 = 0;
            switch(r12.remaining()) {
                case 1: goto L32;
                case 2: goto L30;
                case 3: goto L28;
                case 4: goto L26;
                case 5: goto L24;
                case 6: goto L22;
                case 7: goto L21;
                case 8: goto L19;
                case 9: goto L17;
                case 10: goto L15;
                case 11: goto L13;
                case 12: goto L11;
                case 13: goto L9;
                case 14: goto L7;
                case 15: goto L6;
                default: goto L5;
            };
        L6:
            long r0 = (((long) com.google.common.primitives.f.c(r12.get(14))) << 48) ^ 0;
        L8:
            long r1 = r0 ^ (((long) com.google.common.primitives.f.c(r12.get(13))) << 40);
        L10:
            long r2 = r1 ^ (((long) com.google.common.primitives.f.c(r12.get(12))) << 32);
        L12:
            long r3 = r2 ^ (((long) com.google.common.primitives.f.c(r12.get(11))) << 24);
        L14:
            long r4 = r3 ^ (((long) com.google.common.primitives.f.c(r12.get(10))) << 16);
        L16:
            long r5 = r4 ^ (((long) com.google.common.primitives.f.c(r12.get(9))) << 8);
        L18:
            long r7 = r5 ^ ((long) com.google.common.primitives.f.c(r12.get(8)));
        L20:
            long r8 = r12.getLong() ^ 0;
            r6 = r7;
        L34:
            this.d ^= t(r8);
            this.e ^= u(r6);
            return;
        L7:
            r0 = 0;
            goto L8
        L9:
            r1 = 0;
            goto L10
        L11:
            r2 = 0;
            goto L12
        L13:
            r3 = 0;
            goto L14
        L15:
            r4 = 0;
            goto L16
        L17:
            r5 = 0;
            goto L18
        L19:
            r7 = 0;
            goto L20
        L21:
            long r9 = (((long) com.google.common.primitives.f.c(r12.get(6))) << 48) ^ 0;
        L23:
            long r10 = r9 ^ (((long) com.google.common.primitives.f.c(r12.get(5))) << 40);
        L25:
            long r11 = r10 ^ (((long) com.google.common.primitives.f.c(r12.get(4))) << 32);
        L27:
            long r13 = r11 ^ (((long) com.google.common.primitives.f.c(r12.get(3))) << 24);
        L29:
            long r14 = r13 ^ (((long) com.google.common.primitives.f.c(r12.get(2))) << 16);
        L31:
            long r15 = r14 ^ (((long) com.google.common.primitives.f.c(r12.get(1))) << 8);
        L33:
            r8 = ((long) com.google.common.primitives.f.c(r12.get(0))) ^ r15;
            goto L34
        L22:
            r9 = 0;
            goto L23
        L24:
            r10 = 0;
            goto L25
        L26:
            r11 = 0;
            goto L27
        L28:
            r13 = 0;
            goto L29
        L30:
            r14 = 0;
            goto L31
        L32:
            r15 = 0;
            goto L33
        L5:
            throw new AssertionError("Should never get here.");
        }
    }

    static {
        MURMUR3_128 = new Murmur3_128HashFunction(0);
        GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.a);
    }

    Murmur3_128HashFunction(int r1) {
        this.seed = r1;
    }

    public int bits() {
        return TJ.FLAG_FORCESSE3;
    }

    public boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof Murmur3_128HashFunction) == true) goto L5;
        return false;
    L5:
        if (this.seed != ((Murmur3_128HashFunction) r3).seed) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.e
    public f newHasher() {
        return new a(this.seed);
    }

    public String toString() {
        int r0 = this.seed;
        StringBuilder r1 = new StringBuilder(32);
        r1.append("Hashing.murmur3_128(");
        r1.append(r0);
        r1.append(")");
        return r1.toString();
    }
}
