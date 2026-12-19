package org.msgpack.core;

import org.msgpack.core.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class d {
    public static void a(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void b(boolean r0, @Nullable Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    public static <T> T c(T r0) {
        r0.getClass();
        return r0;
    }

    public static <T> T d(T r0, @Nullable Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(String.valueOf(r1));
    }
}
