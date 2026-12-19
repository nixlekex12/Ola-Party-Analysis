package com.google.common.hash;

import com.google.common.base.o;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class ChecksumHashFunction extends com.google.common.hash.b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final g<? extends Checksum> checksumSupplier;
    private final String toString;

    static /* synthetic */ class a {
    }

    private final class b extends com.google.common.hash.a {
        private final Checksum b;
        final /* synthetic */ ChecksumHashFunction c;

        private b(ChecksumHashFunction r1, Checksum r2) {
            this.c = r1;
            this.b = (Checksum) o.p(r2);
        }

        /* synthetic */ b(ChecksumHashFunction r1, Checksum r2, a r3) {
            this(r1, r2);
        }

        @Override // com.google.common.hash.f
        public HashCode f() {
            long r0 = this.b.getValue();
            if (ChecksumHashFunction.access$100(this.c) != 32) goto L7;
            return HashCode.fromInt((int) r0);
        L7:
            return HashCode.fromLong(r0);
        }

        @Override // com.google.common.hash.a
        protected void m(byte r2) {
            this.b.update(r2);
        }

        @Override // com.google.common.hash.a
        protected void p(byte[] r2, int r3, int r4) {
            this.b.update(r2, r3, r4);
        }
    }

    ChecksumHashFunction(g<? extends Checksum> r2, int r3, String r4) {
        this.checksumSupplier = (g) o.p(r2);
        if (r3 != 32) goto L5;
    L8:
        boolean r5 = true;
    L9:
        o.f(r5, "bits (%s) must be either 32 or 64", r3);
        this.bits = r3;
        this.toString = (String) o.p(r4);
        return;
    L5:
        if (r3 == 64) goto L8;
        r5 = false;
        goto L9
    }

    static /* synthetic */ int access$100(ChecksumHashFunction r0) {
        return r0.bits;
    }

    public int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.e
    public f newHasher() {
        return new b(this, this.checksumSupplier.get(), null);
    }

    public String toString() {
        return this.toString;
    }
}
