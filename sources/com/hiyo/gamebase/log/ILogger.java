package com.hiyo.gamebase.log;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public interface ILogger {
    void onMessage(int r1, @NotNull String r2, @NotNull String r3);

    void onMessage(int r1, @NotNull String r2, @NotNull String r3, @Nullable Throwable r4);
}
