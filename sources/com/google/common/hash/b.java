package com.google.common.hash;

import com.google.common.base.o;
import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
abstract class b implements e {
    b() {
    }

    public HashCode hashBytes(ByteBuffer r2) {
        return newHasher(r2.remaining()).i(r2).f();
    }

    public HashCode hashBytes(byte[] r3) {
        return hashBytes(r3, 0, r3.length);
    }

    public HashCode hashBytes(byte[] r3, int r4, int r5) {
        o.u(r4, r4 + r5, r3.length);
        return newHasher(r5).h(r3, r4, r5).f();
    }

    public HashCode hashInt(int r2) {
        return newHasher(4).b(r2).f();
    }

    public HashCode hashLong(long r2) {
        return newHasher(8).c(r2).f();
    }

    @Override // com.google.common.hash.e
    public <T> HashCode hashObject(@ParametricNullness T r2, Funnel<? super T> r3) {
        return newHasher().g(r2, r3).f();
    }

    public HashCode hashString(CharSequence r2, Charset r3) {
        return newHasher().e(r2, r3).f();
    }

    public HashCode hashUnencodedChars(CharSequence r2) {
        return newHasher(r2.length() * 2).d(r2).f();
    }

    public f newHasher(int r3) {
        if (r3 < 0) goto L4;
        boolean r0 = true;
    L5:
        o.f(r0, "expectedInputSize must be >= 0 but was %s", r3);
        return newHasher();
    L4:
        r0 = false;
        goto L5
    }
}
