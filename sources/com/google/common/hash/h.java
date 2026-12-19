package com.google.common.hash;

import com.google.common.annotations.GwtIncompatible;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class h {
    static void a(Buffer r0) {
        r0.clear();
    }

    static void b(Buffer r0) {
        r0.flip();
    }

    static void c(Buffer r0, int r1) {
        r0.position(r1);
    }
}
