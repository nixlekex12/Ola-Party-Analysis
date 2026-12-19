package com.hiyo.grace;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public abstract class z1 {
    public z1() {
    }

    public void a(@Nullable y1 r1, int r2, @Nullable String r3) {
    }

    public void b(@Nullable y1 r1, int r2, @Nullable String r3) {
    }

    public void c(@Nullable y1 r1, int r2, @Nullable Throwable r3) {
    }

    public void d(@Nullable y1 r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
    }

    public void e(@Nullable y1 r1, @NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
    }

    public void f(@Nullable y1 r1, @Nullable r1<?> r2, @Nullable String r3) {
    }
}
