package com.google.common.hash;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
abstract class c implements f {
    c() {
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k a(byte[] r1) {
        return j(r1);
    }

    @Override // com.google.common.hash.f, com.google.common.hash.k
    public f d(CharSequence r4) {
        int r0 = r4.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        k(r4.charAt(r1));
        r1 = r1 + 1;
        goto L3
    L5:
        return this;
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k d(CharSequence r1) {
        return d(r1);
    }

    @Override // com.google.common.hash.f, com.google.common.hash.k
    public f e(CharSequence r1, Charset r2) {
        return j(r1.toString().getBytes(r2));
    }

    @Override // com.google.common.hash.k
    public /* bridge */ /* synthetic */ k e(CharSequence r1, Charset r2) {
        return e(r1, r2);
    }

    @Override // com.google.common.hash.f
    public <T> f g(@ParametricNullness T r1, Funnel<? super T> r2) {
        r2.funnel(r1, this);
        return this;
    }

    @Override // com.google.common.hash.f
    public abstract f h(byte[] r1, int r2, int r3);

    public f j(byte[] r3) {
        return h(r3, 0, r3.length);
    }

    public abstract f k(char r1);
}
