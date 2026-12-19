package com.yy.hiyo.moduleloader.startup;

import com.yy.framework.core.m;
import com.yy.framework.core.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public b() {
    }

    public static /* synthetic */ com.yy.hiyo.newhome.internal.c a(m r0) {
        return d(r0);
    }

    private final void c(r r5) {
        r5.a0(new int[]{com.yy.hiyo.mixmodule.base.b.b, com.yy.hiyo.mixmodule.base.b.c, com.yy.hiyo.mixmodule.base.b.z}, new int[0], com.yy.hiyo.newhome.internal.c.class, new a());
    }

    private static final com.yy.hiyo.newhome.internal.c d(m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new com.yy.hiyo.newhome.internal.c(r2);
    }

    public final void b(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "register");
        c(r2);
        com.yy.hiyo.moduleloader.growth.a.a.a(r2);
    }
}
