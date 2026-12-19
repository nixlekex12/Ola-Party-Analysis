package com.joyy.hagorpc;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface k {
    void a(@NotNull Runnable r1, long r2);

    void cancel(@NotNull Runnable r1);

    void execute(@NotNull Runnable r1);
}
