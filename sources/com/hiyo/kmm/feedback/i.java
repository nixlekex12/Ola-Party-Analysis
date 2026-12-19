package com.hiyo.kmm.feedback;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface i {
    void debug(@NotNull String r1, @NotNull String r2);

    void error(@NotNull String r1, @NotNull String r2);

    void info(@NotNull String r1, @NotNull String r2);

    void warn(@NotNull String r1, @NotNull String r2);
}
