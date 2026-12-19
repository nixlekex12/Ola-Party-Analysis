package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface y1 {
    @Nullable
    String a();

    boolean b(@NotNull byte[] r1);

    boolean close(int r1, @Nullable String r2);

    @Nullable
    Request<?> request();

    boolean send(@NotNull String r1);
}
