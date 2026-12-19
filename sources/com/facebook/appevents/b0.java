package com.facebook.appevents;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b0 {
    private int a;

    @NotNull
    private FlushResult b;

    public b0() {
        this.b = FlushResult.SUCCESS;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final FlushResult b() {
        return this.b;
    }

    public final void c(int r1) {
        this.a = r1;
    }

    public final void d(@NotNull FlushResult r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
