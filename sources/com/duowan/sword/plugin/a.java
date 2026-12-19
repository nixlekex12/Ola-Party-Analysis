package com.duowan.sword.plugin;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface a {
    void a(@NotNull String r1, @NotNull Function1<? super Boolean, Unit> r2);

    boolean b(@NotNull Plugin<?> r1);

    @Nullable
    String c(@NotNull Plugin<?> r1);
}
