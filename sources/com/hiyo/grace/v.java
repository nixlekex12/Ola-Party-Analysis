package com.hiyo.grace;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface v {
    void a(@NotNull String r1, @Nullable String r2);

    void b(@NotNull String r1, long r2, @NotNull String... r4);

    void c(@NotNull String r1, @Nullable String r2);

    @NotNull
    List<String> lookup(@Nullable String r1);
}
