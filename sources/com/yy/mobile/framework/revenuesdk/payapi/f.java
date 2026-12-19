package com.yy.mobile.framework.revenuesdk.payapi;

import com.yy.mobile.framework.revenuesdk.payapi.request.k;
import com.yy.mobile.framework.revenuesdk.payapi.request.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static final ConcurrentHashMap<l, com.yy.mobile.framework.revenuesdk.baseapi.c> b = null;

    static {
        a = new f();
        b = new ConcurrentHashMap();
    }

    private f() {
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.baseapi.c a(@Nullable com.yy.mobile.framework.revenuesdk.payapi.request.a r17) {
        if (r17 == null) goto L5;
        ConcurrentHashMap<l, com.yy.mobile.framework.revenuesdk.baseapi.c> r1 = b;
        com.yy.mobile.framework.revenuesdk.baseapi.c r2 = r1.get(r17);
        if (r2 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.baseapi.c r3 = r2.b();
        r1.put(r17, r3);
        if (r3 == null) goto L10;
        return r3;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.c r4 = new com.yy.mobile.framework.revenuesdk.baseapi.c(null, null, null, 0, null, null, null, null, null, 511, null);
        r1.put(r17, r4);
        return r4;
    L5:
        return new com.yy.mobile.framework.revenuesdk.baseapi.c(null, null, null, 0, null, null, null, null, null, 511, null);
    }

    @NotNull
    public final com.yy.mobile.framework.revenuesdk.baseapi.c b(@Nullable k r17) {
        if (r17 == null) goto L5;
        ConcurrentHashMap<l, com.yy.mobile.framework.revenuesdk.baseapi.c> r1 = b;
        com.yy.mobile.framework.revenuesdk.baseapi.c r2 = r1.get(r17);
        if (r2 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.baseapi.c r3 = r2.b();
        r1.put(r17, r3);
        if (r3 == null) goto L10;
        return r3;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.c r4 = new com.yy.mobile.framework.revenuesdk.baseapi.c(null, null, null, 0, null, null, null, null, null, 511, null);
        r1.put(r17, r4);
        return r4;
    L5:
        return new com.yy.mobile.framework.revenuesdk.baseapi.c(null, null, null, 0, null, null, null, null, null, 511, null);
    }

    public final void c(@Nullable com.yy.mobile.framework.revenuesdk.payapi.request.a r2, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
        Intrinsics.checkNotNullParameter(r3, "bean");
        if (r2 != null) goto L5;
        return;
    L5:
        b.put(r2, r3);
    }

    public final void d(@Nullable k r2, @Nullable com.yy.mobile.framework.revenuesdk.payapi.request.a r3, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
        Intrinsics.checkNotNullParameter(r4, "bean");
        if (r2 != null) goto L5;
        return;
    L5:
        if (r3 == null) goto L7;
        b.remove(r3);
    L7:
        b.put(r2, r4);
    }
}
