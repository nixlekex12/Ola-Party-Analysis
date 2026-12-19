package com.duowan.sword.plugin;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface l {
    boolean a(@NotNull String r1);

    @Nullable
    <T extends Plugin<?>> T b(@NotNull String r1);

    @Nullable
    <T extends Plugin<?>> T c(@NotNull Class<T> r1);
}
