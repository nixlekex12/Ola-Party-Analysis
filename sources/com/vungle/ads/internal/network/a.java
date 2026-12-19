package com.vungle.ads.internal.network;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface a<T> {
    void cancel();

    void enqueue(@NotNull b<T> r1);

    @Nullable
    d<T> execute() throws IOException;

    boolean isCanceled();
}
