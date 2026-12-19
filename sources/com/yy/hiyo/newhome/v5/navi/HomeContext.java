package com.yy.hiyo.newhome.v5.navi;

import com.yy.framework.core.m;
import java.io.File;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeContext {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public HomeContext() {
        this.a = k.b(HomeContext$env$2.INSTANCE);
        this.b = k.b(HomeContext$cacheDir$2.INSTANCE);
        this.c = k.b(HomeContext$fileDir$2.INSTANCE);
        this.d = k.b(HomeContext$setting$2.INSTANCE);
    }

    @NotNull
    public final File a() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-cacheDir>(...)");
        return (File) r0;
    }

    @NotNull
    public final m b() {
        return (m) this.a.getValue();
    }
}
