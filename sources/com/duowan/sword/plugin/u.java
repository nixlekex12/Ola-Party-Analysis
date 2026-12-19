package com.duowan.sword.plugin;

import com.duowan.sword.plugin.Plugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class u<P extends Plugin<?>> {

    @NotNull
    private P a;

    public u(@NotNull P r2) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        this.a = r2;
    }

    @NotNull
    protected final P b() {
        return this.a;
    }
}
