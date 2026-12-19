package com.yy.hiyo.moduleloader.growth;

import com.yy.appbase.growth.GrowthBusinessRegistry;
import com.yy.framework.core.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "register");
        GrowthBusinessRegistry r0 = GrowthBusinessRegistry.a;
        r0.c();
        r0.d(r2);
    }
}
