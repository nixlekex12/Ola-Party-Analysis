package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface c0 {
    void cancel(@NotNull Runnable r1);

    void execute(long r1, @NotNull Runnable r3);

    void execute(@NotNull Runnable r1);
}
