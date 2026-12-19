package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
@Beta
@ElementTypesAreNonnullByDefault
public interface f extends k {
    @Override // com.google.common.hash.k
    f b(int r1);

    @Override // com.google.common.hash.k
    f c(long r1);

    @Override // com.google.common.hash.k
    f d(CharSequence r1);

    @Override // com.google.common.hash.k
    f e(CharSequence r1, Charset r2);

    HashCode f();

    <T> f g(@ParametricNullness T r1, Funnel<? super T> r2);

    f h(byte[] r1, int r2, int r3);

    f i(ByteBuffer r1);
}
