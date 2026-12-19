package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@CanIgnoreReturnValue
@Beta
@ElementTypesAreNonnullByDefault
public interface k {
    k a(byte[] r1);

    k b(int r1);

    k c(long r1);

    k d(CharSequence r1);

    k e(CharSequence r1, Charset r2);
}
