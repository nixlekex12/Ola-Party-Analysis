package com.hiyo.grace;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface g<T> {
    void cancel();

    void disconnect();

    void enqueue(@NotNull h<T> r1);

    @Nullable
    r1<T> execute() throws IOException;

    @Nullable
    p1 getFinalRequestInfo();

    boolean isCanceled();

    @Nullable
    Request<T> request();
}
