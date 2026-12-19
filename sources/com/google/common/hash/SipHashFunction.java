package com.google.common.hash;

import com.google.common.base.o;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class SipHashFunction extends b implements Serializable {
    static final e SIP_HASH_24 = null;
    private static final long serialVersionUID = 0;
    private final int c;
    private final int d;
    private final long k0;
    private final long k1;

    private static final class a extends d {
        private final int d;
        private final int e;
        private long f;
        private long g;
        private long h;
        private long i;
        private long j;
        private long k;

        a(int r2, int r3, long r4, long r6) {
            super(8);
            this.d = r2;
            this.e = r3;
            this.f = 8317987319222330741L ^ r4;
            this.g = 7237128888997146477L ^ r6;
            this.h = 7816392313619706465L ^ r4;
            this.i = 8387220255154660723L ^ r6;
        }

        private void r(long r3) {
            this.i ^= r3;
            s(this.d);
            this.f = r3 ^ this.f;
        }

        private void s(int r9) {
            int r0 = 0;
        L3:
            if (r0 >= r9) goto L5;
            long r1 = this.f;
            long r3 = this.g;
            this.f = r1 + r3;
            this.h += this.i;
            this.g = Long.rotateLeft(r3, 13);
            long r2 = Long.rotateLeft(this.i, 16);
            long r4 = this.g;
            long r5 = this.f;
            this.g = r4 ^ r5;
            this.i = r2 ^ this.h;
            long r6 = Long.rotateLeft(r5, 32);
            long r7 = this.h;
            long r8 = this.g;
            this.h = r7 + r8;
            this.f = r6 + this.i;
            this.g = Long.rotateLeft(r8, 17);
            long r10 = Long.rotateLeft(this.i, 21);
            long r11 = this.g;
            long r12 = this.h;
            this.g = r11 ^ r12;
            this.i = r10 ^ this.f;
            this.h = Long.rotateLeft(r12, 32);
            r0 = r0 + 1;
            goto L3
        }

        @Override // com.google.common.hash.d
        protected HashCode l() {
            long r0 = this.k ^ (this.j << 56);
            this.k = r0;
            r(r0);
            this.h ^= 255;
            s(this.e);
            return HashCode.fromLong(((this.f ^ this.g) ^ this.h) ^ this.i);
        }

        @Override // com.google.common.hash.d
        protected void o(ByteBuffer r5) {
            this.j += 8;
            r(r5.getLong());
        }

        @Override // com.google.common.hash.d
        protected void p(ByteBuffer r8) {
            this.j += (long) r8.remaining();
            int r0 = 0;
        L4:
            if (r8.hasRemaining() == false) goto L6;
            this.k ^= (((long) r8.get()) & 255) << r0;
            r0 = r0 + 8;
            goto L4
        }
    }

    static {
        SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    }

    SipHashFunction(int r5, int r6, long r7, long r9) {
        boolean r0 = true;
        if (r5 <= 0) goto L5;
        boolean r2 = true;
    L6:
        o.f(r2, "The number of SipRound iterations (c=%s) during Compression must be positive.", r5);
        if (r6 > 0) goto L10;
        r0 = false;
    L10:
        o.f(r0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", r6);
        this.c = r5;
        this.d = r6;
        this.k0 = r7;
        this.k1 = r9;
        return;
    L5:
        r2 = false;
        goto L6
    }

    public int bits() {
        return 64;
    }

    public boolean equals(@CheckForNull Object r7) {
        if ((r7 instanceof SipHashFunction) == false) goto L14;
        SipHashFunction r8 = (SipHashFunction) r7;
        if (this.c == r8.c) goto L7;
        return false;
    L7:
        if (this.d == r8.d) goto L9;
        return false;
    L9:
        if (this.k0 == r8.k0) goto L11;
        return false;
    L11:
        if (this.k1 != r8.k1) goto L18;
        return true;
    L18:
        return false;
    L14:
        return false;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.c) ^ this.d)) ^ this.k0) ^ this.k1);
    }

    @Override // com.google.common.hash.e
    public f newHasher() {
        return new a(this.c, this.d, this.k0, this.k1);
    }

    public String toString() {
        int r0 = this.c;
        int r1 = this.d;
        long r2 = this.k0;
        long r4 = this.k1;
        StringBuilder r6 = new StringBuilder(81);
        r6.append("Hashing.sipHash");
        r6.append(r0);
        r6.append(r1);
        r6.append("(");
        r6.append(r2);
        r6.append(", ");
        r6.append(r4);
        r6.append(")");
        return r6.toString();
    }
}
