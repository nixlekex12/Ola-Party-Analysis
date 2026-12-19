package com.inmobi.media;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ld extends v1 {

    @NotNull
    public final String e;

    @JvmOverloads
    public ld(@NotNull String r2, @Nullable String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "eventType");
        Intrinsics.checkNotNullParameter(r4, "eventSource");
        super(r2, r3);
        this.e = r4;
    }

    @NotNull
    public String toString() {
        return Intrinsics.o(this.a, " ");
    }
}
