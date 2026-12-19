package com.yy.base.coroutine;

import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final g0 b = null;

    @NotNull
    private static final g0 c = null;

    @NotNull
    private static final g0 d = null;

    static {
        a = new c();
        YYTaskDispatchers r0 = YYTaskDispatchers.INSTANCE;
        b = h0.a(r0.getMAIN());
        c = h0.a(r0.getIO());
        d = h0.a(r0.getIO());
    }

    private c() {
    }

    @NotNull
    public final g0 a() {
        return c;
    }
}
