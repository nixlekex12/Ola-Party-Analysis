package com.opensource.svgaplayer.utils.log;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface b {
    void debug(@NotNull String r1, @NotNull String r2);

    void error(@NotNull String r1, @Nullable String r2, @Nullable Throwable r3);

    void info(@NotNull String r1, @NotNull String r2);

    void verbose(@NotNull String r1, @NotNull String r2);

    void warn(@NotNull String r1, @NotNull String r2);
}
