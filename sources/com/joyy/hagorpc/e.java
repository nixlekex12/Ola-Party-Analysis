package com.joyy.hagorpc;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface e {
    void a(@NotNull String r1, @NotNull String r2, @Nullable Throwable r3);

    void b(@NotNull String r1, @NotNull String r2);

    void c(@NotNull String r1, @NotNull String r2);

    void d(@NotNull String r1, @NotNull String r2);

    boolean isDebuggable();
}
