package com.google.common.hash;

import com.google.common.base.o;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import javax.annotation.CheckForNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class Murmur3_32HashFunction extends b implements Serializable {
    static final e GOOD_FAST_HASH_32 = null;
    static final e MURMUR3_32 = null;
    static final e MURMUR3_32_FIXED = null;
    private static final long serialVersionUID = 0;
    private final int seed;
    private final boolean supplementaryPlaneFix;

    @CanIgnoreReturnValue
    private static final class a extends c {
        private int a;
        private long b;
        private int c;
        private int d;
        private boolean e;

        a(int r1) {
            this.a = r1;
        }

        private void m(int r5, long r6) {
            long r0 = this.b;
            int r2 = this.c;
            long r7 = ((r6 & 4294967295L) << r2) | r0;
            this.b = r7;
            int r3 = r2 + (r5 * 8);
            this.c = r3;
            this.d += r5;
            if (r3 < 32) goto L6;
            this.a = Murmur3_32HashFunction.access$100(this.a, Murmur3_32HashFunction.access$000((int) r7));
            this.b >>>= 32;
            this.c -= 32;
            return;
        }

        @Override // com.google.common.hash.f, com.google.common.hash.k
        public f b(int r3) {
            m(4, r3);
            return this;
        }

        @Override // com.google.common.hash.k
        public /* bridge */ /* synthetic */ k b(int r1) {
            return b(r1);
        }

        @Override // com.google.common.hash.f, com.google.common.hash.k
        public f c(long r4) {
            m(4, (int) r4);
            m(4, r4 >>> 32);
            return this;
        }

        @Override // com.google.common.hash.k
        public /* bridge */ /* synthetic */ k c(long r1) {
            return c(r1);
        }

        @Override // com.google.common.hash.c, com.google.common.hash.f, com.google.common.hash.k
        public f e(CharSequence r10, Charset r11) {
            if (com.google.common.base.c.c.equals(r11) == false) goto L35;
            int r0 = r10.length();
            int r1 = 0;
        L5:
            int r2 = r1 + 4;
            if (r2 > r0) goto L13;
            char r5 = r10.charAt(r1);
            char r6 = r10.charAt(r1 + 1);
            char r7 = r10.charAt(r1 + 2);
            char r8 = r10.charAt(r1 + 3);
            if (r5 >= 128) goto L13;
            if (r6 >= 128) goto L13;
            if (r7 >= 128) goto L13;
            if (r8 >= 128) goto L13;
            m(4, (((r6 << '\b') | r5) | (r7 << 16)) | (r8 << 24));
            r1 = r2;
        L13:
            if (r1 >= r0) goto L33;
            char r3 = r10.charAt(r1);
            if (r3 >= 128) goto L18;
            m(1, r3);
        L32:
            r1 = r1 + 1;
            goto L13
        L18:
            if (r3 >= 2048) goto L22;
            long r9 = Murmur3_32HashFunction.access$300(r3);
            int r4 = 2;
        L20:
            m(r4, r9);
            goto L32
        L22:
            if (r3 >= 55296) goto L24;
        L31:
            r9 = Murmur3_32HashFunction.access$400(r3);
            r4 = 3;
            goto L20
        L24:
            if (r3 > 57343) goto L31;
            int r12 = Character.codePointAt(r10, r1);
            if (r12 == r3) goto L28;
            r1 = r1 + 1;
            m(4, Murmur3_32HashFunction.access$500(r12));
            goto L32
        L28:
            j(r10.subSequence(r1, r0).toString().getBytes(r11));
            return this;
        L33:
            return this;
        L35:
            return super.e(r10, r11);
        }

        @Override // com.google.common.hash.c, com.google.common.hash.k
        public /* bridge */ /* synthetic */ k e(CharSequence r1, Charset r2) {
            return e(r1, r2);
        }

        @Override // com.google.common.hash.f
        public HashCode f() {
            o.v(!this.e);
            this.e = true;
            int r0 = this.a ^ Murmur3_32HashFunction.access$000((int) this.b);
            this.a = r0;
            return Murmur3_32HashFunction.access$600(r0, this.d);
        }

        @Override // com.google.common.hash.c, com.google.common.hash.f
        public f h(byte[] r5, int r6, int r7) {
            o.u(r6, r6 + r7, r5.length);
            int r0 = 0;
        L3:
            int r1 = r0 + 4;
            if (r1 > r7) goto L6;
            m(4, Murmur3_32HashFunction.access$200(r5, r0 + r6));
            r0 = r1;
        L6:
            if (r0 >= r7) goto L8;
            l(r5[r6 + r0]);
            r0 = r0 + 1;
            goto L6
        L8:
            return this;
        }

        @Override // com.google.common.hash.f
        public f i(ByteBuffer r4) {
            ByteOrder r0 = r4.order();
            r4.order(ByteOrder.LITTLE_ENDIAN);
        L4:
            if (r4.remaining() < 4) goto L7;
            b(r4.getInt());
        L7:
            if (r4.hasRemaining() == false) goto L9;
            l(r4.get());
            goto L7
        L9:
            r4.order(r0);
            return this;
        }

        @Override // com.google.common.hash.c
        public f k(char r3) {
            m(2, r3);
            return this;
        }

        public f l(byte r3) {
            m(1, r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            return this;
        }
    }

    static {
        MURMUR3_32 = new Murmur3_32HashFunction(0, false);
        MURMUR3_32_FIXED = new Murmur3_32HashFunction(0, true);
        GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(Hashing.a, true);
    }

    Murmur3_32HashFunction(int r1, boolean r2) {
        this.seed = r1;
        this.supplementaryPlaneFix = r2;
    }

    static /* synthetic */ int access$000(int r0) {
        return mixK1(r0);
    }

    static /* synthetic */ int access$100(int r0, int r1) {
        return mixH1(r0, r1);
    }

    static /* synthetic */ int access$200(byte[] r0, int r1) {
        return getIntLittleEndian(r0, r1);
    }

    static /* synthetic */ long access$300(char r2) {
        return charToTwoUtf8Bytes(r2);
    }

    static /* synthetic */ long access$400(char r2) {
        return charToThreeUtf8Bytes(r2);
    }

    static /* synthetic */ long access$500(int r2) {
        return codePointToFourUtf8Bytes(r2);
    }

    static /* synthetic */ HashCode access$600(int r0, int r1) {
        return fmix(r0, r1);
    }

    private static long charToThreeUtf8Bytes(char r4) {
        return ((((long) (r4 >>> '\f')) | 224) | ((long) ((((r4 >>> 6) & 63) | TJ.FLAG_FORCESSE3) << 8))) | ((long) (((r4 & '?') | TJ.FLAG_FORCESSE3) << 16));
    }

    private static long charToTwoUtf8Bytes(char r4) {
        return (((long) (r4 >>> 6)) | 192) | ((long) (((r4 & '?') | TJ.FLAG_FORCESSE3) << 8));
    }

    private static long codePointToFourUtf8Bytes(int r7) {
        return (((((long) (r7 >>> 18)) | 240) | ((((long) ((r7 >>> 12) & 63)) | 128) << 8)) | ((((long) ((r7 >>> 6) & 63)) | 128) << 16)) | ((((long) (r7 & 63)) | 128) << 24);
    }

    private static HashCode fmix(int r0, int r1) {
        int r2 = r0 ^ r1;
        int r3 = (r2 ^ (r2 >>> 16)) * (-2048144789);
        int r4 = (r3 ^ (r3 >>> 13)) * (-1028477387);
        return HashCode.fromInt(r4 ^ (r4 >>> 16));
    }

    private static int getIntLittleEndian(byte[] r3, int r4) {
        return Ints.f(r3[r4 + 3], r3[r4 + 2], r3[r4 + 1], r3[r4]);
    }

    private static int mixH1(int r0, int r1) {
        return (Integer.rotateLeft(r0 ^ r1, 13) * 5) - 430675100;
    }

    private static int mixK1(int r1) {
        return Integer.rotateLeft(r1 * (-862048943), 15) * 461845907;
    }

    public int bits() {
        return 32;
    }

    public boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof Murmur3_32HashFunction) == false) goto L10;
        Murmur3_32HashFunction r5 = (Murmur3_32HashFunction) r4;
        if (this.seed == r5.seed) goto L7;
        return false;
    L7:
        if (this.supplementaryPlaneFix != r5.supplementaryPlaneFix) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.google.common.hash.b
    public HashCode hashBytes(byte[] r6, int r7, int r8) {
        o.u(r7, r7 + r8, r6.length);
        int r0 = this.seed;
        int r1 = 0;
        int r2 = 0;
    L3:
        int r3 = r2 + 4;
        if (r3 > r8) goto L6;
        r0 = mixH1(r0, mixK1(getIntLittleEndian(r6, r2 + r7)));
        r2 = r3;
        goto L3
    L6:
        int r4 = r2;
        int r5 = 0;
    L7:
        if (r4 >= r8) goto L10;
        r1 = r1 ^ (com.google.common.primitives.f.c(r6[r7 + r4]) << r5);
        r4 = r4 + 1;
        r5 = r5 + 8;
        goto L7
    L10:
        return fmix(mixK1(r1) ^ r0, r8);
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.b
    public HashCode hashInt(int r2) {
        int r3 = mixK1(r2);
        return fmix(mixH1(this.seed, r3), 4);
    }

    @Override // com.google.common.hash.b
    public HashCode hashLong(long r3) {
        int r0 = (int) r3;
        int r4 = (int) (r3 >>> 32);
        int r5 = mixK1(r0);
        return fmix(mixH1(mixH1(this.seed, r5), mixK1(r4)), 8);
    }

    @Override // com.google.common.hash.b
    public HashCode hashString(CharSequence r12, Charset r13) {
        if (com.google.common.base.c.c.equals(r13) == false) goto L42;
        int r0 = r12.length();
        int r1 = this.seed;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L5:
        int r5 = r3 + 4;
        if (r5 > r0) goto L13;
        char r7 = r12.charAt(r3);
        char r8 = r12.charAt(r3 + 1);
        char r9 = r12.charAt(r3 + 2);
        char r10 = r12.charAt(r3 + 3);
        if (r7 >= 128) goto L13;
        if (r8 >= 128) goto L13;
        if (r9 >= 128) goto L13;
        if (r10 >= 128) goto L13;
        r1 = mixH1(r1, mixK1((((r8 << '\b') | r7) | (r9 << 16)) | (r10 << 24)));
        r4 = r4 + 4;
        r3 = r5;
    L13:
        long r11 = 0;
    L14:
        if (r3 >= r0) goto L40;
        char r6 = r12.charAt(r3);
        if (r6 >= 128) goto L19;
        r11 = r11 | (((long) r6) << r2);
        r2 = r2 + 8;
        r4 = r4 + 1;
    L36:
        if (r2 < 32) goto L38;
        r1 = mixH1(r1, mixK1((int) r11));
        r11 = r11 >>> 32;
        r2 = r2 - 32;
    L38:
        r3 = r3 + 1;
        goto L14
    L19:
        if (r6 >= 2048) goto L22;
        r11 = r11 | (charToTwoUtf8Bytes(r6) << r2);
        r2 = r2 + 16;
        r4 = r4 + 2;
        goto L36
    L22:
        if (r6 >= 55296) goto L24;
    L34:
        r11 = r11 | (charToThreeUtf8Bytes(r6) << r2);
        r2 = r2 + 24;
        r4 = r4 + 3;
        goto L36
    L24:
        if (r6 > 57343) goto L34;
        int r14 = Character.codePointAt(r12, r3);
        if (r14 == r6) goto L29;
        r3 = r3 + 1;
        r11 = r11 | (codePointToFourUtf8Bytes(r14) << r2);
        if (this.supplementaryPlaneFix == false) goto L33;
        r2 = r2 + 32;
    L33:
        r4 = r4 + 4;
        goto L36
    L29:
        return hashBytes(r12.toString().getBytes(r13));
    L40:
        return fmix(mixK1((int) r11) ^ r1, r4);
    L42:
        return hashBytes(r12.toString().getBytes(r13));
    }

    @Override // com.google.common.hash.b
    public HashCode hashUnencodedChars(CharSequence r6) {
        int r0 = this.seed;
        int r2 = 1;
    L4:
        if (r2 >= r6.length()) goto L7;
        r0 = mixH1(r0, mixK1(r6.charAt(r2 - 1) | (r6.charAt(r2) << 16)));
        r2 = r2 + 2;
        goto L4
    L7:
        if ((r6.length() & 1) != 1) goto L10;
        r0 = r0 ^ mixK1(r6.charAt(r6.length() - 1));
    L10:
        return fmix(r0, r6.length() * 2);
    }

    @Override // com.google.common.hash.e
    public f newHasher() {
        return new a(this.seed);
    }

    public String toString() {
        int r0 = this.seed;
        StringBuilder r1 = new StringBuilder(31);
        r1.append("Hashing.murmur3_32(");
        r1.append(r0);
        r1.append(")");
        return r1.toString();
    }
}
